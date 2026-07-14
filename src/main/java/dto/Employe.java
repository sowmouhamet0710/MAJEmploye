package dto;

import java.time.LocalDate;
import java.util.Objects;

public class Employe {

    private String nEmploye;
    private String nomEmploye;
    private String adresseEmploy;
    private String villeEmploy;
    private LocalDate dateEntree;
    private String nLogin;
    private Boolean pointPause;
    private String nFonction;
    private String nService;
    private Integer statutEmploye;
    private Integer autorisePoint;
    private Integer autoriseFerie;
    private Boolean autorisePManuel;
    private Boolean empreinteNew;
    private Integer dernierPointage;
    private Integer positionPoint;
    private Integer basePaye;
    private Integer baseMensuel;
    private Integer pointageLb;
    private String nCategorie;
    private LocalDate dateSortie;
    private String idEquipe;
    private String sexeEmpl;
    private Integer dayOff;
    private Integer semReference;
    private Integer frequenceJRepos;
    private Integer jourMinRepos;
    private Integer jourMaxRepos;
    private String nHoraireB;
    private String telephone;
    private Integer dernSemTraite;
    private Integer dernReport;
    private Boolean sommeil;
    private Boolean ouverturePorte;
    private String categorieSoc;
    private Boolean retraite;
    private LocalDate dateSommeil;
    private String sectionEmploye;
    private String categoriePoste;
    private String ancienMat;
    private Boolean vehicule;
    private Boolean restauration;
    private LocalDate dateNaissanceEmpl;
    private Boolean ouvrePorte2;
    private String poste;
    private Boolean editionBadge;
    private String identiteEmplote;
    private String cIdentite;
    private String idPersonService;
    private Boolean directPointage;
    private String affectationServ;
    private String borneAffecte;
    private String autreMatricule;
    private Boolean estEnreel;
    private String badgeInd;
    private Boolean tenueTravail;
    private Boolean giletSignalisation;
    private Boolean casqueProtection;
    private Boolean chaussureSecurite;
    private Boolean casqueAntibruit;
    private Boolean lunetteMasqVisuel;
    private Boolean gantProtection;
    private Boolean masquePulmonaire;
    private Boolean harnaisSecurite;
    private Boolean impermeableProtection;
    private String groupeSanguin;
    private Integer statutCat;
    private String carteRfid;
    private Boolean selectDroit;
    private Boolean selectGauche;
    private Integer cumulReposAcquis;
    private Integer cumulConsomme;
    private Integer cumulDemande;
    private Integer cumulReposNMoins1;
    private Boolean pointageWkNonGenere;
    private Integer valeurTransfereRepos;
    private Boolean estVisite;
    private String idZoneGeographique;
    private String nomZone;
    private Double domicileLatitude;
    private Double domicileLongitude;
    private Integer stockTicketsRepas;

    public Employe() {
    }
    
    


