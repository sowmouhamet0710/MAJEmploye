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
import business.MiseAJourEmploye;
import dto.Employe;
import dto.Service;
import business.SendFile;

public class Main {
    public static void main(String[] args) {

        Properties params = new Properties();
        try (FileInputStream fis = new FileInputStream("params.properties")) {
            params.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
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

        String url = "jdbc:jdbcodbc:DSN=" + dsnName;

        
        Connection connection = Connexionhfsql.datasourceConnexion(url, connectionUser, connectionPassword);
        try {
            List<Employe> employes = Connexionhfsql.readEmployes(connection);
            FileGeneration fg = new FileGeneration();
            File employecsv = fg.generateCSVFile(employes);

            List<Service> services = Connexionhfsql.readServices(connection);
            FileGeneration fgs = new FileGeneration();
            File servicecsv = fgs.generateCSVFileServices(services);

            SendFile.sendFile(ftpUser, ftpPassword, port, targetFileDestination, ftpAdress,
                    List.of(employecsv, servicecsv));
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (connection != null && !connection.isClosed()) {
                    connection.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        Connection connectionMaj = null;
        try {
            List<File> files = MiseAJourEmploye.getemployesFiles(ftpUser, ftpPassword, port, targetFileDestination, ftpAdress);

            connectionMaj = Connexionhfsql.datasourceConnexion(url, connectionUser, connectionPassword);
            MiseAJourEmploye.synchroniser(connectionMaj, "services.csv", "serv_css", "NSERVICE");
            MiseAJourEmploye.synchroniser(connectionMaj, "employes.csv", "emp_css", "NEMPLOYE");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (connectionMaj != null && !connectionMaj.isClosed()) {
                    connectionMaj.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}