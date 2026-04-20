package com.hospital.model;

import com.hospital.Care;
import com.hospital.Diagnostics;
import com.hospital.Procedures;
import com.hospital.Treatment;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDate;

public class Physician extends Person implements Diagnostics, Treatment, Procedures {
    private Map<Patient, LocalDate> nextConsultations = new HashMap<>();

    public Physician(long id, String firstName, String lastName) {
        super(id, firstName, lastName);
    }

    @Override
    public void completeInterview() {
        // implementation
    }

    private boolean makeTestPlan() {
        // implementation
        return true;
    }

    private void interview() {
        // implementation
    }

    private void registerNextConsultation() {
        // implementation
    }

    @Override
    public void diagnose() {
        System.out.println("Physician is diagnosing the patient.");
    }

    @Override
    public void treat() {
        System.out.println("Physician is managing the treatment.");
    }

    @Override
    public void prescribeMedication() {
        System.out.println("Physician is prescribing medication.");
    }

    @Override
    public void performProcedure() {
        System.out.println("Physician is performing a surgery/procedure.");
    }
}