    public Employe(String nEmploye, String nomEmploye, String adresseEmploy, String villeEmploy, LocalDate dateEntree,
			String nLogin, Boolean pointPause, String nFonction, String nService, Integer statutEmploye,
			Integer autorisePoint, Integer autoriseFerie, Boolean autorisePManuel, Boolean empreinteNew,
			Integer dernierPointage, Integer positionPoint, Integer basePaye, Integer baseMensuel, Integer pointageLb,
			String nCategorie, LocalDate dateSortie, String idEquipe, String sexeEmpl, Integer dayOff,
			Integer semReference, Integer frequenceJRepos, Integer jourMinRepos, Integer jourMaxRepos, String nHoraireB,
			String telephone, Integer dernSemTraite, Integer dernReport, Boolean sommeil, Boolean ouverturePorte,
			String categorieSoc, Boolean retraite, LocalDate dateSommeil, String sectionEmploye, String categoriePoste,
			String ancienMat, Boolean vehicule, Boolean restauration, LocalDate dateNaissanceEmpl, Boolean ouvrePorte2,
			String poste, Boolean editionBadge, String identiteEmplote, String cIdentite, String idPersonService,
			Boolean directPointage, String affectationServ, String borneAffecte, String autreMatricule,
			Boolean estEnreel, String badgeInd, Boolean tenueTravail, Boolean giletSignalisation,
			Boolean casqueProtection, Boolean chaussureSecurite, Boolean casqueAntibruit, Boolean lunetteMasqVisuel,
			Boolean gantProtection, Boolean masquePulmonaire, Boolean harnaisSecurite, Boolean impermeableProtection,
			String groupeSanguin, Integer statutCat, String carteRfid, Boolean selectDroit, Boolean selectGauche,
			Integer cumulReposAcquis, Integer cumulConsomme, Integer cumulDemande, Integer cumulReposNMoins1,
			Boolean pointageWkNonGenere, Integer valeurTransfereRepos, Boolean estVisite, String idZoneGeographique,
			String nomZone, Double domicileLatitude, Double domicileLongitude, Integer stockTicketsRepas) {
		super();
		this.nEmploye = nEmploye;
		this.nomEmploye = nomEmploye;
		this.adresseEmploy = adresseEmploy;
		this.villeEmploy = villeEmploy;
		this.dateEntree = dateEntree;
		this.nLogin = nLogin;
		this.pointPause = pointPause;
		this.nFonction = nFonction;
		this.nService = nService;
		this.statutEmploye = statutEmploye;
		this.autorisePoint = autorisePoint;
		this.autoriseFerie = autoriseFerie;
		this.autorisePManuel = autorisePManuel;
		this.empreinteNew = empreinteNew;
		this.dernierPointage = dernierPointage;
		this.positionPoint = positionPoint;
		this.basePaye = basePaye;
		this.baseMensuel = baseMensuel;
		this.pointageLb = pointageLb;
		this.nCategorie = nCategorie;
		this.dateSortie = dateSortie;
		this.idEquipe = idEquipe;
		this.sexeEmpl = sexeEmpl;
		this.dayOff = dayOff;
		this.semReference = semReference;
		this.frequenceJRepos = frequenceJRepos;
		this.jourMinRepos = jourMinRepos;
		this.jourMaxRepos = jourMaxRepos;
		this.nHoraireB = nHoraireB;
		this.telephone = telephone;
		this.dernSemTraite = dernSemTraite;
		this.dernReport = dernReport;
		this.sommeil = sommeil;
		this.ouverturePorte = ouverturePorte;
		this.categorieSoc = categorieSoc;
		this.retraite = retraite;
		this.dateSommeil = dateSommeil;
		this.sectionEmploye = sectionEmploye;
		this.categoriePoste = categoriePoste;
		this.ancienMat = ancienMat;
		this.vehicule = vehicule;
		this.restauration = restauration;
		this.dateNaissanceEmpl = dateNaissanceEmpl;
		this.ouvrePorte2 = ouvrePorte2;
		this.poste = poste;
		this.editionBadge = editionBadge;
		this.identiteEmplote = identiteEmplote;
		this.cIdentite = cIdentite;
		this.idPersonService = idPersonService;
		this.directPointage = directPointage;
		this.affectationServ = affectationServ;
		this.borneAffecte = borneAffecte;
		this.autreMatricule = autreMatricule;
		this.estEnreel = estEnreel;
		this.badgeInd = badgeInd;
		this.tenueTravail = tenueTravail;
		this.giletSignalisation = giletSignalisation;
		this.casqueProtection = casqueProtection;
		this.chaussureSecurite = chaussureSecurite;
		this.casqueAntibruit = casqueAntibruit;
		this.lunetteMasqVisuel = lunetteMasqVisuel;
		this.gantProtection = gantProtection;
		this.masquePulmonaire = masquePulmonaire;
		this.harnaisSecurite = harnaisSecurite;
		this.impermeableProtection = impermeableProtection;
		this.groupeSanguin = groupeSanguin;
		this.statutCat = statutCat;
		this.carteRfid = carteRfid;
		this.selectDroit = selectDroit;
		this.selectGauche = selectGauche;
		this.cumulReposAcquis = cumulReposAcquis;
		this.cumulConsomme = cumulConsomme;
		this.cumulDemande = cumulDemande;
		this.cumulReposNMoins1 = cumulReposNMoins1;
		this.pointageWkNonGenere = pointageWkNonGenere;
		this.valeurTransfereRepos = valeurTransfereRepos;
		this.estVisite = estVisite;
		this.idZoneGeographique = idZoneGeographique;
		this.nomZone = nomZone;
		this.domicileLatitude = domicileLatitude;
		this.domicileLongitude = domicileLongitude;
		this.stockTicketsRepas = stockTicketsRepas;
	}




