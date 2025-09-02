package com.example.demo;

public class InsuranceDetails {
    private FamilyInsura familyInsura;
    private PersonalInsur personalInsur;

    public FamilyInsura getFamilyInsura () {
        return familyInsura;
    }

    public void setFamilyInsura (FamilyInsura familyInsura) {
        this.familyInsura = familyInsura;
    }

    public PersonalInsur getPersonalInsur () {
        return personalInsur;
    }

    public void setPersonalInsur (PersonalInsur personalInsur) {
        this.personalInsur = personalInsur;
    }

    @Override
    public String toString () {
        return "InsuranceDetails{" +
                "familyInsura=" + familyInsura +
                ", personalInsur=" + personalInsur +
                '}';
    }
}
