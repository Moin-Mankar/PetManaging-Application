package com.Mankar.springProject001.dto;

import java.time.LocalDate;

public class DomesticPetDTO extends PetDTO{
    private LocalDate birthDate;

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("DomesticPetDTO{");
        sb.append("birthDate=").append(birthDate);
        sb.append("} ");
        sb.append(super.toString());
        return sb.toString();
    }


    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }
}
