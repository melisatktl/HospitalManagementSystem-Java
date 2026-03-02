package assignment2;

public class Specialist extends GeneralPractitioner {
	
	private double deptContribution = 2000.0;
	
	public Specialist(String doctorName, String department, int doctorId) {
        super(doctorName, department, doctorId);
    }

    @Override
    public boolean addAppointment(Appointment a) throws QuotaFullException{
    	if (getBookedAppointmentCount() >=  2) {
    		throw new QuotaFullException("The doctor's appointment quota is full.");
        }else {
        	bookedAppointments.add(a);
    		bookedAppointmentCount++;
    		return true;
        }
    }

    @Override
    public boolean addLab(LabOrder lt) throws QuotaFullException{
    	if (getOrderedLabTestCount() >= 2) {
    		throw new QuotaFullException("The doctor's lab order quota is full.");
        }else {
        	orderedLabTests.add(lt);
        	orderedLabTestCount++;
        	return true;
        }
    }
    
    @Override
    public double calculateContribution() {
        double totalContribution = getBookedAppointmentCount() * deptContribution;
        return totalContribution;
    }
   
    @Override
    public String toString() {
        return getDoctorName() + "(" + getDepartment() + ")" + " [Type: Specialist]";
    }

}
