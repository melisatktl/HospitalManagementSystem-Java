package assignment2;

public class ExternalOrder extends LabOrder{
	
	private double base = 10000.0;
	
	public ExternalOrder(String labName, String labCode, Patient forPatient) {
		super(labName, labCode, forPatient);
	}
	
	@Override
	public double calculateContribution() {
		return base;
	}
	@Override
    public String info() {
    	return super.info() + "outside the hospital.";
    }
	
	public double getBase() {
		return base;
	}

	public void setBase(double base) {
		this.base = base;
	}

}
