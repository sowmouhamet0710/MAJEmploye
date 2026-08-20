package testHyperfile;

import odbc.OdbcConnection;
import odbc.OdbcPreparedStatement;
import odbc.OdbcResultSet;

public class TestHFSQL {

    public static void main(String[] args) {

        OdbcConnection cnx =
                new OdbcConnection();

        try {

            cnx.connect("PTGSRV");
            //update
            long nb = cnx.executeUpdate(
                " UPDATE F4.EMPLOYE1 " +
                " SET NOM='SENE', PRENOM='MAMADOU' " +
                " WHERE MATRICULE='203484'"
            );

            System.out.println(
                nb + " ligne(s) modifi�e(s)");
            
            
            //insert
            nb = cnx.executeUpdate(
            	    "INSERT INTO F4.employe1 " +
            	    "(MATRICULE, NOM, PRENOM) " +
            	    "VALUES ('EMP002', 'NDIAYE', 'MAMADOU')"
            	);

            	System.out.println(nb + " ligne(s) ajout�e(s)");

            // avec PreparedStatement	
            	OdbcPreparedStatement ps =
            		    cnx.prepareStatement(
            		        "UPDATE F4.employe1 " +
            		        "SET NOM=?, PRENOM=? " +
            		        "WHERE MATRICULE=?");

            		ps.setString(1, "OUSMANE");
            		ps.setString(2, "OUSMANE");
            		ps.setString(3, "203484");

            		nb = ps.executeUpdate();

            		System.out.println(
            		    nb + " ligne(s) modifi�e(s)");

            		ps.close();
            		
            //select 
            	 
            	OdbcResultSet rs = cnx.executeQuery(
            		    " SELECT MATRICULE, NOM, PRENOM " +
            		    " FROM F4.employe1"
            		);

            		while (rs.next()) {

            		    System.out.println(
            		        rs.getString(1) + " | " +
            		        rs.getString(2) + " | " +
            		        rs.getString(3)
            		    );
            		}
        } finally {
            cnx.close();
        }
    }
}