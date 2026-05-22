import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.io.*;

public class AIChatBot extends JFrame implements ActionListener {

    // GUI Components
    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton, clearButton, saveButton;

    // FAQ Database
    HashMap<String, String> faq;

    // Constructor
    public AIChatBot() {

        // Window Settings
        setTitle("Advanced Artificial Intelligence Chatbot");
        setSize(700, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Chat Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBackground(Color.BLACK);
        chatArea.setForeground(Color.GREEN);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input Field
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        // Buttons
        sendButton = new JButton("Send");
        clearButton = new JButton("Clear Chat");
        saveButton = new JButton("Save Chat");

        // Button Font
        sendButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));

        // Bottom Panel
        JPanel panel = new JPanel(new BorderLayout());

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(sendButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(saveButton);

        panel.add(inputField, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.EAST);

        // Add Components
        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        // Action Listeners
        sendButton.addActionListener(this);
        clearButton.addActionListener(this);
        saveButton.addActionListener(this);
        inputField.addActionListener(this);

        // Load FAQ
        loadFAQ();

        // Welcome Message
        chatArea.append("====================================\n");
        chatArea.append("      AI CHATBOT STARTED\n");
        chatArea.append("====================================\n");
        chatArea.append("Bot: Hello! I am your AI Chatbot.\n");
        chatArea.append("Bot: Ask me anything.\n\n");

        setVisible(true);
    }

    // FAQ Data
    public void loadFAQ() {

        faq = new HashMap<>();

        faq.put("hello", "Hello! How can I help you?");
        faq.put("hi", "Hi! Nice to meet you.");
        faq.put("how are you", "I am fine. Thank you!");
        faq.put("your name", "My name is Java AI Chatbot.");
        faq.put("course", "We provide IT, Computer and Engineering courses.");
        faq.put("java", "Java is an object-oriented programming language.");
        faq.put("ai", "Artificial Intelligence is simulation of human intelligence.");
        faq.put("machine learning", "Machine Learning allows systems to learn automatically.");
        faq.put("nlp", "NLP stands for Natural Language Processing.");
        faq.put("database", "Database stores information in organized format.");
        faq.put("bye", "Goodbye! Have a great day.");
        faq.put("thank", "You're welcome!");
    }

    // Button Actions
    @Override
    public void actionPerformed(ActionEvent e) {

        // SEND BUTTON
        if (e.getSource() == sendButton || e.getSource() == inputField) {

            String userText = inputField.getText().trim();

            if (userText.isEmpty()) {
                return;
            }

            // Display User Message
            chatArea.append("You: " + userText + "\n");

            // Generate Bot Response
            String response = generateResponse(userText.toLowerCase());

            // Display Bot Response
            chatArea.append("Bot: " + response + "\n\n");

            // Clear Input
            inputField.setText("");
        }

        // CLEAR BUTTON
        if (e.getSource() == clearButton) {

            chatArea.setText("");

            chatArea.append("Chat Cleared Successfully.\n\n");
        }

        // SAVE BUTTON
        if (e.getSource() == saveButton) {

            saveChatHistory();
        }
    }

    // Response Generator
    public String generateResponse(String message) {

        // Time Query
        if (message.contains("time")) {

            LocalTime time = LocalTime.now();

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("hh:mm a");

            return "Current Time is: " + time.format(formatter);
        }

        // Date Query
        else if (message.contains("date")) {

            return "Today's Date is: " + LocalDate.now();
        }

        // Calculator
        else if (message.matches(".*\\d+.*")) {

            try {

                // Addition
                if (message.contains("+")) {

                    String[] parts = message.split("\\+");

                    int a = Integer.parseInt(parts[0].replaceAll("[^0-9]", ""));
                    int b = Integer.parseInt(parts[1].replaceAll("[^0-9]", ""));

                    return "Answer = " + (a + b);
                }

                // Subtraction
                else if (message.contains("-")) {

                    String[] parts = message.split("-");

                    int a = Integer.parseInt(parts[0].replaceAll("[^0-9]", ""));
                    int b = Integer.parseInt(parts[1].replaceAll("[^0-9]", ""));

                    return "Answer = " + (a - b);
                }

                // Multiplication
                else if (message.contains("*")) {

                    String[] parts = message.split("\\*");

                    int a = Integer.parseInt(parts[0].replaceAll("[^0-9]", ""));
                    int b = Integer.parseInt(parts[1].replaceAll("[^0-9]", ""));

                    return "Answer = " + (a * b);
                }

                // Division
                else if (message.contains("/")) {

                    String[] parts = message.split("/");

                    int a = Integer.parseInt(parts[0].replaceAll("[^0-9]", ""));
                    int b = Integer.parseInt(parts[1].replaceAll("[^0-9]", ""));

                    if (b == 0) {
                        return "Cannot divide by zero.";
                    }

                    return "Answer = " + (a / b);
                }

            } catch (Exception ex) {

                return "Invalid mathematical expression.";
            }
        }

        // FAQ Matching
        for (String key : faq.keySet()) {

            if (message.contains(key)) {

                return faq.get(key);
            }
        }

        // Default Response
        return "Sorry, I don't understand your question.";
    }

    // Save Chat History
    public void saveChatHistory() {

        try {

            FileWriter writer = new FileWriter("ChatHistory.txt");

            writer.write(chatArea.getText());

            writer.close();

            JOptionPane.showMessageDialog(this,
                    "Chat Saved Successfully.");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Error Saving Chat.");
        }
    }

    // Main Method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                new AIChatBot();
            }
        });
    }
}