package business;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.apache.commons.net.ftp.FTP;
import org.apache.commons.net.ftp.FTPClient;

public class SendFile {
	public static void sendEmployeCsvFile (String user, String ftpPassword, String ftpDestinationDirectory, String ftpAdress, File employeCsvFile) {
		
        int port = 21;

        FTPClient ftpClient = new FTPClient();

        try {
            // 1. Connexion au serveur FTP
            ftpClient.connect(ftpAdress, port);
            ftpClient.login(user, ftpPassword);

            // 2. Activer le mode binaire (très important pour les images, zip, etc.)
            ftpClient.setFileType(FTP.BINARY_FILE_TYPE);

            // 3. Envoyer le fichier
            try (FileInputStream inputStream = new FileInputStream(employeCsvFile)) {
                boolean sendfile = ftpClient.storeFile(ftpDestinationDirectory, inputStream);
                if (sendfile) {
                    System.out.println("Fichier envoye avec succes !");
                } else {
                    System.out.println("Erreur lors de l'envoi du fichier.");
                }
            }

            // 4. Déconnexion
            ftpClient.logout();
            ftpClient.disconnect();

        } catch (IOException e) {
            e.printStackTrace();
        }
	}
}
