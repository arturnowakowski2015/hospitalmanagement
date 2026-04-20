package com.hospital.roles;

import com.hospital.Care;
import com.hospital.Date;
import com.hospital.Diagnostics;
import com.hospital.EmergencyMedicalServices;
import com.hospital.HashMap;
import com.hospital.LaboratoryDiagnostics;
import com.hospital.Map;
import com.hospital.MedicationAdministration;
import com.hospital.Person;  com.hospital.Pharmacy;
import com.hospital.Procedures;
import com.hospital.Treatment;
import com.hospital.InitialConsultation.Patient;




// NURSES AND MIDWIVES
class Nurse extends Person implements Care, MedicationAdministration {
    public Nurse(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    
    @Override public void provideCare() { System.out.println("Nurse is providing nursing care."); }
    @Override public void educatePatient() { System.out.println("Nurse is conducting health education."); }
    @Override public void administerMedication() { System.out.println("Nurse is administering medication per orders."); }
}

// PARAMEDICS
class Paramedic extends Person implements EmergencyMedicalServices {
    public Paramedic(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    
    @Override public void provideFirstAid() { System.out.println("Paramedic is providing first aid."); }
    @Override public void performEmergencyActions() { System.out.println("Paramedic is performing emergency medical actions (including catheterization)."); }
    public void transport() { System.out.println("Providing medical transport."); }
}

// LABORATORY DIAGNOSTICIANS
class LaboratoryDiagnostician extends Person implements LaboratoryDiagnostics {
    public LaboratoryDiagnostician(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    
    @Override public void conductLaboratoryTest() { System.out.println("Diagnostician is analyzing samples in the lab."); }
}

// PHARMACISTS
class Pharmacist extends Person implements Pharmacy {
    public Pharmacist(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    
    @Override public void dispenseMedication() { System.out.println("Pharmacist is dispensing medication."); }
    @Override public void providePharmaceuticalCare() { System.out.println("Pharmacist is providing pharmaceutical care and advice."); }
}