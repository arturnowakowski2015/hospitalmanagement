package com.hospital;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@SpringBootApplication
public class HospitalApplication {
       public static void main(String[] args) {
	       SpringApplication.run(HospitalApplication.class, args);
       }
} 
 






/



 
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