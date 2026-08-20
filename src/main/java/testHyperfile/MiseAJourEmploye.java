package testHyperfile;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MiseAJourEmploye {

    private static final String DSN = "BD_IBP";
    private static final String URL = "jdbc:odbc:" + DSN;
    private static final String USER = "Admin";
    private static final String PASSWORD = "mouhasow03";

    public static void main(String[] args) {

        String nemploye = "203484";
        String nouveauNom = "Diop";
        String nouveauPrenom = "Awa";

        String sql = "UPDATE EMPLOYE SET NOM = ?, PRENOM = ? WHERE NEMPLOYE = ?";

        try {
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC-ODBC introuvable : " + e.getMessage());
            return;
        }

        try (
        		 
        		Connection connexion = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst = connexion.prepareStatement(sql) ) {

            System.out.println("Connexion reussie a la base Hyperfile via ODBC.");

            pst.setString(1, nouveauNom);
            pst.setString(2, nouveauPrenom);
            pst.setString(3, nemploye);

            int lignesAffectees = pst.executeUpdate();

            if (lignesAffectees > 0) {
                System.out.println("Mise � jour r�ussie : " + lignesAffectees + " ligne(s) modifi�e(s).");
            } else {
                System.out.println("Aucun employe trouve avec ce nemploye : " + nemploye);
            }

        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de la connexion ou de la mise a jour : " + e.getMessage());
        }
    }
}