package assignment2;

import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class ApplicationFrame extends JFrame{
	
	private JTabbedPane tabbedPane ;
	private AddDoctorPanel panelWest ;
	private AddLabTestPanel panelEast ;
	private AddPatientPanel panelCenter ;
	private BookAppointment panelLeft;
	private OrderLabTest panelRight;
	private ReportsAndStatsPanel panel;
	
	public ApplicationFrame() {
		
		panelWest = new AddDoctorPanel();
		panelEast = new AddLabTestPanel();
		panelCenter = new AddPatientPanel();
		panelLeft = new BookAppointment();
		panelRight = new OrderLabTest();
		panel = new ReportsAndStatsPanel();
		
		tabbedPane = new JTabbedPane();
		
		JPanel registrationPanel = new JPanel(new GridLayout(1, 3, 10, 10));
		registrationPanel.add(panelWest);
		registrationPanel.add(panelCenter);
		registrationPanel.add(panelEast);
		tabbedPane.addTab("Registration", registrationPanel);
		
		JPanel operationsPanel = new JPanel(new GridLayout(1, 2, 10, 10));
		operationsPanel.add(panelLeft);
		operationsPanel.add(panelRight);
		tabbedPane.addTab("Operations", operationsPanel);
		
		tabbedPane.addTab("Reports & Stats", panel);
		
		add(tabbedPane);
	}
	

}
