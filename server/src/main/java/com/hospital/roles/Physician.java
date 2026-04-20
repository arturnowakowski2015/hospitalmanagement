import com.hospital.roles.Person;
import com.hospital.interfaces.Diagnostics;
import com.hospital.interfaces.Treatment;
import com.hospital.interfaces.Procedures;


import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Physician extends Person implements Diagnostics, Treatment, Procedures {
	private Map<Patient, Date> nextConsultations=new HashMap<>();
    public Physician(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    @Override public void completeInterview();
    
	private boolean makeTestPlan() {
		this.patient.planedInteractions(DiagnosticandTherapeuticInteractions, LocalDate.now().plusDays(10))
	}
	private void interviev() {
		this.patient.symptomps.add("Symptom");
	}
	private registerNextConsultation() {
		this.doctor.nextConsultations.put(this.patient, LocalDate.now().plusDays(20));
	}
    
    
    
    @Override public void diagnose() { System.out.println("Physician is diagnosing the patient.");
    									}
    @Override public void treat() { System.out.println("Physician is managing the treatment."); }
    @Override public void prescribeMedication() { System.out.println("Physician is prescribing medication."); }
    @Override public void performProcedure() { System.out.println("Physician is performing a surgery/procedure."); }
}