	public String getnEmploye() {
        return nEmploye;
    }

    public void setnEmploye(String nEmploye) {
        this.nEmploye = nEmploye;
    }

    public String getNomEmploye() {
        return nomEmploye;
    }

    public void setNomEmploye(String nomEmploye) {
        this.nomEmploye = nomEmploye;
    }

    public String getAdresseEmploy() {
        return adresseEmploy;
    }

    public void setAdresseEmploy(String adresseEmploy) {
        this.adresseEmploy = adresseEmploy;
    }

    public String getVilleEmploy() {
        return villeEmploy;
    }

    public void setVilleEmploy(String villeEmploy) {
        this.villeEmploy = villeEmploy;
    }

    public LocalDate getDateEntree() {
        return dateEntree;
    }

    public void setDateEntree(LocalDate dateEntree) {
        this.dateEntree = dateEntree;
    }

    public String getnLogin() {
        return nLogin;
    }

    public void setnLogin(String nLogin) {
        this.nLogin = nLogin;
    }

    public Boolean getPointPause() {
        return pointPause;
    }

    public void setPointPause(Boolean pointPause) {
        this.pointPause = pointPause;
    }

    public String getnFonction() {
        return nFonction;
    }

    public void setnFonction(String nFonction) {
        this.nFonction = nFonction;
    }

    public String getnService() {
        return nService;
    }

    public void setnService(String nService) {
        this.nService = nService;
    }

    public Integer getStatutEmploye() {
        return statutEmploye;
    }

    public void setStatutEmploye(Integer statutEmploye) {
        this.statutEmploye = statutEmploye;
    }

    public Integer getAutorisePoint() {
        return autorisePoint;
    }

    public void setAutorisePoint(Integer autorisePoint) {
        this.autorisePoint = autorisePoint;
    }

    public Integer getAutoriseFerie() {
        return autoriseFerie;
    }

    public void setAutoriseFerie(Integer autoriseFerie) {
        this.autoriseFerie = autoriseFerie;
    }

    public Boolean getAutorisePManuel() {
        return autorisePManuel;
    }

    public void setAutorisePManuel(Boolean autorisePManuel) {
        this.autorisePManuel = autorisePManuel;
    }

    public Boolean getEmpreinteNew() {
        return empreinteNew;
    }

    public void setEmpreinteNew(Boolean empreinteNew) {
        this.empreinteNew = empreinteNew;
    }

    public Integer getDernierPointage() {
        return dernierPointage;
    }

    public void setDernierPointage(Integer dernierPointage) {
        this.dernierPointage = dernierPointage;
    }

    public Integer getPositionPoint() {
        return positionPoint;
    }

    public void setPositionPoint(Integer positionPoint) {
        this.positionPoint = positionPoint;
    }

    public Integer getBasePaye() {
        return basePaye;
    }

    public void setBasePaye(Integer basePaye) {
        this.basePaye = basePaye;
    }

    public Integer getBaseMensuel() {
        return baseMensuel;
    }

    public void setBaseMensuel(Integer baseMensuel) {
        this.baseMensuel = baseMensuel;
    }

    public Integer getPointageLb() {
        return pointageLb;
    }

    public void setPointageLb(Integer pointageLb) {
        this.pointageLb = pointageLb;
    }

    public String getnCategorie() {
        return nCategorie;
    }

