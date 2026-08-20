package main;

import java.io.FileInputStream;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

import dao.Connexionhfsql;
import business.FileGeneration;
import dto.Employe;
import dto.Service;
import odbc.OdbcConnection;
import business.SendFile;

public class Main {
    public static void main(String[] args) {

        Properties params = new Properties();
        try (FileInputStream fis = new FileInputStream("params.properties")) {
            params.load(fis);
        } catch (IOException e) {
            System.err.println("Impossible de charger le fichier params.properties : " + e.getMessage());
            return;
        }

        String dsnName = params.getProperty("connection.name");
        String ftpAdress = params.getProperty("ftp.adress");
        int port = Integer.parseInt(params.getProperty("ftp.port"));
        String ftpUser = params.getProperty("ftp.user");
        String connectionUser = params.getProperty("connection.user");
        String connectionPassword = params.getProperty("connection.password");
        String ftpPassword = params.getProperty("ftp.password");
        String targetFileDestination = params.getProperty("target.fileDestination");

       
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
}
