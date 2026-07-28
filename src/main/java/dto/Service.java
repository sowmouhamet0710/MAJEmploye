package dto;

import java.util.Objects;

public class Service {

    private String nService;
    private String nomService;
    private String nDepartement;
    private String codeService;
    private Integer baseHebdoServ;
    private String nomDepartement;

    public Service(String nService, String nomService, String nDepartement, String codeService,
                   Integer baseHebdoServ, String nomDepartement) {
        this.nService = nService;
        this.nomService = nomService;
        this.nDepartement = nDepartement;
        this.codeService = codeService;
        this.baseHebdoServ = baseHebdoServ;
        this.nomDepartement = nomDepartement;
    }

    public String getnService() {
        return nService;
    }

    public void setnService(String nService) {
        this.nService = nService;
    }

    public String getNomService() {
        return nomService;
    }

    public void setNomService(String nomService) {
        this.nomService = nomService;
    }

    public String getnDepartement() {
        return nDepartement;
    }

    public void setnDepartement(String nDepartement) {
        this.nDepartement = nDepartement;
    }

    public String getCodeService() {
        return codeService;
    }

    public void setCodeService(String codeService) {
        this.codeService = codeService;
    }

    public Integer getBaseHebdoServ() {
        return baseHebdoServ;
    }

    public void setBaseHebdoServ(Integer baseHebdoServ) {
        this.baseHebdoServ = baseHebdoServ;
    }

    public String getNomDepartement() {
        return nomDepartement;
    }

    public void setNomDepartement(String nomDepartement) {
        this.nomDepartement = nomDepartement;
    }

    @Override
    public String toString() {
        return "Service{" +
                "nService='" + nService + '\'' +
                ", nomService='" + nomService + '\'' +
                ", nDepartement='" + nDepartement + '\'' +
                ", codeService='" + codeService + '\'' +
                ", baseHebdoServ=" + baseHebdoServ +
                ", nomDepartement='" + nomDepartement + '\'' +
                '}';
    }
}