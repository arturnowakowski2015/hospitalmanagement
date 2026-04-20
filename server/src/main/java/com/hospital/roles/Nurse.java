import com.hospital.roles
import com.hospital.interfaces.Care;
import com.hospital.interfaces.MedicationAdministration;

public class Nurse extends Person implements Care, MedicationAdministration {
    public Nurse(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    
    @Override public void provideCare() { System.out.println("Nurse is providing nursing care."); }
    @Override public void educatePatient() { System.out.println("Nurse is conducting health education."); }
    @Override public void administerMedication() { System.out.println("Nurse is administering medication per orders."); }
}