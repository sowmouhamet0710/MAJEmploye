package main;

import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

import org.jasypt.exceptions.EncryptionOperationNotPossibleException;
import org.jasypt.util.text.BasicTextEncryptor;

import dao.Connexionhfsql;
import business.FileGeneration;
import dto.Employe;
import dto.Service;
import odbc.OdbcConnection;
import security.Decriptage;
import business.SendFile;

public class Main {
	static String dsnName;
    static String ftpAdress;
    static int port;
    static String ftpUser;
    static String connectionUser;
    static String connectionPassword ;
    static String ftpPassword;
    static String targetFileDestination;
    public static void main(String[] args) {

        Properties params = new Properties();
        try (FileInputStream fis = new FileInputStream("params.properties")) {
            params.load(fis);
        } catch (IOException e) {
            System.err.println("Impossible de charger le fichier params.properties : " + e.getMessage());
            return;
        }

        
			try {
				loadParameters(params);
			} catch (EncryptionOperationNotPossibleException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
		
        OdbcConnection connection = Connexionhfsql.datasourceConnexion(dsnName,connectionUser, connectionPassword);
        
        if (connection == null) {
            System.err.println("Echec critique : La connexion a la base de donnees HFSQL est NULL.");
            return;
        }

        try {
            
            List<Employe> employes = Connexionhfsql.readEmployes(connection);
            FileGeneration fg = new FileGeneration();
            File employecsv = fg.generateCSVFile(employes);

            
            List<Service> services = Connexionhfsql.readServices(connection);
            FileGeneration fgs = new FileGeneration();
            File servicecsv = fgs.generateCSVFileServices(services);

            // Envoi FTP des fichiers générés
            /*SendFile.sendFile(ftpUser, ftpPassword, port, targetFileDestination, ftpAdress,
                    List.of(employecsv, servicecsv));
            
            System.out.println("Processus termine avec succes ! Fichiers envoyes au FTP.");
            */
        } catch (Exception e) {
            System.err.println("Une erreur est survenue durant le traitement : ");
            e.printStackTrace();
        } finally {
            try {
                if (connection != null) {
                    connection.close();
                    System.out.println("Connexion HFSQL fermee.");
                }
            } catch (Exception e) {
                e.printStackTrace(); 
            }
        } 
    }

    private static void loadParameters(Properties params) throws IOException, EncryptionOperationNotPossibleException {
    	BasicTextEncryptor bte = new BasicTextEncryptor();
    	bte.setPassword("C5S_DSi"); 

    dsnName = bte.decrypt(Decriptage.getressourceBuddlecripteCast(params, "connection.name"));
    ftpAdress =bte.decrypt(Decriptage.getressourceBuddlecripteCast(params, "ftp.adress"));
    port = 	Integer.parseInt (Decriptage.getressourceBuddlecripteCast(params, "ftp.port"));
    ftpUser = bte.decrypt(Decriptage.getressourceBuddlecripteCast(params, "ftp.user"));
    connectionUser = bte.decrypt(Decriptage.getressourceBuddlecripteCast(params, "connection.user"));
    connectionPassword = bte.decrypt(Decriptage.getressourceBuddlecripteCast(params, "connection.password"));
    ftpPassword = bte.decrypt(Decriptage.getressourceBuddlecripteCast(params, "ftp.password"));
    targetFileDestination=Decriptage.getressourceBuddlecripteCast(params, "target.fileDestination");
	}
}