package com.cscorner.helloapp.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class Patient {
    private String id = UUID.randomUUID().toString();
    private String name;
    private int age;
    private LocalDate dateOfBirth;
    private String memoNumber;
    private String aadharNumber;
    private String guardianName;
    private String guardianSignature;
    private LocalDateTime admissionDate = LocalDateTime.now();
    private String status = "admitted";
    private boolean isAdmissionCommitted = false;

    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getMemoNumber() { return memoNumber; }
    public void setMemoNumber(String memoNumber) { this.memoNumber = memoNumber; }
    public String getAadharNumber() { return aadharNumber; }
    public void setAadharNumber(String aadharNumber) { this.aadharNumber = aadharNumber; }
    public String getGuardianName() { return guardianName; }
    public void setGuardianName(String guardianName) { this.guardianName = guardianName; }
    public String getGuardianSignature() { return guardianSignature; }
    public void setGuardianSignature(String guardianSignature) { this.guardianSignature = guardianSignature; }
    public LocalDateTime getAdmissionDate() { return admissionDate; }
    public void setAdmissionDate(LocalDateTime admissionDate) { this.admissionDate = admissionDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public boolean isAdmissionCommitted() { return isAdmissionCommitted; }
    public void setAdmissionCommitted(boolean admissionCommitted) { isAdmissionCommitted = admissionCommitted; }
}
