package dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.sun.jna.Pointer;

import dto.Employe;
import dto.Service;
import odbc.OdbcConnection;
import odbc.OdbcPreparedStatement;
import odbc.OdbcResultSet;

import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.Date;

	public class Connexionhfsql {
	

	    public static OdbcConnection datasourceConnexion(String dsn, String user, String password) {
	        try {
	            // Chargement du pilote JDBC-ODBC de CData	            
	            // Établissement de la connexion
	            //Connection conn = DriverManager.getConnection(url, user, password);
	            OdbcConnection conn = new OdbcConnection().connect(dsn,user,password);
	            System.out.println("Connexion reussie a la base HFSQL via ODBC");
	            return conn;
	        }  
	         catch (Exception e) {
	            System.err.println("Erreur de connexion SQL : " + e.getMessage());
	        }
	        return null;
	    }

	    public static void main(String[] args) {
	        // Exemple d'appel avec un DSN existant
	        String url = "jdbc:odbc:DSN=BD_IBP;";
	        String user = "admin";
	        String password = "mouhasow03";

	        OdbcConnection maConnexion = datasourceConnexion(url, user, password);
	    }

    private static Integer safeGetInt(OdbcResultSet rs, int col) throws SQLException {
        String s = rs.getString(col);
        if (s == null || s.trim().isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Double safeGetDouble(OdbcResultSet rs, int col) throws SQLException {
        String s = rs.getString(col);
        if (s == null || s.trim().isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static Boolean safeGetBoolean(OdbcResultSet rs, int col) throws SQLException {
        String s = rs.getString(col);
        if (s == null || s.trim().isEmpty()) {
            return null;
        }
        s = s.trim();
        return s.equals("1") || s.equalsIgnoreCase("true");
    }

    public static List<Employe> readEmployes(OdbcConnection connection) throws SQLException {
        List<Employe> employes = new ArrayList<>();
        
        OdbcPreparedStatement stmt = connection.prepareStatement("SELECT * FROM EMPLOYE WHERE SOMMEIL = 0");
        OdbcResultSet rs = stmt.executeQuery();      
        while (rs.next()) {
            String NEMPLOYE = rs.getString(1);
            String NOMEMPLOYE = rs.getString(2);
            String ADRESSEEMPLOY = rs.getString(3);
            String VILLEEMPLOY = rs.getString(4);
            Date dateEntreeSql = (Date)rs.getDate(5);
            LocalDate DATEENTREE = (dateEntreeSql != null) ? dateEntreeSql.toLocalDate() : null;
            String NLOGIN = rs.getString(6);
            Boolean POINTPAUSE = safeGetBoolean(rs, 7);
            String NFONCTION = rs.getString(8);
            String NSERVICE = rs.getString(9);
            Integer STATUTEMPLOYE = safeGetInt(rs, 10);
            Integer AUTORISEPOINT = safeGetInt(rs, 11);
            Integer AUTORISEFERIE = safeGetInt(rs, 12);
            Boolean AUTORISEPMANUEL = safeGetBoolean(rs, 13);
            Boolean EMPREINTENEW = safeGetBoolean(rs, 14);
            Integer DERNIERPOINTAGE = safeGetInt(rs, 15);
            Integer POSITIONPOINT = safeGetInt(rs, 16);
            Integer BASEPAYE = safeGetInt(rs, 17);
            Integer BASEMENSUEL = safeGetInt(rs, 18);
            Integer POINTAGELB = safeGetInt(rs, 19);
            String NCATEGORIE = rs.getString(20);
            Date dateSortieSql = (Date)rs.getDate(21);
            LocalDate DATESORTIE = (dateSortieSql != null) ? dateSortieSql.toLocalDate() : null;
            String IDEQUIPE = rs.getString(22);
            String SEXEEMPL = rs.getString(23);
            Integer DAYOFF = safeGetInt(rs, 24);
            Integer SEMREFERENCE = safeGetInt(rs, 25);
            Integer FREQUENCEJREPOS = safeGetInt(rs, 26);
            Integer JOURMINREPOS = safeGetInt(rs, 27);
            Integer JOURMAXREPOS = safeGetInt(rs, 28);
            String NhoraireB = rs.getString(29);
            String TELEPHONE = rs.getString(30);
            Integer DERNSEMTRAITE = safeGetInt(rs, 31);
            Integer DERNREPORT = safeGetInt(rs, 32);
            Boolean SOMMEIL = safeGetBoolean(rs, 33);
            Boolean OUVERTUREPORTE = safeGetBoolean(rs, 34);
            String CATEGORIESOC = rs.getString(35);
            Boolean RETRAITE = safeGetBoolean(rs, 36);
            Date dateSommeilSql = (Date)rs.getDate(37);
            LocalDate DATESOMMEIL = (dateSommeilSql != null) ? dateSommeilSql.toLocalDate() : null;
            String SECTIONEMPLOYE = rs.getString(38);
            String CATEGORIEPOSTE = rs.getString(39);
            String ANCIENMAT = rs.getString(40);
            Boolean VEHICULE = safeGetBoolean(rs, 41);
            Boolean RESTAURATION = safeGetBoolean(rs, 42);
            Date dateNaissanceEmplSql = (Date)rs.getDate(43);
            LocalDate DATENAISSANCEEMPL = (dateNaissanceEmplSql != null) ? dateNaissanceEmplSql.toLocalDate() : null;
            Boolean OUVREPORTE2 = safeGetBoolean(rs, 44);
            String POSTE = rs.getString(45);
            Boolean EDITIONBADGE = safeGetBoolean(rs, 46);
            String IDENTITEEMPLOTE = rs.getString(47);
            String CIDENTITE = rs.getString(48);
            String IDPERSONSERVICE = rs.getString(49);
            Boolean DIRECTPOINTAGE = safeGetBoolean(rs, 50);
            String AFFECTATIONSERV = rs.getString(51);
            String BORNEAFFECTE = rs.getString(52);
            String AUTREMATRICULE = rs.getString(53);
            Boolean ESTENREEL = safeGetBoolean(rs, 54);
            String BADGEIND = rs.getString(55);
            Boolean TENUETRAVAIL = safeGetBoolean(rs, 56);
            Boolean GILETSIGNALISATION = safeGetBoolean(rs, 57);
            Boolean CASQUEPROTECTION = safeGetBoolean(rs, 58);
            Boolean CHAUSSURESECURITE = safeGetBoolean(rs, 59);
            Boolean CASQUEANTIBRUIT = safeGetBoolean(rs, 60);
            Boolean LUNETTEMASQVISUEL = safeGetBoolean(rs, 61);
            Boolean GANTPROTECTION = safeGetBoolean(rs, 62);
            Boolean MASQUEPULMONAIRE = safeGetBoolean(rs, 63);
            Boolean HARNAISSECURITE = safeGetBoolean(rs, 64);
            Boolean IMPERMEABLEPROTECTION = safeGetBoolean(rs, 65);
            String GROUPESANGUIN = rs.getString(66);
            Integer STATUTCAT = safeGetInt(rs, 67);
            String CARTERFID = rs.getString(68);
            Boolean SELECTDROIT = safeGetBoolean(rs, 69);
            Boolean SELECTGAUCHE = safeGetBoolean(rs, 70);
            Integer CUMULREPOSACQUIS = safeGetInt(rs, 71);
            Integer CUMULCONSOMME = safeGetInt(rs, 72);
            Integer CUMULDEMANDE = safeGetInt(rs, 73);
            Integer CUMULREPOSNMOINS1 = safeGetInt(rs, 74);
            Boolean POINTAGEWKNONGENERE = safeGetBoolean(rs, 75);
            Integer VALEURTRANSFEREREPOS = safeGetInt(rs, 76);
            Boolean ESTVISITE = safeGetBoolean(rs, 77);
            String IDZONEGEOGRAPHIQUE = rs.getString(78);
            String NOMZONE = rs.getString(79);
            Double DOMICILELATITUDE = safeGetDouble(rs, 80);
            Double DOMICILELONGITUDE = safeGetDouble(rs, 81);
            Integer STOCKTICKETSREPAS = safeGetInt(rs, 82);

            Employe currentEmploye = new Employe(NEMPLOYE, NOMEMPLOYE, ADRESSEEMPLOY, VILLEEMPLOY, DATEENTREE, NLOGIN, POINTPAUSE, NFONCTION, NSERVICE, STATUTEMPLOYE, AUTORISEPOINT, AUTORISEFERIE, AUTORISEPMANUEL, EMPREINTENEW, DERNIERPOINTAGE, POSITIONPOINT, BASEPAYE, BASEMENSUEL, POINTAGELB, NCATEGORIE, DATESORTIE, IDEQUIPE, SEXEEMPL, DAYOFF, SEMREFERENCE, FREQUENCEJREPOS, JOURMINREPOS, JOURMAXREPOS, NhoraireB, TELEPHONE, DERNSEMTRAITE, DERNREPORT, SOMMEIL, OUVERTUREPORTE, CATEGORIESOC, RETRAITE, DATESOMMEIL, SECTIONEMPLOYE, CATEGORIEPOSTE, ANCIENMAT, VEHICULE, RESTAURATION, DATENAISSANCEEMPL, OUVREPORTE2, POSTE, EDITIONBADGE, IDENTITEEMPLOTE, CIDENTITE, IDPERSONSERVICE, DIRECTPOINTAGE, AFFECTATIONSERV, BORNEAFFECTE, AUTREMATRICULE, ESTENREEL, BADGEIND, TENUETRAVAIL, GILETSIGNALISATION, CASQUEPROTECTION, CHAUSSURESECURITE, CASQUEANTIBRUIT, LUNETTEMASQVISUEL, GANTPROTECTION, MASQUEPULMONAIRE, HARNAISSECURITE, IMPERMEABLEPROTECTION, GROUPESANGUIN, STATUTCAT, CARTERFID, SELECTDROIT, SELECTGAUCHE, CUMULREPOSACQUIS, CUMULCONSOMME, CUMULDEMANDE, CUMULREPOSNMOINS1, POINTAGEWKNONGENERE, VALEURTRANSFEREREPOS, ESTVISITE, IDZONEGEOGRAPHIQUE, NOMZONE, DOMICILELATITUDE, DOMICILELONGITUDE, STOCKTICKETSREPAS);
            employes.add(currentEmploye);
            System.out.println(NEMPLOYE + " - " + NOMEMPLOYE + " - " + ADRESSEEMPLOY + " - " + VILLEEMPLOY + " - " + DATEENTREE + " - " + NLOGIN + " - " + POINTPAUSE + " - " + NFONCTION + " - " + NSERVICE + " - " + STATUTEMPLOYE + " - " + AUTORISEPOINT + " - " + AUTORISEFERIE + " - " + AUTORISEPMANUEL + " - " + EMPREINTENEW + " - " + DERNIERPOINTAGE + " - " + POSITIONPOINT + " - " + BASEPAYE + " - " + BASEMENSUEL + " - " + POINTAGELB + " - " + NCATEGORIE + " - " + DATESORTIE + " - " + IDEQUIPE + " - " + SEXEEMPL + " - " + DAYOFF + " - " + SEMREFERENCE + " - " + FREQUENCEJREPOS + " - " + JOURMINREPOS + " - " + JOURMAXREPOS + " - " + NhoraireB + " - " + TELEPHONE + " - " + DERNSEMTRAITE + " - " + DERNREPORT + " - " + SOMMEIL + " - " + OUVERTUREPORTE + " - " + CATEGORIESOC + " - " + RETRAITE + " - " + DATESOMMEIL + " - " + SECTIONEMPLOYE + " - " + CATEGORIEPOSTE + " - " + ANCIENMAT + " - " + VEHICULE + " - " + RESTAURATION + " - " + DATENAISSANCEEMPL + " - " + OUVREPORTE2 + " - " + POSTE + " - " + EDITIONBADGE + " - " + IDENTITEEMPLOTE + " - " + CIDENTITE + " - " + IDPERSONSERVICE + " - " + DIRECTPOINTAGE + " - " + AFFECTATIONSERV + " - " + BORNEAFFECTE + " - " + AUTREMATRICULE + " - " + ESTENREEL + " - " + BADGEIND + " - " + TENUETRAVAIL + " - " + GILETSIGNALISATION + " - " + CASQUEPROTECTION + " - " + CHAUSSURESECURITE + " - " + CASQUEANTIBRUIT + " - " + LUNETTEMASQVISUEL + " - " + GANTPROTECTION + " - " + MASQUEPULMONAIRE + " - " + HARNAISSECURITE + " - " + IMPERMEABLEPROTECTION + " - " + GROUPESANGUIN + " - " + STATUTCAT + " - " + CARTERFID + " - " + SELECTDROIT + " - " + SELECTGAUCHE + " - " + CUMULREPOSACQUIS + " - " + CUMULCONSOMME + " - " + CUMULDEMANDE + " - " + CUMULREPOSNMOINS1 + " - " + POINTAGEWKNONGENERE + " - " + VALEURTRANSFEREREPOS + " - " + ESTVISITE + " - " + IDZONEGEOGRAPHIQUE + " - " + NOMZONE + " - " + DOMICILELATITUDE + " - " + DOMICILELONGITUDE + " - " + STOCKTICKETSREPAS);
        }
        rs.close();
        stmt.close();

        return employes;
    }

    public static List<Service> readServices(OdbcConnection connection) throws SQLException {
    	 List<Service> services = new ArrayList<>();
         
         OdbcPreparedStatement stmt = connection.prepareStatement("SELECT * FROM SERVICES");
         OdbcResultSet rs = stmt.executeQuery();  
        while (rs.next()) {
            String NSERVICE = rs.getString(1);
            String NOMSERVICE = rs.getString(2);
            String NDEPARTEMENT = rs.getString(3);
            String CODESERVICE = rs.getString(4);
            Integer BASEHEBDOSERV = safeGetInt(rs, 5);
            String NOMDEPARTEMENT = rs.getString(6);

            Service currentService = new Service(NSERVICE, NOMSERVICE, NDEPARTEMENT, CODESERVICE, BASEHEBDOSERV, NOMDEPARTEMENT);
            services.add(currentService);
            System.out.println(NSERVICE + " - " + NOMSERVICE + " - " + NDEPARTEMENT + " - " + CODESERVICE + " - " + BASEHEBDOSERV + " - " + NOMDEPARTEMENT);
        }
        rs.close();
        stmt.close();
        connection.close();

        return services;
    }

}