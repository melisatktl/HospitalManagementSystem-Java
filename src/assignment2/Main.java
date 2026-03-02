package assignment2;
import java.util.*;
import javax.swing.JFrame;

public class Main {
	public static ArrayList<Doctor> doctors = new ArrayList<Doctor>();
    public static ArrayList<Patient> patients = new ArrayList<Patient>();
    public static ArrayList<LabTest> labCatalog = new ArrayList<LabTest>();
    public static ArrayList<Billable> hospitalDatabase = new ArrayList<Billable>();

	public static void main(String[] args) {
		ApplicationFrame frame = new ApplicationFrame();
		frame.setTitle("Hospital Management System - Assignment 9");
		frame.setSize(800, 600);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
		
	}
	
	public  static Doctor findDoctor(int id) {
		for (Doctor d : doctors) {
			if(d.getDoctorId() == id) {
				return d;
			}
		}
		return null;
	}
	
	public  static Patient findPatient(int id) {
		for (Patient p : patients) {
			if(p.getPatientId()== id) {
				return p;
			}
		}
		return null;
	}
	
	public  static LabTest findLabTest(String code) {
		for (LabTest lt : labCatalog) {
			if(lt.getTestCode().equals(code)) {
				return lt;
			}
		}
		return null;
	}
	
	public static void cancelAppointment(Scanner s) {

		boolean checkDoc = false;
		Doctor doctor = null;
		System.out.println("Enter doctor ID: ");
		int dId = s.nextInt();	
		s.nextLine();
		Iterator<Doctor> dIt = doctors.iterator();
		
		while(dIt.hasNext()) {
			Doctor a = dIt.next();
			if(a.getDoctorId() == dId) {
				checkDoc = true;
				doctor = a;
				break;
			}
		}
		if(!checkDoc) {
			System.out.println("There is no doctor with that ID.");
			return;
		}
		
		Patient patient = null;
		boolean checkPat = false;
		System.out.println("Enter patient ID: ");
		int pId = s.nextInt();
		s.nextLine();
		Iterator<Patient> pIt = patients.iterator();
		
		while(pIt.hasNext()) {
			Patient a = pIt.next();
			if(a.getPatientId() == pId) {
				checkPat = true;
				patient = a;
				break;
			}
		}
		if(!checkPat) {
			System.out.println("There is no patient with that ID.");
			return;
		}
		

		System.out.println("Enter appointment date to cancel (DD/MM/YYYY): ");
		String date = s.nextLine();
		
		boolean cancel = doctor.cancelAppointment(pId, date);
		if(cancel) {
			System.out.println("The appointment for " +  patient + " with " + doctor + " on " + date + " has been cancelled.\n");
		}
	}
	
	public static String displayAccounts() {
		
		StringBuilder sb = new StringBuilder();
		
		sb.append("--- Doctors ---\n");
		Iterator<Doctor> dIt = doctors.iterator();
		while(dIt.hasNext()) {
			Doctor d = dIt.next();
			sb.append("Doctor: " + d.toString() + "\n");
			
			sb.append("Booked Appointments:\n");
            if (d.getBookedAppointmentCount() == 0) {
            	sb.append("(none)\n");
            } else {
                Iterator<Appointment> aIt = d.getBookedAppointments().iterator();
                while(aIt.hasNext()) {
                	Appointment a = aIt.next();
                	if(a.getPatient().equals(null)) {
                		sb.append("(none)\n");
                	}else {
                		sb.append(a.getPatient().getPatientName() + " - " + a.getAppointmentDate() + "\n");
                	}
                }
            }

            sb.append("Ordered Lab Tests:\n");
            if (d.getOrderedLabTestCount() == 0) {
            	sb.append("  - (none)\n");
            } else {
            	Iterator<LabOrder> lIt = d.getOrderedLabTests().iterator();
            	 while(lIt.hasNext()) {
                 	LabOrder lt = lIt.next();
                    if (lt instanceof MedicareOrder) {
                    	
                    	MedicareOrder o = (MedicareOrder) lt;
                    	double originalBase = o.getBase();
                        o.setBase(0.80 * originalBase); 
                        sb.append(o.info() + " which is 20% less from the original " + originalBase + "TRY price due to end of year discount\n");
                        o.setBase(originalBase);
                        
                    } else {
                    	sb.append(lt.info() + "\n");
                    }
                 }
            }
            
            sb.append("Doctor's Activity Summary:\n");
            if (d.getBookedAppointmentCount() > 0) {
            	sb.append(d.info() + "\n");
            } else {
            	sb.append("(none)\n");
            }
		}

		sb.append("--- Patients ---\n");
        Iterator<Patient> pIt = patients.iterator();
        while(pIt.hasNext()) {
			Patient p = pIt.next();
			sb.append(p.toString() + "\n");
        }
        return sb.toString();
	}
	
