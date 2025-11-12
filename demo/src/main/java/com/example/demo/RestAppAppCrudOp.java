package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class RestAppAppCrudOp {
    
    @GetMapping("/get")
    public PersonDetails getPersonDetails() {
        PersonDetails person = new PersonDetails();

        Mydetails mydetails = new Mydetails();
        mydetails.setName("Siva Krishna Reddy Induri");
        mydetails.setAge(24);
        person.setMydetails(mydetails);

        FamilyR family = new FamilyR();
        family.setFatherName("Reddy");
        family.setMotherName("Reddysiva");
        family.setNoOfSiblings(2);
        person.setFamilyR(family);

        Address address = new Address();
        address.setVillageName("Induri");
        address.setDrNo(101);
        address.setPincode(500072);
        address.setState("Telangana");
        person.setAddress(address);

        GovtId govtId = new GovtId();
        govtId.setAdharNumber(123456789);
        govtId.setPancard(987654);
        govtId.setDrivinglicence(111222);
        govtId.setVoterId(333444);
        person.setGovtId(govtId);

        BankDetails bankDetails = new BankDetails();
        bankDetails.setcName("SBI");
        bankDetails.setAccountNum(123456);
        bankDetails.setBankbalance(50000);
        bankDetails.setLoanDetails(20000);
        person.setBankDetails(bankDetails);

        PersonalInsur pInsur = new PersonalInsur();
        pInsur.setpInsuranceMoney(15000);

        FamilyInsura fInsur = new FamilyInsura();
        fInsur.setfInsuranceMoney(50000);

        InsuranceDetails insurance = new InsuranceDetails();
        insurance.setPersonalInsur(pInsur);
        insurance.setFamilyInsura(fInsur);
        person.setInsuranceDetails(insurance);

        return person;
    }

    @PostMapping("/create")
    public String createPerson(@RequestBody PersonDetails person) {
        System.out.println(person);
        return person.toString();
    }

}
