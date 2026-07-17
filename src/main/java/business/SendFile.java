package business;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketException;

import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPReply;

public class SendFile {
	public static void sendEmployeCsvFile (String user, String ftpPassword, int ftpPort, String ftpDestinationDirectory, String ftpAdress, File employeCsvFile) throws SocketException, IOException {
	    FTPClient ftpClient = new FTPClient();
	    
	    ftpClient.connect(ftpAdress, ftpPort);
	    ftpClient.login(user, ftpPassword);
	    ftpClient.setFileType(FTP.BINARY_FILE_TYPE);
	    int replayCode = ftpClient.getReplyCode();
        if (!FTPReply.isPositiveCompletion(replayCode)) {
            throw new IOException("FTP server refused connection");
        }


	    if (!employeCsvFile.exists()) {
	        throw new FileNotFoundException("Le fichier source n'existe pas : " + employeCsvFile.getAbsolutePath());
	    }

	    try (FileInputStream inputStream = new FileInputStream(employeCsvFile)) {
	        boolean success = ftpClient.storeFile(ftpDestinationDirectory, inputStream);
	        
	        if (!success) {
	            String replyMessage = ftpClient.getReplyString();
	            throw new IOException("Échec du transfert FTP. Message du serveur : " + replyMessage);
	        }
	    } finally {
	        if (ftpClient.isConnected()) {
	            ftpClient.logout();
	            ftpClient.disconnect();
	        }
	    }
	}

	
}
