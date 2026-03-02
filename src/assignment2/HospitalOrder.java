package assignment2;

public class HospitalOrder extends LabOrder{
	
	private double base = 500.0;
	
	public HospitalOrder(String labName, String labCode, Patient forPatient) {
		super(labName, labCode, forPatient);
	}
	
	@Override
	public double calculateContribution() {
		return base;
	}
	@Override
    public String info() {
    	return super.info() + "within the hospital.";
    }

	public double getBase() {
		return base;
	}

	public void setBase(double base) {
		this.base = base;
	}

}
