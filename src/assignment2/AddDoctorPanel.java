package assignment2;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AddDoctorPanel extends JPanel{
	
	private static ArrayList<Doctor> doctors = new ArrayList<Doctor>();
	private static ArrayList<Billable> hospitalDatabase = new ArrayList<Billable>();
	
	private JLabel doctorNameLabel;
	private JLabel doctorDepLabel;
	private JLabel doctorIdLabel;
	private JLabel doctorTypeLabel;
	private JLabel doctorLabelPlane;
	
	private JTextField name;
	private JTextField dep;
	private JTextField id;
	
	private JComboBox type;
	
	private JButton addDoctor;
	
	private GridLayout layout;
	
	public AddDoctorPanel() {
		
		setBorder(BorderFactory.createTitledBorder("Add New Doctor"));
		layout = new GridLayout(5, 2, 2, 2);
		setLayout(layout);
		
		doctorNameLabel = new JLabel("Name: ");
		doctorDepLabel = new JLabel("Department: ");
		doctorIdLabel = new JLabel("ID: ");
		doctorTypeLabel = new JLabel("Type: ");
		doctorLabelPlane = new JLabel();
		name = new JTextField();
		dep = new JTextField();
		id = new JTextField();
		
		String[] types = {"GeneralPractitioner", "Specialist", "Surgeon"};
		type = new JComboBox<String>(types);
		type.setMaximumRowCount(3);
		
		addDoctor = new JButton("Add Doctor");
		
		add(doctorNameLabel);
		add(name);
		add(doctorDepLabel);
		add(dep);
		add(doctorIdLabel);
		add(id);
		add(doctorTypeLabel);
		add(type);
		add(doctorLabelPlane);
		add(addDoctor);
		
		addDoctor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				try {
					String docName = name.getText();
					String docDep = dep.getText();
					int docID = Integer.parseInt(id.getText());
					String docType = type.getSelectedItem().toString();
					
					if(docName.isEmpty() || docDep.isEmpty() || id.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "Please fill all fields! ", "Warning", JOptionPane.WARNING_MESSAGE);
						return;
					}
					
					if(Main.findDoctor(docID) != null) {
						JOptionPane.showMessageDialog(null, "Doctor with this ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					int docChoice = 0;
					DoctorType doctorOption;
					if(docType.equals("GeneralPractitioner")) {
						docChoice = 1;
					}else if(docType.equals("Surgeon")) {
						docChoice = 2;
					}else if(docType.equals("Specialist")) {
						docChoice = 3;
					}
					doctorOption = DoctorType.fromInt(docChoice);
					Doctor d = null;
				    switch (doctorOption) {

				        case GENERAL_PRACTITIONER:
				            d = new GeneralPractitioner(docName, docDep, docID);
				            break;

				        case SURGEON:
				            d = new Surgeon(docName, docDep, docID);
				            break;

				        case SPECIALIST:
				            d = new Specialist(docName, docDep, docID);
				            break;
				    }

				    Main.doctors.add(d);
				    Main.hospitalDatabase.add(d);
				    
				    JOptionPane.showMessageDialog(null, "A new doctor has been added successfully!\nTotal number of doctors in the hospital: " + Doctor.getDoctorCount(), "Success", JOptionPane.INFORMATION_MESSAGE);
					
					name.setText("");
					dep.setText("");
					id.setText("");
				}catch(Exception e) {
					JOptionPane.showMessageDialog(null, "Try Again" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
	}
}
