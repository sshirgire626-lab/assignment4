package assignment4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginForm {
	

	
	    private static int attempts = 0;

	    public static void main(String[] args) {
	        // Create frame
	        JFrame frame = new JFrame("Login Form");
	        frame.setSize(350, 200);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setLayout(new GridLayout(4, 2, 10, 10));

	        // Create components
	        JLabel userLabel = new JLabel("Username:");
	        JTextField userField = new JTextField();

	        JLabel passLabel = new JLabel("Password:");
	        JPasswordField passField = new JPasswordField();

	        JButton loginButton = new JButton("Login");
	        JButton resetButton = new JButton("Reset");

	        // Add action listener for login
	        loginButton.addActionListener(e -> {
	            String username = userField.getText();
	            String password = new String(passField.getPassword());

	            // Replace with your actual credentials
	            String validUser = "admin";
	            String validPass = "1234";

	            if (username.equals(validUser) && password.equals(validPass)) {
	                JOptionPane.showMessageDialog(frame, "Login successful");
	                attempts = 0; // reset attempts on success
	            } else {
	                attempts++;
	                if (attempts >= 3) {
	                    JOptionPane.showMessageDialog(frame, "Login Failed");
	                    loginButton.setEnabled(false); // disable login after 3 attempts
	                } else {
	                    JOptionPane.showMessageDialog(frame, "Username or Password is incorrect");
	                }
	            }
	        });

	        // Add action listener for reset
	        resetButton.addActionListener(e -> {
	            userField.setText("");
	            passField.setText("");
	        });

	        // Add components to frame
	        frame.add(userLabel);
	        frame.add(userField);
	        frame.add(passLabel);
	        frame.add(passField);
	        frame.add(loginButton);
	        frame.add(resetButton);

	        // Make frame visible
	        frame.setVisible(true);
	    }
	}

