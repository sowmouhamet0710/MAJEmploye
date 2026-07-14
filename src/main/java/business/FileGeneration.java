package business;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import dto.Employe;

public class FileGeneration {

    // Convertit un Boolean en "1" (coché), "0" (non coché), ou "" (valeur absente)
    private static String boolToStr(Boolean b) {
        if (b == null) {
            return "";
        }
        return b ? "1" : "0";
    }

    // Convertit une valeur (potentiellement null) en texte, sans jamais afficher "null" 
    private static String safeStr(Object value) {
        return (value == null) ? "" : value.toString();
    }

    // Complète une valeur avec des espaces pour occuper une largeur fixe
    private static String pad(Object value, int width) {
        String s = safeStr(value);
        if (s.length() > width) {
            s = s.substring(0, width - 1) + " "; // coupe si trop long, pour ne jamais déborder sur la colonne suivante
        }
        return String.format("%-" + width + "s", s);
    }

    // Génère un fichier texte lisible (colonnes alignées par des espaces), ouvrable dans Notepad/VS Code/Excel sans réglage manuel

    public File generateCSVFile(List<Employe> employes) {

        // Définit le format du CSV (avec des en-têtes)
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDelimiter(';')
                .setHeader("NEMPLOYE", "NOMEMPLOYE", "ADRESSEEMPLOY", "VILLEEMPLOY", "DATEENTREE", "NLOGIN", "POINTPAUSE", "NFONCTION", "NSERVICE", "STATUTEMPLOYE", "AUTORISEPOINT", "AUTORISEFERIE", "AUTORISEPMANUEL", "EMPREINTENEW", "DERNIERPOINTAGE", "POSITIONPOINT", "BASEPAYE", "BASEMENSUEL", "POINTAGELB", "NCATEGORIE", "DATESORTIE", "IDEQUIPE", "SEXEEMPL", "DAYOFF", "SEMREFERENCE", "FREQUENCEJREPOS", "JOURMINREPOS", "JOURMAXREPOS", "NHORAIREB", "TELEPHONE", "DERNSEMTRAITE", "DERNREPORT", "SOMMEIL", "OUVERTUREPORTE", "CATEGORIESOC", "RETRAITE", "DATESOMMEIL", "SECTIONEMPLOYE", "CATEGORIEPOSTE", "ANCIENMAT", "VEHICULE", "RESTAURATION", "DATENAISSANCEEMPL", "OUVREPORTE2", "POSTE", "EDITIONBADGE", "IDENTITEEMPLOTE", "CIDENTITE", "IDPERSONSERVICE", "DIRECTPOINTAGE", "AFFECTATIONSERV", "BORNEAFFECTE", "AUTREMATRICULE", "ESTENREEL", "BADGEIND", "TENUETRAVAIL", "GILETSIGNALISATION", "CASQUEPROTECTION", "CHAUSSURESECURITE", "CASQUEANTIBRUIT", "LUNETTEMASQVISUEL", "GANTPROTECTION", "MASQUEPULMONAIRE", "HARNAISSECURITE", "IMPERMEABLEPROTECTION", "GROUPESANGUIN", "STATUTCAT", "CARTERFID", "SELECTDROIT", "SELECTGAUCHE", "CUMULREPOSACQUIS", "CUMULCONSOMME", "CUMULDEMANDE", "CUMULREPOSNMOINS1", "POINTAGEWKNONGENERE", "VALEURTRANSFEREREPOS", "ESTVISITE", "IDZONEGEOGRAPHIQUE", "NOMZONE", "DOMICILELATITUDE", "DOMICILELONGITUDE", "STOCKTICKETSREPAS")
                .build();

        File file = new File("employes.csv");

        try (FileWriter out = new FileWriter(file);
             CSVPrinter printer = new CSVPrinter(out, format)) {

            // Ajout des lignes de données 
            for (Employe emp : employes) {
                printer.printRecord(emp.getnEmploye(),emp.getNomEmploye(),emp.getAdresseEmploy(),emp.getVilleEmploy(),emp.getDateEntree(),emp.getnLogin(),boolToStr(emp.getPointPause()),emp.getnFonction(),emp.getnService(),emp.getStatutEmploye(),emp.getAutorisePoint(),emp.getAutoriseFerie(),boolToStr(emp.getAutorisePManuel()),boolToStr(emp.getEmpreinteNew()),emp.getDernierPointage(),emp.getPositionPoint(),emp.getBasePaye(),emp.getBaseMensuel(),emp.getPointageLb(),emp.getnCategorie(),emp.getDateSortie(),emp.getIdEquipe(),emp.getSexeEmpl(),emp.getDayOff(),emp.getSemReference(),emp.getFrequenceJRepos(),emp.getJourMinRepos(),emp.getJourMaxRepos(),emp.getnHoraireB(),emp.getTelephone(),emp.getDernSemTraite(),emp.getDernReport(),boolToStr(emp.getSommeil()),boolToStr(emp.getOuverturePorte()),emp.getCategorieSoc(),boolToStr(emp.getRetraite()),emp.getDateSommeil(),emp.getSectionEmploye(),emp.getCategoriePoste(),emp.getAncienMat(),boolToStr(emp.getVehicule()),boolToStr(emp.getRestauration()),emp.getDateNaissanceEmpl(),boolToStr(emp.getOuvrePorte2()),emp.getPoste(),boolToStr(emp.getEditionBadge()),emp.getIdentiteEmplote(),emp.getcIdentite(),emp.getIdPersonService(),boolToStr(emp.getDirectPointage()),emp.getAffectationServ(),emp.getBorneAffecte(),emp.getAutreMatricule(),boolToStr(emp.getEstEnreel()),emp.getBadgeInd(),boolToStr(emp.getTenueTravail()),boolToStr(emp.getGiletSignalisation()),boolToStr(emp.getCasqueProtection()),boolToStr(emp.getChaussureSecurite()),boolToStr(emp.getCasqueAntibruit()),boolToStr(emp.getLunetteMasqVisuel()),boolToStr(emp.getGantProtection()),boolToStr(emp.getMasquePulmonaire()),boolToStr(emp.getHarnaisSecurite()),boolToStr(emp.getImpermeableProtection()),emp.getGroupeSanguin(),emp.getStatutCat(),emp.getCarteRfid(),boolToStr(emp.getSelectDroit()),boolToStr(emp.getSelectGauche()),emp.getCumulReposAcquis(),emp.getCumulConsomme(),emp.getCumulDemande(),emp.getCumulReposNMoins1(),boolToStr(emp.getPointageWkNonGenere()),emp.getValeurTransfereRepos(),boolToStr(emp.getEstVisite()),emp.getIdZoneGeographique(),emp.getNomZone(),emp.getDomicileLatitude(),emp.getDomicileLongitude(),emp.getStockTicketsRepas());
            }

            System.out.println("Fichier CSV genere avec succes !");
            System.out.println("Emplacement : " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }

        return file;
    }

}