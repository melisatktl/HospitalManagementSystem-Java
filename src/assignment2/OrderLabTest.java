package assignment2;

import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class OrderLabTest extends JPanel{
	
	private JLabel patIdLabel;
	private JLabel docIdLabel;
	private JLabel codeLabel;
	private JLabel providerLabel;
	
	private JTextField patId;
	private JTextField docId;
	private JTextField code;
	
	private JComboBox provider;
	
	private JButton orderLabTest;
	
	public OrderLabTest() {
		setBorder(BorderFactory.createTitledBorder("Order Lab Test"));
		setLayout(new GridLayout(5, 2, 2, 2));
		
		patIdLabel = new JLabel("Patient ID: ");
		add(patIdLabel);
		
		patId = new JTextField();
		add(patId);
		
		docIdLabel = new JLabel("Doctor ID: ");
		add(docIdLabel);
		
		docId = new JTextField();
		add(docId);
		
		codeLabel = new JLabel("Test Code: ");
		add(codeLabel);
		
		code = new JTextField();
		add(code);
		
		providerLabel = new JLabel("Provider: ");
		add(providerLabel);
		
		String[] providers = {"MediCare", "Hospital", "External"};
		provider = new JComboBox<String>(providers);
		provider.setMaximumRowCount(3);
		add(provider);
		
		add(new JLabel());
		
		orderLabTest = new JButton("Order Lab Test");
		add(orderLabTest);
		
		orderLabTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				try {
					int pId = Integer.parseInt(patId.getText());
					int dId = Integer.parseInt(docId.getText());
					String testCode = code.getText();
					String orderProvider = provider.getSelectedItem().toString();
					
					if(patId.getText().isEmpty() || docId.getText().isEmpty() || testCode.isEmpty() || orderProvider.isEmpty()) {
						JOptionPane.showMessageDialog(null, "Please fill all fields! ", "Warning", JOptionPane.WARNING_MESSAGE);
						return;
					}
					
					if(Main.findDoctor(dId) == null) {
						JOptionPane.showMessageDialog(null, "There is no doctor with that ID.", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}else if(Main.findPatient(pId) == null) {
						JOptionPane.showMessageDialog(null, "There is no patient with that ID.", "Error", JOptionPane.ERROR_MESSAGE);
					}else if(Main.findLabTest(testCode) == null) {
						JOptionPane.showMessageDialog(null, "There is no lab test with that code.", "Error", JOptionPane.ERROR_MESSAGE);
					}
					
					LabOrder lo = null;
					if(orderProvider.equalsIgnoreCase("Medicare")) {
						lo = new MedicareOrder(Main.findLabTest(testCode).getTestName(), Main.findLabTest(testCode).getTestCode(), Main.findPatient(pId));
					}else if(orderProvider.equalsIgnoreCase("Hospital")) {
						lo = new HospitalOrder(Main.findLabTest(testCode).getTestName(), Main.findLabTest(testCode).getTestCode(), Main.findPatient(pId));
					}else if(orderProvider.equalsIgnoreCase("External")) {
						lo = new ExternalOrder(Main.findLabTest(testCode).getTestName(), Main.findLabTest(testCode).getTestCode(), Main.findPatient(pId));
					}
					
				    Main.findDoctor(dId).addLab(lo);
				    Main.hospitalDatabase.add(lo);
		
				    JOptionPane.showMessageDialog(null, String.format("The lab test %s is ordered by %s for patient %s", Main.findLabTest(testCode), Main.findDoctor(dId), Main.findPatient(pId).getPatientName()) , "Success", JOptionPane.INFORMATION_MESSAGE);
					
					
					patId.setText("");
					docId.setText("");
					code.setText("");
				}catch(QuotaFullException e) {
					JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}catch(Exception e) {
					JOptionPane.showMessageDialog(null, "Try Again" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				} 
				
			}
		});
	}
}
