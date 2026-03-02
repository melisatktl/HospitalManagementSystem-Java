package assignment2;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class AddPatientPanel extends JPanel{
	
	private JLabel patientNameLabel;
	private JLabel patientIdLabel;
	
	private JTextField name;
	private JTextField id;
	
	private JButton addPatient;
	
	public AddPatientPanel() {
		
		setBorder(BorderFactory.createTitledBorder("Add New Patient"));
		setLayout(new GridLayout(5, 2, 2, 2));
		
		patientNameLabel = new JLabel("Name: ");
		add(patientNameLabel);
		
		name = new JTextField();
		add(name);
		
		patientIdLabel = new JLabel("ID: ");
		add(patientIdLabel);
		
		id = new JTextField();
		add(id);
		
		add(new JLabel());
		add(new JLabel());
		add(new JLabel());
		add(new JLabel());
		add(new JLabel());
		
		addPatient = new JButton("Add Patient");
		add(addPatient);
		
		addPatient.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				try {
					String patName = name.getText();
					int patId = Integer.parseInt(id.getText());
					
					if(patName.isEmpty() || id.getText().isEmpty()) {
						JOptionPane.showMessageDialog(null, "Please fill all fields! ", "Warning", JOptionPane.WARNING_MESSAGE);
						return;
					}
					
					if(Main.findPatient(patId) != null) {
						JOptionPane.showMessageDialog(null, "Patient with this ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					Patient p = new Patient(patName, patId);
					Main.patients.add(p);
					
					JOptionPane.showMessageDialog(null, "A new patient has been registered successfully!\nTotal number of patients in the hospital: " + Patient.getPatientCount(), "Success", JOptionPane.INFORMATION_MESSAGE);
					
					name.setText("");
					id.setText("");
				}catch(Exception e) {
					JOptionPane.showMessageDialog(null, "Try Again" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
	}

}
