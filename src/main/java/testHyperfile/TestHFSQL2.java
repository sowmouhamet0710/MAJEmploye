package testHyperfile;
import odbc.OdbcConnection;
import odbc.OdbcResultSet;
public class TestHFSQL2 {

	    public static void main(String[] args) {
	        OdbcConnection cnx =
	                new OdbcConnection();
	        try {
	        
	            cnx.connect("BD_IBP", "Admin", "mouhasow03");

	            
	            System.out.println("=== EMPLOYES ===");
	            OdbcResultSet rsEmp =
	                cnx.executeQuery(
	                    "SELECT NEMPLOYE,NOMEMPLOYE,NLOGIN " +
	                    "FROM Employe");
	            while(rsEmp.next()) {
	                System.out.println(
	                    rsEmp.getString(1)
	                    + " | " +
	                    rsEmp.getString(2)
	                    + " | " +
	                    rsEmp.getString(3)
	                );
	            }
	            rsEmp.close();

	            
	            System.out.println("\n\n=== SERVICES ===");
	            OdbcResultSet rsSrv =
	                cnx.executeQuery(
	                    "SELECT NSERVICE,NOMSERVICE,CODESERVICE " +
	                    "FROM Services");
	            while(rsSrv.next()) {
	                System.out.println(
	                    rsSrv.getString(1)
	                    + " | " +
	                    rsSrv.getString(2)
	                    + " | " +
	                    rsSrv.getString(3)
	                );
	            }
	            rsSrv.close();

	        } finally {
	            cnx.close();
	        }
	    }
	}