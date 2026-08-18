package testHyperfile;

import odbc.OdbcConnection;
import odbc.OdbcPreparedStatement;

public class TestTransaction {

	public TestTransaction() {
		// TODO Auto-generated constructor stub
	}
	
	public static void main(String[] args) {
		
	
	OdbcConnection cnx =
		    new OdbcConnection();

		try {

		    cnx.connect("PTGSRV");

		    cnx.setAutoCommit(false);
		    
		    // Ajout d'un enregistrement
		    OdbcPreparedStatement ps1 =
		        cnx.prepareStatement(
		            "INSERT INTO F4.employe1 " +
		            "(MATRICULE,NOM,PRENOM) " +
		            "VALUES(?,?,?)");

		    ps1.setString(1, "EMP500");
		    ps1.setString(2, "DIOP");
		    ps1.setString(3, "MAMADOU");

		    ps1.executeUpdate();
		    
		    // Modification du compteur
		    OdbcPreparedStatement ps2 =
		        cnx.prepareStatement(
		            "UPDATE F4.compteur " +
		            "SET valeur=valeur+1");

		    ps2.executeUpdate();
		    
		    // vider la table 
		    OdbcPreparedStatement ps3 =
			        cnx.prepareStatement(
			            "DELETE FROM F4.employe1 where MATRICULE= ?");

			    ps3.setString(1, "EMP002");
			    ps3.executeUpdate();  
		    
		   // cnx.rollback();
		    cnx.commit();

		    System.out.println("Transaction validée");

		} catch(Exception e) {

		    cnx.rollback();

		    System.out.println(
		        "Transaction annulée");

		    e.printStackTrace();

		} finally {

		    cnx.close();
		}
		
	}
}