    public void setnCategorie(String nCategorie) {
        this.nCategorie = nCategorie;
    }

    public LocalDate getDateSortie() {
        return dateSortie;
    }

    public void setDateSortie(LocalDate dateSortie) {
        this.dateSortie = dateSortie;
    }

    public String getIdEquipe() {
        return idEquipe;
    }

    public void setIdEquipe(String idEquipe) {
        this.idEquipe = idEquipe;
    }

    public String getSexeEmpl() {
        return sexeEmpl;
    }

    public void setSexeEmpl(String sexeEmpl) {
        this.sexeEmpl = sexeEmpl;
    }

    public Integer getDayOff() {
        return dayOff;
    }

    public void setDayOff(Integer dayOff) {
        this.dayOff = dayOff;
    }

    public Integer getSemReference() {
        return semReference;
    }

    public void setSemReference(Integer semReference) {
        this.semReference = semReference;
    }

    public Integer getFrequenceJRepos() {
        return frequenceJRepos;
    }

    public void setFrequenceJRepos(Integer frequenceJRepos) {
        this.frequenceJRepos = frequenceJRepos;
    }

    public Integer getJourMinRepos() {
        return jourMinRepos;
    }

    public void setJourMinRepos(Integer jourMinRepos) {
        this.jourMinRepos = jourMinRepos;
    }

    public Integer getJourMaxRepos() {
        return jourMaxRepos;
    }

    public void setJourMaxRepos(Integer jourMaxRepos) {
        this.jourMaxRepos = jourMaxRepos;
    }

    public String getnHoraireB() {
        return nHoraireB;
    }

