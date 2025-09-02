package com.example.demo;

public class PersonalInsur {
    private int pInsuranceMoney;

    public int getpInsuranceMoney () {
        return pInsuranceMoney;
    }

    public void setpInsuranceMoney (int pInsuranceMoney) {
        this.pInsuranceMoney = pInsuranceMoney;
    }

    @Override
    public String toString () {
        return "PersonalInsur{" +
                "pInsuranceMoney=" + pInsuranceMoney +
                '}';
    }
}
