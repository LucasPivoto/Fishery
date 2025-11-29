package br.edu.unifei.ecot12.fishery;

import java.util.Date;

public class License {

    private int idLicense;
    private String issuingAuthority;
    private Date issuingDate;
    private Date validityDate;
    private String category;
    private Fisherman fisherman;
    private boolean isValid;

    public License(int idLicense, String issuingAuthority, Date issuingDate, Date validityDate, String category, Fisherman fisherman, boolean isValid) {
        this.idLicense = idLicense;
        this.issuingAuthority = issuingAuthority;
        this.issuingDate = issuingDate;
        this.validityDate = validityDate;
        this.category = category;
        this.fisherman = fisherman;
        this.isValid = true;
    }

    public boolean checkValidate() {
        // I simplificated the validation logic for demonstration purposes
        if(!this.isValid) {
            System.out.println("License " + idLicense + " is expired.");
            return false; 
        }
        else {
            System.out.println("License " + idLicense + " is valid.");
            return true; 
        }
    }

    public void solicitateRenewal() {
        System.out.println("License " + idLicense + " renewal requested.");
    }


    public int getIdLicense() {
        return idLicense;
    }
    public void setIdLicense(int idLicense) {
        this.idLicense = idLicense;
    }
    public String getIssuingAuthority() {
        return issuingAuthority;
    }
    public void setIssuingAuthority(String issuingAuthority) {
        this.issuingAuthority = issuingAuthority;
    }
    public Date getIssuingDate() {
        return issuingDate;
    }
    public void setIssuingDate(Date issuingDate) {
        this.issuingDate = issuingDate;
    }
    public Date getValidityDate() {
        return validityDate;
    }
    public void setValidityDate(Date validityDate) {
        this.validityDate = validityDate;
    }
    public String getCategory() {
        return category;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public Fisherman getFisherman() {
        return fisherman;
    }
    public void setFisherman(Fisherman fisherman) {
        this.fisherman = fisherman;
    }
    public boolean getIsValid() {
        return isValid;
    }
    public void setIsValid(boolean isValid) {
        this.isValid = isValid;
    }
}
