package com.hospital.model;

public class USG extends DiagnosticImaging {
    private String usg;
    public USG(java.util.Date bookedInteraction, java.util.Date whenInteractionWasMade) {
        super(bookedInteraction, whenInteractionWasMade);
        this.usg = "usg";
    }
    public String interactWithUsg() {
        return "made interaction";
    }
}
