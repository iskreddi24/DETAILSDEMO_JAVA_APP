package com.example.demo;

public class PersonDetails {
    private Mydetails mydetails;
    private FamilyR familyR;
    private Address address;
    private GovtId govtId;
    private BankDetails bankDetails;
    private InsuranceDetails insuranceDetails;

    public InsuranceDetails getInsuranceDetails () {
        return insuranceDetails;
    }

    public void setInsuranceDetails (InsuranceDetails insuranceDetails) {
        this.insuranceDetails = insuranceDetails;
    }

    public GovtId getGovtId () {
        return govtId;
    }

    public void setGovtId (GovtId govtId) {
        this.govtId = govtId;
    }

    public Mydetails getMydetails () {
        return mydetails;
    }

    public void setMydetails (Mydetails mydetails) {
        this.mydetails = mydetails;
    }

    public FamilyR getFamilyR () {
        return familyR;
    }

    public void setFamilyR (FamilyR familyR) {
        this.familyR = familyR;
    }

    public Address getAddress () {
        return address;
    }

    public void setAddress (Address address) {
        this.address = address;
    }

    public BankDetails getBankDetails () {
        return bankDetails;
    }

    public void setBankDetails (BankDetails bankDetails) {
        this.bankDetails = bankDetails;
    }

    @Override
    public String toString () {
        return "PersonDetails{" +
                "mydetails=" + mydetails +
                ", familyR=" + familyR +
                ", address=" + address +
                ", govtId=" + govtId +
                ", bankDetails=" + bankDetails +
                ", insuranceDetails=" + insuranceDetails +
                '}';
    }
}
