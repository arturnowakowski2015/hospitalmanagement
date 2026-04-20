package com.hospital.register;

import java.util.Map;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.hospital.Date;
import com.hospital.Deseas;
import com.hospital.Diagnosis;
import com.hospital.List;
import com.hospital.Map;
import com.hospital.MedicalInteraction;
import com.hospital.Person;
import com.hospital.Symptoms;
import com.hospital.InitialConsultation.Patient;
import com.hospital.InitialConsultation.PatientRegistry;

class Symptom{
	private String symptom;
	public Symptom(String s) {
		this.symptom=s;
	}
}
public class PatientRegistry {
	private Map<Integer, Map<Patient, List<Symptom>>> patients = new HashMap<>();
	private static PatientRegistry instance;
	public PatientRegistry() {}
	public PatientRegistry getPatientRegistry() {
		if(this.instance==null)
			return new PatientRegistry();
		return this.instance;
	}
	public void addPatient(Patient p,Symptom s) {
		Map<Patient, List<Symptom>> mapPatientSymptom;
		mapPatientSymptom.computeIfAbsent(p, t->new ArrayList<>()).add(s);
		Integer size= patients.size();
		patients.put(size+1, mapPatientSymptom);
	}
}
public class Patient extends Person {
	private long id;
	private Diagnosis diagnosis;
	private List<String> symptomps;
	private Map<MedicalInteraction,Date> historyInteractiosn;
	private Map<MedicalInteraction, Date> planedInteractions;
	private Map<String, String> testResults;
	private List<Deseas> deseasesHistory;
	public void setSymptoms(String s) {
		this.symptomps.add(s);
	}
	
}