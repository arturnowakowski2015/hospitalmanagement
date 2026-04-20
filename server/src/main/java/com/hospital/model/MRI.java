package com.hospital.model;

public class MRI extends DiagnosticImaging {
    private String mri;
    public MRI(java.util.Date bookedInteraction, java.util.Date whenInteractionWasMade) {
        super(bookedInteraction, whenInteractionWasMade);
        this.mri = "mri";
    }
    public String interactWithMri() {
        return "interacted with MRI";
    }
}
