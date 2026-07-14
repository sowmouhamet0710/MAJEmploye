package main;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

import dao.Connexionhfsql;
import business.FileGeneration;
import dto.Employe;

public class Main {

	public static void main(String[] args) { 
		String url = "jdbc:jdbcodbc:DSN=BD_IBP";
        String user = "Admin";
        String password = "mouhasow03";
		Connection connection = Connexionhfsql.datasourceConnexion(url, user, password);
		try {
			List<Employe> employes = Connexionhfsql.readEmployes(connection);
			FileGeneration fg = new FileGeneration();
			fg.generateCSVFile(employes);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
