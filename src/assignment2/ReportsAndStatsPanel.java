package assignment2;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class ReportsAndStatsPanel extends JPanel{
	
	public ReportsAndStatsPanel() {
		
		setLayout(new BorderLayout());
		JPanel buttonPanel = new JPanel(new FlowLayout());
		JButton displayAll = new JButton("Display All Accounts");
		JButton sortFinance = new JButton("Generate Financial Report (Sorted)");
		buttonPanel.add(displayAll);
		buttonPanel.add(sortFinance);
		
		JTextArea reportArea = new JTextArea();
	    reportArea.setEditable(false);
	    reportArea.setFont(new Font("Melisa", Font.PLAIN, 12)); 
	    JScrollPane scrollPane = new JScrollPane(reportArea);
	    
	    add(buttonPanel, BorderLayout.NORTH);
	    add(scrollPane, BorderLayout.CENTER);
	    
	    displayAll.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent event) {
	    		String data = Main.displayAccounts(); 
	            reportArea.setText(data);
	    	}
	    });
	    
	    sortFinance.addActionListener(new ActionListener() {
	    	public void actionPerformed(ActionEvent event) {
	    		String dataa = Main.sortedFinancialStats(); 
	            reportArea.setText(dataa);
	    	}
	    });
	    
	    
	}

}
