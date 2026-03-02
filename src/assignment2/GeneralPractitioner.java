package assignment2;

public class GeneralPractitioner extends Doctor {
	
	private double deptContribution = 1000.0;

	public GeneralPractitioner(String doctorName, String department, int doctorId) {
        super(doctorName, department, doctorId);
    }

    @Override
    public boolean addAppointment(Appointment a) throws QuotaFullException{
    	if (getBookedAppointmentCount() >= 1) {
            throw new QuotaFullException("The doctor's appointment quota is full.");
        }
    	return super.addAppointment(a);
    }

    @Override
    public boolean addLab(LabOrder lt) throws QuotaFullException{
    	if (getOrderedLabTestCount() >= 1) {
    		throw new QuotaFullException("The doctor's lab order quota is full.");
        }
    	return super.addLab(lt);
    }
    
    @Override
    public double calculateContribution() {
        double totalContribution = getBookedAppointmentCount() * deptContribution;
        return totalContribution;
    }

    @Override
    public String toString() {
        return super.toString() + " [Type: General Practitioner]";
    }
   
}
