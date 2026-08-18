package testHyperfile;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MiseAJourEmploye {

    private static final String DSN = "PTGSRV";
    private static final String URL = "jdbc:odbc:" + DSN;
    private static final String USER = "usr";
    private static final String PASSWORD = "usr";

    public static void main(String[] args) {

        String matricule = "203484";
        String nouveauNom = "Diop";
        String nouveauPrenom = "Awa";

        String sql = "UPDATE EMPLOYE1 SET NOM = ?, PRENOM = ? WHERE MATRICULE = ?";

        try {
            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
        } catch (ClassNotFoundException e) {
            System.err.println("Driver JDBC-ODBC introuvable : " + e.getMessage());
            return;
        }

        try (
        		 
        		Connection connexion = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pst = connexion.prepareStatement(sql) ) {

            System.out.println("Connexion réussie à la base Hyperfile via ODBC.");

            pst.setString(1, nouveauNom);
            pst.setString(2, nouveauPrenom);
            pst.setString(3, matricule);

            int lignesAffectees = pst.executeUpdate();

            if (lignesAffectees > 0) {
                System.out.println("Mise à jour réussie : " + lignesAffectees + " ligne(s) modifiée(s).");
            } else {
                System.out.println("Aucun employé trouvé avec ce matricule : " + matricule);
            }

        } catch (SQLException e) {
            System.err.println("Erreur SQL lors de la connexion ou de la mise à jour : " + e.getMessage());
        }
    }
}