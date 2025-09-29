package assignment4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SimpleFormGUI {
	
	    public static void main(String[] args) {
	        // Create the frame
	        JFrame frame = new JFrame("User Information Form");
	        frame.setSize(400, 250);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setLayout(new GridLayout(4, 2, 10, 10)); // 4 rows, 2 columns

	        // Create components
	        JLabel nameLabel = new JLabel("Name:");
	        JTextField nameField = new JTextField();

	        JLabel emailLabel = new JLabel("Email:");
	        JTextField emailField = new JTextField();

	        JLabel genderLabel = new JLabel("Gender:");
	        String[] genders = {"Male", "Female", "Other"};
	        JComboBox<String> genderBox = new JComboBox<>(genders);

	        JButton submitButton = new JButton("Submit");

	        // Add action listener to button
	        submitButton.addActionListener(e -> {
	            String name = nameField.getText();
	            String email = emailField.getText();
	            String gender = (String) genderBox.getSelectedItem();
	            JOptionPane.showMessageDialog(frame,
	                "Name: " + name + "\nEmail: " + email + "\nGender: " + gender,
	                "Submitted Info",
	                JOptionPane.INFORMATION_MESSAGE);
	        });

	        // Add components to frame
	        frame.add(nameLabel);
	        frame.add(nameField);
	        frame.add(emailLabel);
	        frame.add(emailField);
	        frame.add(genderLabel);
	        frame.add(genderBox);
	        frame.add(new JLabel()); // empty cell
	        frame.add(submitButton);

	        // Make frame visible
	        frame.setVisible(true);
	    }
	}


