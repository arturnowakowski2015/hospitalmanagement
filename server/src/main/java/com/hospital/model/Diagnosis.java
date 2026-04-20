package com.hospital.model;

import java.util.Date;

public class Diagnosis {
    private long id;
    private Date planed;
    private Date diagnosiWasMade;
    private String desaeseClasiffication;
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public Date getPlaned() { return planed; }
    public void setPlaned(Date planed) { this.planed = planed; }
    public Date getDiagnosiWasMade() { return diagnosiWasMade; }
    public void setDiagnosiWasMade(Date diagnosiWasMade) { this.diagnosiWasMade = diagnosiWasMade; }
    public Diagnosis(long id, Date planed) {
        this.id = id;
        this.planed = planed;
    }
    public void classifyingDesaes(String classification, Date diagnosiWasMade) {
        this.desaeseClasiffication = classification;
        this.diagnosiWasMade = diagnosiWasMade;
    }
}
