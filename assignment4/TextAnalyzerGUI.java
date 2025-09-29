package assignment4;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TextAnalyzerGUI {
	
	    public static void main(String[] args) {
	        // Create frame
	        JFrame frame = new JFrame("Text Analyzer");
	        frame.setSize(500, 400);
	        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        frame.setLayout(new BorderLayout(10, 10));

	        // Create JTextArea with scrollbars
	        JTextArea textArea = new JTextArea();
	        JScrollPane scrollPane = new JScrollPane(textArea,
	                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
	                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

	        // Create JLabel to show word and character count
	        JLabel infoLabel = new JLabel("Words: 0 | Characters: 0");
	        infoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
	        infoLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

	        // Add listener to update label as text changes
	        textArea.addKeyListener(new KeyAdapter() {
	            public void keyReleased(KeyEvent e) {
	                String text = textArea.getText().trim();
	                int charCount = text.length();
	                int wordCount = text.isEmpty() ? 0 : text.split("\\s+").length;
	                infoLabel.setText("Words: " + wordCount + " | Characters: " + charCount);
	            }
	        });

	        // Add components to frame
	        frame.add(scrollPane, BorderLayout.CENTER);
	        frame.add(infoLabel, BorderLayout.SOUTH);

	        // Make frame visible
	        frame.setVisible(true);
	    }
	}


