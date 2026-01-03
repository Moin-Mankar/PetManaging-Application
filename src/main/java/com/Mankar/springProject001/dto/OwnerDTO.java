package com.Mankar.springProject001.dto;

import com.Mankar.springProject001.enums.Gender;

public class OwnerDTO {
    private int id;
    private String FirstName;
    private String LastName;
    private Gender gender;
     private  String state;
    private String City;
    private  String MobileNumber;
    private String emailId;
    private  PetDTO petDTO;

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String firstName) {
        FirstName = firstName;
    }

    public String getLastName() {
        return LastName;
    }

    public void setLastName(String lastName) {
        LastName = lastName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String city) {
        City = city;
    }

    public String getMobileNumber() {
        return MobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        MobileNumber = mobileNumber;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public PetDTO getPetDTO() {
        return petDTO;
    }

    public void setPetDTO(PetDTO petDTO) {
        this.petDTO = petDTO;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("OwnerDTO{");

        sb.append("id=").append(id);
        sb.append(", firstName='").append(FirstName).append('\'');
        sb.append(", lastName='").append(LastName).append('\'');
        sb.append(", city='").append(City).append('\'');
        sb.append(", state='").append(state).append('\'');
        sb.append(", gender=").append(gender);
        sb.append(", mobileNumber='").append(MobileNumber).append('\'');
        sb.append(", emailId='").append(emailId).append('\'');

        if (petDTO != null) {
            sb.append(", petDTO=").append(petDTO);
        }

        sb.append('}');
        return sb.toString();
    }

}
