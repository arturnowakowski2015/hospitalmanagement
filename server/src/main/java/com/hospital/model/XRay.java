package com.hospital.model;

public class XRay extends DiagnosticandTherapeuticInteractions {
    private String xray;
    public XRay(java.util.Date bookedInteraction, java.util.Date whenInteractionWasMade) {
        super(bookedInteraction, whenInteractionWasMade);
        this.xray = "xray";
    }
    public String getPhoto() {
        return "XRay";
    }
}
