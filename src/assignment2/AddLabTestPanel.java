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

public class AddLabTestPanel extends JPanel{
	
	private JLabel labTestNameLabel;
	private JLabel labTestCodeLabel;
	
	private JTextField name;
	private JTextField code;
	
	private JButton addLabTest;
	
	public AddLabTestPanel() {
		
		setBorder(BorderFactory.createTitledBorder("Add Lab Test"));
		setLayout(new GridLayout(5, 2, 2, 2));
		
		labTestNameLabel = new JLabel("Test Name: ");
		add(labTestNameLabel);
		
		name = new JTextField();
		add(name);
		
		labTestCodeLabel = new JLabel("Test Code: ");
		add(labTestCodeLabel);
		
		code = new JTextField();
		add(code);
		
		add(new JLabel());
		add(new JLabel());
		add(new JLabel());
		add(new JLabel());
		add(new JLabel());
		
		addLabTest = new JButton("Add Lab Test");
		add(addLabTest);
		
		addLabTest.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent event) {
				try {
					String ltName = name.getText();
					String ltCode = code.getText();
					
					if(ltName.isEmpty() || ltCode.isEmpty()) {
						JOptionPane.showMessageDialog(null, "Please fill all fields! ", "Warning", JOptionPane.WARNING_MESSAGE);
						return;
					}
					
					if(Main.findLabTest(ltCode) != null) {
						JOptionPane.showMessageDialog(null, "Lab Test with this code already exists!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					LabTest l = new LabTest(ltName, ltCode);
			        Main.labCatalog.add(l);
					
					JOptionPane.showMessageDialog(null, "Lab test added to catalog. " , "Success", JOptionPane.INFORMATION_MESSAGE);
					
					name.setText("");
					code.setText("");
				}catch(Exception e) {
					JOptionPane.showMessageDialog(null, "Try Again" + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
		});
	}

}
