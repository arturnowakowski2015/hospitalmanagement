package com.hospital.model;

public class SwabsCollection extends DiagnosticInteractions {
    private String swab;
    public SwabsCollection(java.util.Date bookedInteraction, java.util.Date whenInteractionWasMade, String swab) {
        super(bookedInteraction, whenInteractionWasMade);
        this.swab = swab;
    }
    public String takingSwab() {
        return "Taken swab";
    }
}
