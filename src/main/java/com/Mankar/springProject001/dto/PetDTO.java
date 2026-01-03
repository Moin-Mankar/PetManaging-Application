package com.Mankar.springProject001.dto;

import com.Mankar.springProject001.enums.Gender;
import com.Mankar.springProject001.enums.PetType;

public class PetDTO {
    private int id;
    private String Name;
    private Gender gender;
    private PetType Type;
    private OwnerDTO ownerDTO;

    public String getName() {
        return Name;
    }

    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("PetDTO{");
        sb.append("id=").append(id);
        sb.append(", Name='").append(Name).append('\'');
        sb.append(", gender=").append(gender);
        sb.append(", petType=").append(Type);

        if (ownerDTO != null) {
            sb.append(", petDTO=").append(ownerDTO);
        }

        sb.append('}');
        return sb.toString();
    }

    public void setName(String name) {
        Name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public PetType getType() {
        return Type;
    }

    public void setType(PetType Type) {
        this.Type = Type;
    }

    public OwnerDTO getOwnerDTO() {
        return ownerDTO;
    }

    public void setOwnerDTO(OwnerDTO ownerDTO) {
        this.ownerDTO = ownerDTO;
    }
}
