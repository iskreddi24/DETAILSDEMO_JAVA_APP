package com.example.demo;

public class BankDetails {
    private String cName;
    private int accountNum;
    private int bankbalance;
    private int loanDetails;

    public String getcName () {
        return cName;
    }

    public void setcName (String cName) {
        this.cName = cName;
    }

    public int getAccountNum () {
        return accountNum;
    }

    public void setAccountNum (int accountNum) {
        this.accountNum = accountNum;
    }

    public int getBankbalance () {
        return bankbalance;
    }

    public void setBankbalance (int bankbalance) {
        this.bankbalance = bankbalance;
    }

    public int getLoanDetails () {
        return loanDetails;
    }

    public void setLoanDetails (int loanDetails) {
        this.loanDetails = loanDetails;
    }

    @Override
    public String toString () {
        return "BankDetails{" +
                "cName='" + cName + '\'' +
                ", accountNum=" + accountNum +
                ", bankbalance=" + bankbalance +
                ", loanDetails=" + loanDetails +
                '}';
    }
}
