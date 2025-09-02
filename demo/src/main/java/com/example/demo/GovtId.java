package com.example.demo;

public class GovtId {
    private int adharNumber;
    private int pancard;
    private int drivinglicence;
    private int voterId;

    public int getAdharNumber () {
        return adharNumber;
    }

    public void setAdharNumber (int adharNumber) {
        this.adharNumber = adharNumber;
    }

    public int getPancard () {
        return pancard;
    }

    public void setPancard (int pancard) {
        this.pancard = pancard;
    }

    public int getDrivinglicence () {
        return drivinglicence;
    }

    public void setDrivinglicence (int drivinglicence) {
        this.drivinglicence = drivinglicence;
    }

    public int getVoterId () {
        return voterId;
    }

    public void setVoterId (int voterId) {
        this.voterId = voterId;
    }

    @Override
    public String toString () {
        return "GovtId{" +
                "adharNumber=" + adharNumber +
                ", pancard=" + pancard +
                ", drivinglicence=" + drivinglicence +
                ", voterId=" + voterId +
                '}';
    }
}
