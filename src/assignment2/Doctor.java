package assignment2;
import java.util.*;

public abstract class Doctor implements Billable, Comparable<Doctor>{
	private String doctorName;
	private String department;
	private int doctorId;
	private static int doctorCount = 0;
	
	protected ArrayList<Appointment> bookedAppointments = new ArrayList<Appointment>();
	protected ArrayList<LabOrder> orderedLabTests = new ArrayList<LabOrder>();
	protected int bookedAppointmentCount = 0;
	protected int orderedLabTestCount = 0;
	
	public Doctor() {
		this("", "", 0);
	}
	
	public Doctor(String doctorName, String department, int doctorId) {
		this.doctorName = doctorName;
		this.department = department;
		this.doctorId = doctorId;

		incrementD();
	}
	
	public boolean addAppointment(Appointment a) throws QuotaFullException{
		bookedAppointments.add(a);
		bookedAppointmentCount++;
		return true;
	}

    public boolean addLab(LabOrder lt) throws QuotaFullException{
    	orderedLabTests.add(lt);
    	orderedLabTestCount++;
    	return true;
    }
    
    public boolean cancelAppointment(int patientId, String date) {
    	Iterator<Appointment> myIt = bookedAppointments.iterator();
    	while(myIt.hasNext()) {
    		Appointment a = myIt.next();
    		if(a.getPatient().getPatientId() == patientId) {
    			if(a.getAppointmentDate().toString().equals(date)) {
    				myIt.remove();
    				bookedAppointmentCount--;
    				return true;
    			}
    		}
    	}
    	return false;
    }
    
    public boolean cancelLabOrder(int patientId, String labCode) {
    	Iterator<LabOrder> myIt = orderedLabTests.iterator();
    	while(myIt.hasNext()) {
    		LabOrder a = myIt.next();
    		if(a.getForPatient().getPatientId() == patientId) {
    			if(a.getLabCode().equals(labCode)) {
    				myIt.remove();
    				orderedLabTestCount--;
    				return true;
    			}
    		}
    	}
    	return false;
    	
    }
    
    public abstract double calculateContribution();
    
    @Override
    public String info() {
    	return "Doctor with id number " + getDoctorId() + " named " + getDoctorName() + " from department " + getDepartment() + " will contribute " + calculateContribution() + " TRY.";
    }
    
    @Override
    public int compareTo(Doctor other) {
        return Double.compare(other.calculateContribution(), this.calculateContribution());
    }

	public String getDoctorName() {
		return doctorName;
	}

	public String getDepartment() {
		return department;
	}

	public int getDoctorId() {
		return doctorId;
	}

	public static int getDoctorCount() {
		return doctorCount;
	}
	
	public static void incrementD() {
		doctorCount++;
	}
	
	public int getBookedAppointmentCount() {
		return bookedAppointmentCount;
	}
	
	public int getOrderedLabTestCount() {
		return orderedLabTestCount;
	}
	
	public ArrayList<LabOrder> getOrderedLabTests() {
		return orderedLabTests;
	}

	public ArrayList<Appointment> getBookedAppointments() {
		return bookedAppointments;
	}
	
	
	@Override
	public String toString() {
		return String.format(doctorName + "(" + department + ")");
	}

}
