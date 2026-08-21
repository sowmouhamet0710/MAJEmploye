package main;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Properties;
import java.util.Set;
import java.util.stream.Collectors;

import org.jasypt.exceptions.EncryptionOperationNotPossibleException;
import org.jasypt.util.text.BasicTextEncryptor;

import business.MiseAJourEmploye;
import dao.Connexionhfsql;
import odbc.OdbcConnection;
import security.Decriptage;

public class MainMAJ {

    static String dsnName;
    static String ftpAdress;
    static int port;
    static String ftpUser;
    static String connectionUser;
    static String connectionPassword;
    static String ftpPassword;
    static String targetFileDestination;
    static String servicesParam;

    public static void main(String[] args) {

        Properties params = new Properties();

        try (FileInputStream fis = new FileInputStream("params.properties")) {
            params.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            return;
        }

        try {
			loadParameters(params);
		} catch (EncryptionOperationNotPossibleException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

        OdbcConnection connectionMaj = null;

        try {
            //MiseAJourEmploye.getemployesFiles(ftpUser,ftpPassword,port,targetFileDestination,ftpAdress);

            connectionMaj = Connexionhfsql.datasourceConnexion(dsnName,connectionUser,connectionPassword);

            MiseAJourEmploye.synchroniser(connectionMaj,"services.csv","serv_css","NSERVICE");

            Set<String> servicesCibles = Arrays.stream(servicesParam.split(","))
                    .map(String::trim)
                    .collect(Collectors.toSet());

            MiseAJourEmploye.synchroniserEmployes(connectionMaj,"employes.csv","emp_css","NEMPLOYE","NSERVICE",servicesCibles);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (connectionMaj != null) {
                    connectionMaj.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }


    private static void loadParameters(Properties params) throws IOException, EncryptionOperationNotPossibleException {
        BasicTextEncryptor bte = new BasicTextEncryptor();
        bte.setPassword("C5S_DSi");
        

        dsnName = bte.decrypt(Decriptage.getressourceBuddlecripteCast(params,"connection.name"));
        ftpAdress = bte.decrypt(Decriptage.getressourceBuddlecripteCast(params,"ftp.adress"));
        port =Integer.parseInt(params.getProperty("target.services").trim());
        ftpUser =bte.decrypt(Decriptage.getressourceBuddlecripteCast(params,"ftp.user"));
        connectionUser =bte.decrypt(Decriptage.getressourceBuddlecripteCast(params,"connection.user"));
        connectionPassword =bte.decrypt(Decriptage.getressourceBuddlecripteCast(params,"connection.password"));
        ftpPassword =bte.decrypt(Decriptage.getressourceBuddlecripteCast(params,"ftp.password"));
        targetFileDestination =params.getProperty("target.fileDestination").trim();
        servicesParam = params.getProperty("target.services").trim();

    }
    
}