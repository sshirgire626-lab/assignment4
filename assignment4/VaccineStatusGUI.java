package assignment4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VaccineStatusGUI {
	
	    public static void main(String[] args) {
	        // Create frame
	        JFrame frame = new JFrame("Vaccine Status");
	        frame.setSize(400, 250);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setLayout(new GridLayout(5, 2, 10, 10));

	        // Create components
	        JLabel nameLabel = new JLabel("Select Name:");
	        String[] names = {"Amit", "Sneha", "Rahul", "Priya"};
	        JComboBox<String> nameBox = new JComboBox<>(names);

	        JLabel vaccineLabel = new JLabel("Select Vaccine:");
	        String[] vaccines = {"Covaxin", "Covishield", "Sputnik V"};
	        JComboBox<String> vaccineBox = new JComboBox<>(vaccines);

	        JCheckBox doseCheckBox = new JCheckBox("1st Dose Taken");

	        JButton showButton = new JButton("Show");
	        JLabel resultLabel = new JLabel("Details will appear here.");

	        // Add action listener to Show button
	        showButton.addActionListener(e -> {
	            String selectedName = (String) nameBox.getSelectedItem();
	            String selectedVaccine = (String) vaccineBox.getSelectedItem();
	            String doseStatus = doseCheckBox.isSelected() ? "Yes" : "No";

	            resultLabel.setText("Name: " + selectedName +
	                                ", Vaccine: " + selectedVaccine +
	                                ", 1st Dose Taken: " + doseStatus);
	        });

	        // Add components to frame
	        frame.add(nameLabel);
	        frame.add(nameBox);
	        frame.add(vaccineLabel);
	        frame.add(vaccineBox);
	        frame.add(new JLabel()); // empty cell
	        frame.add(doseCheckBox);
	        frame.add(new JLabel()); // empty cell
	        frame.add(showButton);
	        frame.add(new JLabel()); // empty cell
	        frame.add(resultLabel);

	        // Make frame visible
	        frame.setVisible(true);
	    }
	}


