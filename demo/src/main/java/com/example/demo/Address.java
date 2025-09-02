package com.example.demo;

public class Address {
    private String villageName;
    private int drNo;
    private int pincode;
    private String state;

    public String getVillageName () {
        return villageName;
    }

    public void setVillageName (String villageName) {
        this.villageName = villageName;
    }

    public int getDrNo () {
        return drNo;
    }

    public void setDrNo (int drNo) {
        this.drNo = drNo;
    }

    public int getPincode () {
        return pincode;
    }

    public void setPincode (int pincode) {
        this.pincode = pincode;
    }

    public String getState () {
        return state;
    }

    public void setState (String state) {
        this.state = state;
    }

    @Override
    public String toString () {
        return "Address{" +
                "villageName='" + villageName + '\'' +
                ", drNo=" + drNo +
                ", pincode=" + pincode +
                ", state='" + state + '\'' +
                '}';
    }
}
