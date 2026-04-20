import com.hospital.roles;
import com.hospital.interfaces.EmergencyMedicalServices;

// PARAMEDICS
public class Paramedic extends Person implements EmergencyMedicalServices {
    public Paramedic(long id,String firstName, String lastName) { super(id, firstName, lastName); }
    
    @Override public void provideFirstAid() { System.out.println("Paramedic is providing first aid."); }
    @Override public void performEmergencyActions() { System.out.println("Paramedic is performing emergency medical actions (including catheterization)."); }
    public void transport() { System.out.println("Providing medical transport."); }
}