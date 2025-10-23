import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;
import javax.swing.*;

/**
 * Password_Generator_App
 * A simple GUI-based password generator using Java Swing.
 * Users can select character types (lowercase, uppercase, numbers, special characters)
 * and specify the password length. The generated password is displayed in a text field.
 */
public class Password_Generator_App extends JFrame {

    // Checkboxes for selecting character types
    private JCheckBox lowerCaseCheckBox;
    private JCheckBox upperCaseCheckBox;
    private JCheckBox numberCheckBox;
    private JCheckBox specialCharacterCheckBox;

    // Spinner to select password length
    private JSpinner lengthSpinner;

    // Field to display generated password
    private JTextField passwordTextField;

    // Button to trigger password generation
    private JButton generateButton;

    // Constructor for initializing the frame
    public Password_Generator_App() {
        setTitle("127.0.0.1 Password Generator"); // Title of the window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 400); // Window size
        setLocationRelativeTo(null); // Center window on screen
        initialize(); // Call to method that builds the UI
    }

    /**
     * Initializes the GUI components and layout.
     */
    private void initialize() {
        // Initialize checkboxes with text labels
        lowerCaseCheckBox = new JCheckBox("Include Lowercase Letters");
        upperCaseCheckBox = new JCheckBox("Include Uppercase Letters");
        numberCheckBox = new JCheckBox("Include Numbers");
        specialCharacterCheckBox = new JCheckBox("Include Special Characters");

        // Apply consistent styles to all checkboxes
        lowerCaseCheckBox.setFocusPainted(false);
        lowerCaseCheckBox.setBorderPainted(false);
        lowerCaseCheckBox.setCursor(new Cursor(Cursor.HAND_CURSOR));

        upperCaseCheckBox.setFocusPainted(false);
        upperCaseCheckBox.setBorderPainted(false);
        upperCaseCheckBox.setCursor(new Cursor(Cursor.HAND_CURSOR));

        numberCheckBox.setFocusPainted(false);
        numberCheckBox.setBorderPainted(false);
        numberCheckBox.setCursor(new Cursor(Cursor.HAND_CURSOR));

        specialCharacterCheckBox.setFocusPainted(false);
        specialCharacterCheckBox.setBorderPainted(false);
        specialCharacterCheckBox.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Spinner to choose password length (min 6, max 20, default 8)
        lengthSpinner = new JSpinner(new SpinnerNumberModel(8, 6, 20, 1));
        lengthSpinner.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Non-editable text field for displaying generated password
        passwordTextField = new JTextField(20);
        passwordTextField.setEditable(false);

        // Button to generate the password
        generateButton = new JButton("Generate Password");
        generateButton.setBackground(Color.BLUE);
        generateButton.setForeground(Color.WHITE);
        generateButton.setFocusPainted(false);
        generateButton.setBorderPainted(false);
        generateButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Add action listener to generate password when clicked
        generateButton.addActionListener((ActionEvent e) -> {
            generatePassword();
        });

        // Main panel using GridLayout
        JPanel mainPanel = new JPanel(new GridLayout(8, 1, 10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        mainPanel.setBackground(Color.white);

        // Add checkboxes to the main panel
        mainPanel.add(lowerCaseCheckBox);
        mainPanel.add(upperCaseCheckBox);
        mainPanel.add(numberCheckBox);
        mainPanel.add(specialCharacterCheckBox);

        // Panel for password length selector
        JPanel lengthPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        lengthPanel.setBackground(Color.white);
        lengthPanel.add(new JLabel("Password Length:"));
        lengthPanel.add(lengthSpinner);
        mainPanel.add(lengthPanel);

        // Panel for the generate button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Color.white);
        buttonPanel.add(generateButton);
        mainPanel.add(buttonPanel);

        // Label and text field to display the generated password
        mainPanel.add(new JLabel("Generated Password:"));
        mainPanel.add(passwordTextField);

        // Set background and add main panel to frame
        getContentPane().setBackground(Color.white);
        add(mainPanel);
    }

    /**
     * Generates a random password based on selected options.
     * @return The generated password as a string.
     */
    private String generatePassword() {
        int passwordLength = (int) lengthSpinner.getValue(); // Get desired length

        StringBuilder password = new StringBuilder();

        // Character sets for each type
        String lowerCaseChars = "abcdefghijklmnopqrstuvwxyz";
        String upperCaseChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String numberChars = "0123456789";
        String specialChars = "!@#$%^&*()-+";

        // Build the character pool based on user selections
        String selectedChars = "";
        if (lowerCaseCheckBox.isSelected()) selectedChars += lowerCaseChars;
        if (upperCaseCheckBox.isSelected()) selectedChars += upperCaseChars;
        if (numberCheckBox.isSelected()) selectedChars += numberChars;
        if (specialCharacterCheckBox.isSelected()) selectedChars += specialChars;

        // Error if no options are selected
        if (selectedChars.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please select at least one character type.",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return null;
        }

        // Generate password by randomly picking characters
        Random random = new Random();
        for (int i = 0; i < passwordLength; i++) {
            int index = random.nextInt(selectedChars.length());
            password.append(selectedChars.charAt(index));
        }

        // Display password in the text field
        passwordTextField.setText(password.toString());
        return password.toString();
    }

    /**
     * Main method — entry point of the application.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Set the look and feel of the UI
                UIManager.setLookAndFeel(UIManager.getInstalledLookAndFeels()[1].getClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Create and show the password generator app
            Password_Generator_App app = new Password_Generator_App();
            app.setVisible(true);
        });
    }
}
