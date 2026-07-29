package business;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketException;
import java.util.List;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;

public class SendFile {

    public static void sendFile(String user, String ftpPassword, int ftpPort, String ftpDestinationDirectory,
                                 String ftpAdress, List<File> files) throws SocketException, IOException {
        FTPClient ftpClient = new FTPClient();

        ftpClient.connect(ftpAdress, ftpPort);
        ftpClient.login(user, ftpPassword);
        ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
        int replayCode = ftpClient.getReplyCode();
        if (!FTPReply.isPositiveCompletion(replayCode)) {
            throw new IOException("FTP server refused connection");
        }
        for (File file : files) {
        	if (!file.exists()) {
                throw new FileNotFoundException("Le fichier source n'existe pas : " + file.getAbsolutePath());
            }
            try (FileInputStream inputStream = new FileInputStream(file)) {
            	String fileRemotepath = ftpDestinationDirectory.concat(file.getName());
                boolean success = ftpClient.storeFile(fileRemotepath, inputStream);
                if (!success) {
                    String replyMessage = ftpClient.getReplyString();
                    throw new IOException("echec du transfert FTP. Message du serveur : " + replyMessage);
                }
		}
            finally {
            if (ftpClient.isConnected()) {
                ftpClient.logout();
                ftpClient.disconnect();
            	}
            }
        }
    }
}
