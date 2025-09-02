package com.example.demo;

public class FamilyInsura {
    private int fInsuranceMoney;

    public int getfInsuranceMoney () {
        return fInsuranceMoney;
    }

    public void setfInsuranceMoney (int fInsuranceMoney) {
        this.fInsuranceMoney = fInsuranceMoney;
    }

    @Override
    public String toString () {
        return "FamilyInsura{" +
                "fInsuranceMoney=" + fInsuranceMoney +
                '}';
    }
}
