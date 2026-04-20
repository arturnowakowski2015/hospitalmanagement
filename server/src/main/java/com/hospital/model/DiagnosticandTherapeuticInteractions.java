package com.hospital.model;

import java.util.Date;

public class DiagnosticandTherapeuticInteractions {
    private Date bookedInteraction;
    private Date whenInteractionWasMade;
    public DiagnosticandTherapeuticInteractions(Date bookedInteraction, Date whenInteractionWasMade) {
        this.bookedInteraction = bookedInteraction;
        this.whenInteractionWasMade = whenInteractionWasMade;
    }
}
