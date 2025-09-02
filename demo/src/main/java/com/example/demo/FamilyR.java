package com.example.demo;

public class FamilyR {
    private String FatherName;
    private String MotherName;
    private int noOfSiblings;

    public String getFatherName () {
        return FatherName;
    }

    public void setFatherName (String fatherName) {
        FatherName = fatherName;
    }

    public String getMotherName () {
        return MotherName;
    }

    public void setMotherName (String motherName) {
        MotherName = motherName;
    }

    public int getNoOfSiblings () {
        return noOfSiblings;
    }

    public void setNoOfSiblings (int noOfSiblings) {
        this.noOfSiblings = noOfSiblings;
    }

    @Override
    public String toString () {
        return "FamilyR{" +
                "FatherName='" + FatherName + '\'' +
                ", MotherName='" + MotherName + '\'' +
                ", noOfSiblings=" + noOfSiblings +
                '}';
    }
}
