package com.hospital.model;

public class BloodCollection extends DiagnosticInteractions {
    String blood;
    public BloodCollection(java.util.Date bookedInteraction, java.util.Date whenInteractionWasMade) {
        super(bookedInteraction, whenInteractionWasMade);
        this.blood = "blood";
    }
    public String takingBlood() {
        return "Taken blood";
    }
}
