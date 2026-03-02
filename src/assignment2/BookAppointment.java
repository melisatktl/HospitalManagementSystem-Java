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

public class BookAppointment extends JPanel{
	
	private JLabel patIdLabel;
	private JLabel docIdLabel;
	private JLabel dateLabel;
	
	private JTextField patId;
	private JTextField docId;
	private JTextField date;
	
	private JButton bookAppointment;
	
	public BookAppointment() {
		setBorder(BorderFactory.createTitledBorder("Book Appointment"));
		setLayout(new GridLayout(5, 2, 2, 2));
		
		patIdLabel = new JLabel("Patient ID: ");
		add(patIdLabel);
		
		patId = new JTextField();
		add(patId);
		
		docIdLabel = new JLabel("Doctor ID: ");
		add(docIdLabel);
		
		docId = new JTextField();
		add(docId);
		
		dateLabel = new JLabel("Date (DD/MM/YYYY)");
		add(dateLabel);
		
		date = new JTextField();
		add(date);
		
		add(new JLabel());
		add(new JLabel());
		add(new JLabel());
		
		bookAppointment = new JButton("Book Appointment");
		add(bookAppointment);
		
		bookAppointment.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				try {
					int pId = Integer.parseInt(patId.getText());
					int dId = Integer.parseInt(docId.getText());
					String dDate = date.getText();
					
					if(patId.getText().isEmpty() || docId.getText().isEmpty() || dDate.isEmpty()) {
						JOptionPane.showMessageDialog(null, "Please fill all fields! ", "Warning", JOptionPane.WARNING_MESSAGE);
						return;
					}
					
					if(Main.findDoctor(dId) == null) {
						JOptionPane.showMessageDialog(null, "There is no doctor with that ID.", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}else if(Main.findPatient(pId) == null) {
						JOptionPane.showMessageDialog(null, "There is no patient with that ID.", "Error", JOptionPane.ERROR_MESSAGE);
					}
					
					String[] splitDate = dDate.split("/");
					if (splitDate.length != 3) {
						JOptionPane.showMessageDialog(null, "Use DD/MM/YYYY format.", "Error", JOptionPane.ERROR_MESSAGE);
					}
					int d = Integer.parseInt(splitDate[0]);
					int m = Integer.parseInt(splitDate[1]);
					int y = Integer.parseInt(splitDate[2]);
					Date myDate = new Date(d, m, y);
					
					Appointment a = new Appointment(myDate , Main.findDoctor(dId) , Main.findPatient(pId));
					Main.findDoctor(dId).addAppointment(a);
					
				    JOptionPane.showMessageDialog(null, "Appointment successfully created for " + a , "Success", JOptionPane.INFORMATION_MESSAGE);
					
					
					patId.setText("");
					docId.setText("");
					date.setText("");
				}catch(QuotaFullException e) {
					JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}catch(NotValidDateException e) {
					JOptionPane.showMessageDialog(null, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}catch(Exception e) {
					JOptionPane.showMessageDialog(null, "Try Again" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
			
		});
		
	}
	

}
