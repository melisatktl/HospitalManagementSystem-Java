package assignment2;

public class Appointment {
	
	private Date appointmentDate;
	private Doctor doctor;
	private Patient patient;
	
	public Appointment(Date appointmentDate, Doctor doctor, Patient patient) {
		this.appointmentDate = appointmentDate;
		this.doctor = doctor;
		this.patient = patient;
	}

	public Date getAppointmentDate() {
		return appointmentDate;
	}

	public void setAppointmentDate(Date appointmentDate) {
		this.appointmentDate = appointmentDate;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = patient;
	}
	
	@Override
	public String toString() {
        return String.format("%s with %s on %s ", patient, doctor, appointmentDate);
	}

}
