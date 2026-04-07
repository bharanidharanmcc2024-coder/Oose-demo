package com.cscorner.helloapp.service;

import com.cscorner.helloapp.model.Patient;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PatientService {
    private final List<Patient> patients = Collections.synchronizedList(new ArrayList<>());

    public void addPatient(Patient p) {
        p.setAdmissionDate(LocalDateTime.now());
        patients.add(0, p);
    }

    public List<Patient> getPatients() {
        return patients;
    }

    public int totalAdmissions() {
        return patients.size();
    }

    public int admissionsLast28Days() {
        LocalDateTime cutoff = LocalDateTime.now().minus(28, ChronoUnit.DAYS);
        return (int) patients.stream().filter(p -> p.getAdmissionDate().isAfter(cutoff)).count();
    }

    public int totalDeaths() {
        return (int) patients.stream().filter(p -> "deceased".equals(p.getStatus())).count();
    }

    public int pendingCommitments() {
        return (int) patients.stream().filter(p -> !p.isAdmissionCommitted()).count();
    }

}
