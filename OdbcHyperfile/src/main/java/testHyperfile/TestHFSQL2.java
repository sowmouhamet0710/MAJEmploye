package testHyperfile;
import odbc.OdbcConnection;
import odbc.OdbcResultSet;

public class TestHFSQL2 {
 
	    public static void main(String[] args) {
	        OdbcConnection cnx =
	                new OdbcConnection();
	        try {
	        	// Nom de la source de donnees, utilisateur, mot de passe
	            cnx.connect("BD_IBP", "Admin", "mouhasow03");
	            cnx.executeUpdate(
	                "INSERT INTO Employe " +
	                "(MATRICULE,NOM,PRENOM) " +
	                "VALUES('EMP200','GAYE','OUSMANE')"
	            );
	            OdbcResultSet rs =
	                cnx.executeQuery(
	                    "SELECT MATRICULE,NOM,PRENOM " +
	                    "FROM F4.employe1");
	            while(rs.next()) {
	                System.out.println(
	                    rs.getString(1)
	                    + " | " +
	                    rs.getString(2)
	                    + " | " +
	                    rs.getString(3)
	                );
	            }
	            rs.close();
	        } finally {
	            cnx.close();
	        }
	    }
	}