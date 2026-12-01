package com.crumbsandchaos.family;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

public class FamilyMemberForm {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotNull
    private MemberType memberType = MemberType.ADULT;

    @PastOrPresent
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate birthDate;

    @Size(max = 255)
    private String notes;

    public static FamilyMemberForm from(FamilyMember m) {
        FamilyMemberForm f = new FamilyMemberForm();
        f.name = m.getName();
        f.memberType = m.getMemberType();
        f.birthDate = m.getBirthDate();
        f.notes = m.getNotes();
        return f;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public MemberType getMemberType() { return memberType; }
    public void setMemberType(MemberType memberType) { this.memberType = memberType; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}
