package assignment2;

public class Patient {
	
	private String patientName;
	private int patientId;
	private static int patientCount = 0;
	
	public Patient(String patientName, int patientId) {
		this.patientName = patientName;
		this.patientId = patientId;
		
		incrementP();
	}

	public String getPatientName() {
		return patientName;
	}

	public void setPatientName(String patientName) {
		this.patientName = patientName;
	}

	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}

	public static int getPatientCount() {
		return patientCount;
	}
	
	public static void incrementP() {
		patientCount++;
	}
	
	@Override
	public String toString() {
		return String.format(" patient " + patientName + " (ID: " + patientId + ")");
	}

}
