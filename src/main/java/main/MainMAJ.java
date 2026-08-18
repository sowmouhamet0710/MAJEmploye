package main;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;

import business.MiseAJourEmploye;
import dao.Connexionhfsql;

public class MainMAJ {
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
        String servicesParam =params.getProperty("target.services");

        String url = "jdbc:jdbcodbc:DSN=" + dsnName;


        Connection connectionMaj = Connexionhfsql.datasourceConnexion(url, connectionUser, connectionPassword);
        try {
           // MiseAJourEmploye.getemployesFiles(ftpUser, ftpPassword, port, targetFileDestination, ftpAdress);

            connectionMaj = Connexionhfsql.datasourceConnexion(url, connectionUser, connectionPassword);
            MiseAJourEmploye.synchroniser(connectionMaj, "services.csv", "serv_css", "NSERVICE");
            Set<String> servicesCibles = Arrays.stream(servicesParam.split(","))
                    .map(String::trim)
                    .collect(Collectors.toSet());

            MiseAJourEmploye.synchroniserEmployes(connectionMaj, "employes.csv", "emp_css", "NEMPLOYE", "NSERVICE", servicesCibles);        } catch (Exception e) {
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
