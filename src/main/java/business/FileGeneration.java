package business;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import dto.Employe;
import dto.Service;

public class FileGeneration {

    private static String boolToStr(Boolean b) {
        if (b == null) {
            return "";
        }
        return b ? "1" : "0";
    }

    public File generateCSVFile(List<Employe> employes) {

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDelimiter(';')
                .setHeader("NEMPLOYE", "NOMEMPLOYE", "ADRESSEEMPLOY", "VILLEEMPLOY", "DATEENTREE", "NLOGIN", "POINTPAUSE", "NFONCTION", "NSERVICE", "STATUTEMPLOYE", "AUTORISEPOINT", "AUTORISEFERIE", "AUTORISEPMANUEL", "EMPREINTENEW", "DERNIERPOINTAGE", "POSITIONPOINT", "BASEPAYE", "BASEMENSUEL", "POINTAGELB", "NCATEGORIE", "DATESORTIE", "IDEQUIPE", "SEXEEMPL", "DAYOFF", "SEMREFERENCE", "FREQUENCEJREPOS", "JOURMINREPOS", "JOURMAXREPOS", "NHORAIREB", "TELEPHONE", "DERNSEMTRAITE", "DERNREPORT", "SOMMEIL", "OUVERTUREPORTE", "CATEGORIESOC", "RETRAITE", "DATESOMMEIL", "SECTIONEMPLOYE", "CATEGORIEPOSTE", "ANCIENMAT", "VEHICULE", "RESTAURATION", "DATENAISSANCEEMPL", "OUVREPORTE2", "POSTE", "EDITIONBADGE", "IDENTITEEMPLOTE", "CIDENTITE", "IDPERSONSERVICE", "DIRECTPOINTAGE", "AFFECTATIONSERV", "BORNEAFFECTE", "AUTREMATRICULE", "ESTENREEL", "BADGEIND", "TENUETRAVAIL", "GILETSIGNALISATION", "CASQUEPROTECTION", "CHAUSSURESECURITE", "CASQUEANTIBRUIT", "LUNETTEMASQVISUEL", "GANTPROTECTION", "MASQUEPULMONAIRE", "HARNAISSECURITE", "IMPERMEABLEPROTECTION", "GROUPESANGUIN", "STATUTCAT", "CARTERFID", "SELECTDROIT", "SELECTGAUCHE", "CUMULREPOSACQUIS", "CUMULCONSOMME", "CUMULDEMANDE", "CUMULREPOSNMOINS1", "POINTAGEWKNONGENERE", "VALEURTRANSFEREREPOS", "ESTVISITE", "IDZONEGEOGRAPHIQUE", "NOMZONE", "DOMICILELATITUDE", "DOMICILELONGITUDE", "STOCKTICKETSREPAS")
                .build();

        File file = new File("employes.csv");

        try (FileWriter out = new FileWriter(file);
             CSVPrinter printer = new CSVPrinter(out, format)) {

            for (Employe emp : employes) {
                printer.printRecord(emp.getnEmploye(),emp.getNomEmploye(),emp.getAdresseEmploy(),emp.getVilleEmploy(),emp.getDateEntree(),emp.getnLogin(),boolToStr(emp.getPointPause()),emp.getnFonction(),emp.getnService(),emp.getStatutEmploye(),emp.getAutorisePoint(),emp.getAutoriseFerie(),boolToStr(emp.getAutorisePManuel()),boolToStr(emp.getEmpreinteNew()),emp.getDernierPointage(),emp.getPositionPoint(),emp.getBasePaye(),emp.getBaseMensuel(),emp.getPointageLb(),emp.getnCategorie(),emp.getDateSortie(),emp.getIdEquipe(),emp.getSexeEmpl(),emp.getDayOff(),emp.getSemReference(),emp.getFrequenceJRepos(),emp.getJourMinRepos(),emp.getJourMaxRepos(),emp.getnHoraireB(),emp.getTelephone(),emp.getDernSemTraite(),emp.getDernReport(),boolToStr(emp.getSommeil()),boolToStr(emp.getOuverturePorte()),emp.getCategorieSoc(),boolToStr(emp.getRetraite()),emp.getDateSommeil(),emp.getSectionEmploye(),emp.getCategoriePoste(),emp.getAncienMat(),boolToStr(emp.getVehicule()),boolToStr(emp.getRestauration()),emp.getDateNaissanceEmpl(),boolToStr(emp.getOuvrePorte2()),emp.getPoste(),boolToStr(emp.getEditionBadge()),emp.getIdentiteEmplote(),emp.getcIdentite(),emp.getIdPersonService(),boolToStr(emp.getDirectPointage()),emp.getAffectationServ(),emp.getBorneAffecte(),emp.getAutreMatricule(),boolToStr(emp.getEstEnreel()),emp.getBadgeInd(),boolToStr(emp.getTenueTravail()),boolToStr(emp.getGiletSignalisation()),boolToStr(emp.getCasqueProtection()),boolToStr(emp.getChaussureSecurite()),boolToStr(emp.getCasqueAntibruit()),boolToStr(emp.getLunetteMasqVisuel()),boolToStr(emp.getGantProtection()),boolToStr(emp.getMasquePulmonaire()),boolToStr(emp.getHarnaisSecurite()),boolToStr(emp.getImpermeableProtection()),emp.getGroupeSanguin(),emp.getStatutCat(),emp.getCarteRfid(),boolToStr(emp.getSelectDroit()),boolToStr(emp.getSelectGauche()),emp.getCumulReposAcquis(),emp.getCumulConsomme(),emp.getCumulDemande(),emp.getCumulReposNMoins1(),boolToStr(emp.getPointageWkNonGenere()),emp.getValeurTransfereRepos(),boolToStr(emp.getEstVisite()),emp.getIdZoneGeographique(),emp.getNomZone(),emp.getDomicileLatitude(),emp.getDomicileLongitude(),emp.getStockTicketsRepas());
            }

            System.out.println("Fichier CSV employes genere avec succes !");
            System.out.println("Emplacement : " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }

        return file;
    }

    public File generateCSVFileServices(List<Service> services) {

        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setDelimiter(';')
                .setHeader("NSERVICE", "NOMSERVICE", "NDEPARTEMENT", "CODESERVICE", "BASEHEBDOSERV", "NOMDEPARTEMENT")
                .build();

        File file = new File("services.csv");

        try (FileWriter out = new FileWriter(file);
             CSVPrinter printer = new CSVPrinter(out, format)) {

        	for (Service serv : services) {
        	    printer.printRecord(serv.getnService(), serv.getNomService(), serv.getnDepartement(), serv.getCodeService(), serv.getBaseHebdoServ(), serv.getNomDepartement());
        	}

            System.out.println("Fichier CSV services genere avec succes !");
            System.out.println("Emplacement : " + file.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }

        return file;
    }

}