    public void setnHoraireB(String nHoraireB) {
        this.nHoraireB = nHoraireB;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public Integer getDernSemTraite() {
        return dernSemTraite;
    }

    public void setDernSemTraite(Integer dernSemTraite) {
        this.dernSemTraite = dernSemTraite;
    }

    public Integer getDernReport() {
        return dernReport;
    }

    public void setDernReport(Integer dernReport) {
        this.dernReport = dernReport;
    }

    public Boolean getSommeil() {
        return sommeil;
    }

    public void setSommeil(Boolean sommeil) {
        this.sommeil = sommeil;
    }

    public Boolean getOuverturePorte() {
        return ouverturePorte;
    }

    public void setOuverturePorte(Boolean ouverturePorte) {
        this.ouverturePorte = ouverturePorte;
    }

    public String getCategorieSoc() {
        return categorieSoc;
    }

    public void setCategorieSoc(String categorieSoc) {
        this.categorieSoc = categorieSoc;
    }

    public Boolean getRetraite() {
        return retraite;
    }

    public void setRetraite(Boolean retraite) {
        this.retraite = retraite;
    }

    public LocalDate getDateSommeil() {
        return dateSommeil;
    }

    public void setDateSommeil(LocalDate dateSommeil) {
        this.dateSommeil = dateSommeil;
    }

    public String getSectionEmploye() {
        return sectionEmploye;
    }

    public void setSectionEmploye(String sectionEmploye) {
        this.sectionEmploye = sectionEmploye;
    }

    public String getCategoriePoste() {
        return categoriePoste;
    }

    public void setCategoriePoste(String categoriePoste) {
        this.categoriePoste = categoriePoste;
    }

    public String getAncienMat() {
        return ancienMat;
    }

    public void setAncienMat(String ancienMat) {
        this.ancienMat = ancienMat;
    }

    public Boolean getVehicule() {
        return vehicule;
    }

    public void setVehicule(Boolean vehicule) {
        this.vehicule = vehicule;
    }

    public Boolean getRestauration() {
        return restauration;
    }

    public void setRestauration(Boolean restauration) {
        this.restauration = restauration;
    }

    public LocalDate getDateNaissanceEmpl() {
        return dateNaissanceEmpl;
    }

    public void setDateNaissanceEmpl(LocalDate dateNaissanceEmpl) {
        this.dateNaissanceEmpl = dateNaissanceEmpl;
    }

    public Boolean getOuvrePorte2() {
        return ouvrePorte2;
    }

    public void setOuvrePorte2(Boolean ouvrePorte2) {
        this.ouvrePorte2 = ouvrePorte2;
    }

    public String getPoste() {
        return poste;
    }

    public void setPoste(String poste) {
        this.poste = poste;
    }

    public Boolean getEditionBadge() {
        return editionBadge;
    }

    public void setEditionBadge(Boolean editionBadge) {
        this.editionBadge = editionBadge;
    }

    public String getIdentiteEmplote() {
        return identiteEmplote;
    }

    public void setIdentiteEmplote(String identiteEmplote) {
        this.identiteEmplote = identiteEmplote;
    }

    public String getcIdentite() {
        return cIdentite;
    }

    public void setcIdentite(String cIdentite) {
        this.cIdentite = cIdentite;
    }

    public String getIdPersonService() {
        return idPersonService;
    }

    public void setIdPersonService(String idPersonService) {
        this.idPersonService = idPersonService;
    }

    public Boolean getDirectPointage() {
        return directPointage;
    }

    public void setDirectPointage(Boolean directPointage) {
        this.directPointage = directPointage;
    }

    public String getAffectationServ() {
        return affectationServ;
    }

    public void setAffectationServ(String affectationServ) {
        this.affectationServ = affectationServ;
    }

    public String getBorneAffecte() {
        return borneAffecte;
    }

    public void setBorneAffecte(String borneAffecte) {
        this.borneAffecte = borneAffecte;
    }

    public String getAutreMatricule() {
        return autreMatricule;
    }

    public void setAutreMatricule(String autreMatricule) {
        this.autreMatricule = autreMatricule;
    }

    public Boolean getEstEnreel() {
        return estEnreel;
    }

    public void setEstEnreel(Boolean estEnreel) {
        this.estEnreel = estEnreel;
    }

    public String getBadgeInd() {
        return badgeInd;
    }

    public void setBadgeInd(String badgeInd) {
        this.badgeInd = badgeInd;
    }

    public Boolean getTenueTravail() {
        return tenueTravail;
    }

    public void setTenueTravail(Boolean tenueTravail) {
        this.tenueTravail = tenueTravail;
    }

    public Boolean getGiletSignalisation() {
        return giletSignalisation;
    }

    public void setGiletSignalisation(Boolean giletSignalisation) {
        this.giletSignalisation = giletSignalisation;
    }

    public Boolean getCasqueProtection() {
        return casqueProtection;
    }

    public void setCasqueProtection(Boolean casqueProtection) {
        this.casqueProtection = casqueProtection;
    }

    public Boolean getChaussureSecurite() {
        return chaussureSecurite;
    }

    public void setChaussureSecurite(Boolean chaussureSecurite) {
        this.chaussureSecurite = chaussureSecurite;
    }

    public Boolean getCasqueAntibruit() {
        return casqueAntibruit;
    }

    public void setCasqueAntibruit(Boolean casqueAntibruit) {
        this.casqueAntibruit = casqueAntibruit;
    }

    public Boolean getLunetteMasqVisuel() {
        return lunetteMasqVisuel;
    }

    public void setLunetteMasqVisuel(Boolean lunetteMasqVisuel) {
        this.lunetteMasqVisuel = lunetteMasqVisuel;
    }

    public Boolean getGantProtection() {
        return gantProtection;
    }

    public void setGantProtection(Boolean gantProtection) {
        this.gantProtection = gantProtection;
    }

    public Boolean getMasquePulmonaire() {
        return masquePulmonaire;
    }

    public void setMasquePulmonaire(Boolean masquePulmonaire) {
        this.masquePulmonaire = masquePulmonaire;
    }

    public Boolean getHarnaisSecurite() {
        return harnaisSecurite;
    }

    public void setHarnaisSecurite(Boolean harnaisSecurite) {
        this.harnaisSecurite = harnaisSecurite;
    }

    public Boolean getImpermeableProtection() {
        return impermeableProtection;
    }

    public void setImpermeableProtection(Boolean impermeableProtection) {
        this.impermeableProtection = impermeableProtection;
    }

    public String getGroupeSanguin() {
        return groupeSanguin;
    }

    public void setGroupeSanguin(String groupeSanguin) {
        this.groupeSanguin = groupeSanguin;
    }

    public Integer getStatutCat() {
        return statutCat;
    }

    public void setStatutCat(Integer statutCat) {
        this.statutCat = statutCat;
    }

    public String getCarteRfid() {
        return carteRfid;
    }

    public void setCarteRfid(String carteRfid) {
        this.carteRfid = carteRfid;
    }

    public Boolean getSelectDroit() {
        return selectDroit;
    }

    public void setSelectDroit(Boolean selectDroit) {
        this.selectDroit = selectDroit;
    }

    public Boolean getSelectGauche() {
        return selectGauche;
    }

    public void setSelectGauche(Boolean selectGauche) {
        this.selectGauche = selectGauche;
    }

    public Integer getCumulReposAcquis() {
        return cumulReposAcquis;
    }

    public void setCumulReposAcquis(Integer cumulReposAcquis) {
        this.cumulReposAcquis = cumulReposAcquis;
    }

    public Integer getCumulConsomme() {
        return cumulConsomme;
    }

    public void setCumulConsomme(Integer cumulConsomme) {
        this.cumulConsomme = cumulConsomme;
    }

    public Integer getCumulDemande() {
        return cumulDemande;
    }

    public void setCumulDemande(Integer cumulDemande) {
        this.cumulDemande = cumulDemande;
    }

    public Integer getCumulReposNMoins1() {
        return cumulReposNMoins1;
    }

    public void setCumulReposNMoins1(Integer cumulReposNMoins1) {
        this.cumulReposNMoins1 = cumulReposNMoins1;
    }

    public Boolean getPointageWkNonGenere() {
        return pointageWkNonGenere;
    }

    public void setPointageWkNonGenere(Boolean pointageWkNonGenere) {
        this.pointageWkNonGenere = pointageWkNonGenere;
    }

    public Integer getValeurTransfereRepos() {
        return valeurTransfereRepos;
    }

    public void setValeurTransfereRepos(Integer valeurTransfereRepos) {
        this.valeurTransfereRepos = valeurTransfereRepos;
    }

    public Boolean getEstVisite() {
        return estVisite;
    }

    public void setEstVisite(Boolean estVisite) {
        this.estVisite = estVisite;
    }

    public String getIdZoneGeographique() {
        return idZoneGeographique;
    }

    public void setIdZoneGeographique(String idZoneGeographique) {
        this.idZoneGeographique = idZoneGeographique;
    }

    public String getNomZone() {
        return nomZone;
    }

    public void setNomZone(String nomZone) {
        this.nomZone = nomZone;
    }

    public Double getDomicileLatitude() {
        return domicileLatitude;
    }

    public void setDomicileLatitude(Double domicileLatitude) {
        this.domicileLatitude = domicileLatitude;
    }

    public Double getDomicileLongitude() {
        return domicileLongitude;
    }

    public void setDomicileLongitude(Double domicileLongitude) {
        this.domicileLongitude = domicileLongitude;
    }

    public Integer getStockTicketsRepas() {
        return stockTicketsRepas;
    }

    public void setStockTicketsRepas(Integer stockTicketsRepas) {
        this.stockTicketsRepas = stockTicketsRepas;
    }



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employe employe = (Employe) o;
        return Objects.equals(nEmploye, employe.nEmploye);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nEmploye);
    }

    @Override
    public String toString() {
        return "Employe{" +
                "nEmploye='" + nEmploye + '\'' +
                ", nomEmploye='" + nomEmploye + '\'' +
                ", villeEmploy='" + villeEmploy + '\'' +
                ", nLogin='" + nLogin + '\'' +
                ", nFonction='" + nFonction + '\'' +
                ", nService='" + nService + '\'' +
                '}';
    }
}
