package assignment2;

public class MedicareOrder extends LabOrder{
	
	private double base = 1000.0;
	
	public MedicareOrder(String labName, String labCode, Patient forPatient) {
		super(labName, labCode, forPatient);
	}
	
	@Override
	public double calculateContribution() {
		return base;
	}
	@Override
    public String info() {
    	return super.info() + "via the Medicare System";
    }
	
	public double getBase() {
		return base;
	}

	public void setBase(double base) {
		this.base = base;
	}

}
