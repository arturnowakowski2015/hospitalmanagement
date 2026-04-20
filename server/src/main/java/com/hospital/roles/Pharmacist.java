import com.hospital.roles;
import com.hospital.interfaces.Pharmacy;

public class Pharmacist extends Person implements Pharmacy {
    public Pharmacist(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    
    @Override public void dispenseMedication() { System.out.println("Pharmacist is dispensing medication."); }
    @Override public void providePharmaceuticalCare() { System.out.println("Pharmacist is providing pharmaceutical care and advice."); }
}

 