	public static void cancelLabOrder(Scanner s) {

		boolean checkDoc = false;
		Doctor doctor = null;
		System.out.println("Enter doctor ID: ");
		int dId = s.nextInt();	
		s.nextLine();
		Iterator<Doctor> dIt = doctors.iterator();
		
		while(dIt.hasNext()) {
			Doctor a = dIt.next();
			if(a.getDoctorId() == dId) {
				checkDoc = true;
				doctor = a;
				break;
			}
		}
		if(!checkDoc) {
			System.out.println("There is no doctor with that ID.");
			return;
		}
		
		Patient patient = null;
		boolean checkPat = false;
		System.out.println("Enter patient ID: ");
		int pId = s.nextInt();
		s.nextLine();
		Iterator<Patient> pIt = patients.iterator();
		
		while(pIt.hasNext()) {
			Patient a = pIt.next();
			if(a.getPatientId() == pId) {
				patient = a;
				checkPat = true;
				break;
			}
		}
		if(!checkPat) {
			System.out.println("There is no patient with that ID.");
			return;
		}
		
		LabTest labTest = null;
		boolean checkLab = false;
	        
	    System.out.print("Search for a lab test code: ");
	    String testCode = s.nextLine();
	    Iterator<LabTest> lIt = labCatalog.iterator();
		
		while(lIt.hasNext()) {
			LabTest a = lIt.next();
			if(a.getTestCode().equals(testCode)) {
				labTest = a;
				checkLab = true;
				break;
			}
		}
		
		if(!checkLab) {
			System.out.println("There is no lab test with that code in the catalog.");
			return;
		}
		
		boolean cancel = doctor.cancelLabOrder(pId, testCode);
		if(cancel) {
			System.out.println("The lab test order " +  labTest.getTestName() + " for " + patient + " has been removed from " + doctor + "'s orders\n");
		}
	}
	
	public static String sortedFinancialStats() {
		StringBuilder sb = new StringBuilder();
		ArrayList<Doctor> tempDoctorList = new ArrayList<Doctor>();
		for(Billable b : hospitalDatabase) {
			if(b instanceof Doctor) {
				Doctor d = (Doctor) b;
				tempDoctorList.add(d);
			}
		}
		Collections.sort(labCatalog, new LabOrderCostComparator(hospitalDatabase));
		Collections.sort(tempDoctorList);
		
		sb.append("[Doctors] Sorted by Contribution (Descending):\n");
		int i = 1;
		for(Doctor d : tempDoctorList) {
			sb.append(i + ". " + d.toString() + " - " + d.calculateContribution() + " TRY\n");
			i++;
		}
		
		LabOrderCostComparator calculator = new LabOrderCostComparator(hospitalDatabase);
		sb.append("[Lab Tests] Sorted by Total Revenue (Ascending):\n");
		int j = 1;
		for(LabTest lt : labCatalog) {
			double total = calculator.calculateTotalCost(lt);
			sb.append(j + ". " + lt.toString() + " : " + "Total Generated: " + total + " TRY\n");
			j++;
		}
		return sb.toString();
	}

}
