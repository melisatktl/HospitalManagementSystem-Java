package assignment2;

public class LabOrder implements Billable{
	private String labName;
	private String labCode;
	private Patient forPatient;
	
	public LabOrder(String labName, String labCode, Patient forPatient) {
		this.labName = labName;
		this.labCode = labCode;
		this.forPatient = forPatient;
	}
	
	@Override
	public double calculateContribution() {
		return 0.0;
	}
	@Override
    public String info() {
    	return "A " + labName + " (Code# " + labCode + ") is ordered for " + forPatient.getPatientName() + " that costs " + calculateContribution() + "TRY ";
    }
	
	public String getLabName() {
		return labName;
	}

	public String getLabCode() {
		return labCode;
	}

	public Patient getForPatient() {
		return forPatient;
	}

}
