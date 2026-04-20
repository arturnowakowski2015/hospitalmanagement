package com.hospital.model;

public class InitialConsultation extends DiagnosticandTherapeuticInteractions {
    private Patient patient;
    private Physician doctor;
    public InitialConsultation(java.util.Date bookedInteraction, java.util.Date whenInteractionWasMade, Patient patient, Physician doctor) {
        super(bookedInteraction, whenInteractionWasMade);
        this.patient = patient;
        this.doctor = doctor;
    }
    public void proceed() {
        this.doctor.completeInterview(patient);
    }
}
