import com.hospital.roles;
import com.hospital.interfaces.LaboratoryDiagnostics;

// LABORATORY DIAGNOSTICIANS
public class LaboratoryDiagnostician extends Person implements LaboratoryDiagnostics {
    public LaboratoryDiagnostician(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    
    @Override public void conductLaboratoryTest() { System.out.println("Diagnostician is analyzing samples in the lab."); }
}