package com.Mankar.springProject001.dto;

public class WildPetDTO extends PetDTO{
    private String birthplace;

    public String getBirthplace() {
        return birthplace;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("WildPetDTO{");
        sb.append("birthplace='").append(birthplace).append('\'');
        sb.append('}');
        sb.append(super.toString());
        return sb.toString();
    }

    public void setBirthPlace(String birthplace) {
        this.birthplace = birthplace;
    }
}
