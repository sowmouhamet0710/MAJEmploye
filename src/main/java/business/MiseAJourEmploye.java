package business;
 
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.Reader;
import java.io.InputStreamReader;
import java.net.SocketException;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;
 
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.io.input.BOMInputStream;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;

public class MiseAJourEmploye {

    private static final String[] FILE_NAMES = { "employes.csv", "services.csv" };

    public static List<File> getemployesFiles(String user, String ftpPassword, int ftpPort,
            String ftpDestinationDirectory, String ftpAdress) throws SocketException, IOException {

        List<File> downloadedFiles = new ArrayList<>();
        FTPClient ftpClient = new FTPClient();

        ftpClient.connect(ftpAdress, ftpPort);
        ftpClient.login(user, ftpPassword);
        ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
        int replayCode = ftpClient.getReplyCode();
        if (!FTPReply.isPositiveCompletion(replayCode)) {
            throw new IOException("FTP server refused connection");
        }

        try {
            for (String fileName : FILE_NAMES) {
                String remotePath = buildRemotePath(ftpDestinationDirectory, fileName);
                File localFile = new File(fileName);

                try (FileOutputStream out = new FileOutputStream(localFile)) {
                    boolean success = ftpClient.retrieveFile(remotePath, out);
                    if (!success) {
                        String replyMessage = ftpClient.getReplyString();
                        throw new IOException("Echec du telechargement pour " + fileName + ". Message du serveur : " + replyMessage);
                    }
                }
                downloadedFiles.add(localFile);
            }
        } finally {
            if (ftpClient.isConnected()) {
                ftpClient.logout();
                ftpClient.disconnect();
            }
        }

        return downloadedFiles;
    }

    private static String buildRemotePath(String directory, String fileName) {
        String normalizedDir = directory.replace("\\", "/");
        if (normalizedDir.endsWith("/")) {
            return normalizedDir + fileName;
        }
        return normalizedDir + "/" + fileName;
    }

    public static void synchroniser(Connection connection, String csvFilePath, String tableName, String keyColumn)
            throws IOException, SQLException {

    	try (Reader in = new FileReader(csvFilePath);
                CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setDelimiter(';')
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .build()
                     .parse(in)) {

            List<String> headers = parser.getHeaderNames();

            for (CSVRecord record : parser) {
            	System.out.println("VALEUR HEADER " +record.get("NSERVICE"));
                String keyValue = record.get(keyColumn);
                Map<String, String> existingRow = fetchExistingRow(connection, tableName, keyColumn, keyValue, headers);

                if (existingRow == null) {
                    insert(connection, tableName, headers, record);
                    System.out.println("INSERT " + tableName + " : " + keyValue);
                } else if (hasChanges(headers, record, existingRow)) {
                    update(connection, tableName, headers, keyColumn, keyValue, record);
                    System.out.println("UPDATE " + tableName + " : " + keyValue);
                }
            }
        }
    }
    public static void synchroniserEmployes(Connection connection, String csvFilePath, String tableName,
                                            String keyColumn, String serviceColumn, Set<String> servicesCibles)
            throws IOException, SQLException {

    	try (Reader in = new FileReader(csvFilePath);
                CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setDelimiter(';')
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .build()
                     .parse(in)) {

            List<String> headers = parser.getHeaderNames();

            for (CSVRecord record : parser) {
                String nservice = normalize(record.get(serviceColumn));
                if (!servicesCibles.contains(nservice)) {
                    continue; // on ignore les employés hors périmètre
                }

                String keyValue = record.get(keyColumn);
                Map<String, String> existingRow = fetchExistingRow(connection, tableName, keyColumn, keyValue, headers);

                if (existingRow == null) {
                    insert(connection, tableName, headers, record);
                } else if (hasChanges(headers, record, existingRow)) {
                    update(connection, tableName, headers, keyColumn, keyValue, record);
                }
            }
        }
    }

    private static Map<String, String> fetchExistingRow(Connection connection, String tableName, String keyColumn,
            String keyValue, List<String> headers) throws SQLException {

        String columns = String.join(", ", headers);
        String sql = "SELECT " + columns + " FROM " + tableName + " WHERE " + keyColumn + " = ?" ;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, keyValue);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                Map<String, String> row = new LinkedHashMap<>();
                for (String header : headers) {
                    row.put(header, rs.getString(header));
                }
                return row;
            }
        }
    }

    private static boolean hasChanges(List<String> headers, CSVRecord record, Map<String, String> existingRow) {
        for (String header : headers) {
            String csvValue = normalize(record.get(header));
            String dbValue = normalize(existingRow.get(header));
            if (!Objects.equals(csvValue, dbValue)) {
                return true;
            }
        }
        return false;
    }

    private static String normalize(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }

    private static void insert(Connection connection, String tableName, List<String> headers, CSVRecord record)
            throws SQLException {

        String columns = String.join(", ", headers);
        String placeholders = headers.stream().map(h -> "?").collect(Collectors.joining(", "));
        String sql = "INSERT INTO " + tableName + " (" + columns + ") VALUES (" + placeholders + ")";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            for (int i = 0; i < headers.size(); i++) {
                ps.setString(i + 1, normalize(record.get(headers.get(i))));
            }
            ps.executeUpdate();
        }
    }

    private static void update(Connection connection, String tableName, List<String> headers, String keyColumn,
            String keyValue, CSVRecord record) throws SQLException {

        String setClause = headers.stream().map(h -> h + " = ?").collect(Collectors.joining(", "));
        String sql = "UPDATE " + tableName + " SET " + setClause + " WHERE " + keyColumn + " = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            int i = 1;
            for (String header : headers) {
                ps.setString(i++, normalize(record.get(header)));
            }
            ps.setString(i, keyValue);
            ps.executeUpdate();
        }
    }
}