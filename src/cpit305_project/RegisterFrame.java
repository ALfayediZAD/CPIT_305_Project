/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cpit305_project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class RegisterFrame extends JFrame {
    //Important variables for new user registration information
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField confirmPasswordField;
    //Buttons for submit registration and going back to login
    private JButton submitButton;
    private JButton backButton;
    //Labels for the titles
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    //Checkbox to show/hide passwords
    private JCheckBox showPasswordCheck;
    //Reference to LoginFrame to return after registration
    private LoginFrame loginFrame;

    // Constructor with LoginFrame reference to connect frames
    public RegisterFrame(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        setTitle("Email System - Register");
        setSize(500, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);//make the window in the middle
        setResizable(false);//preventing resizing the window
        
        initComponents();// calling a method to initiate
        addEventListeners();// calling a method to add actions
    }

    // Default constructor for standalone testing without LoginFrame
    public RegisterFrame() {
        this(null);
    }

    private void initComponents() {
        // Main Panel with solid blue background
        JPanel mainPanel = new JPanel() {
            @Override
            // method to color the background
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);//improve the quality of drawing
                int w = getWidth();// width of the window
                int h = getHeight();// height of the window
                Color color1 = new Color(67, 97, 238);// blue
                g2d.setPaint(color1);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new GridBagLayout());// helping with arrange the layout in the middle
        
        // White Card Panel inside the main panel
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BorderLayout(0, 20));
        cardPanel.setBackground(Color.WHITE);
        cardPanel.setPreferredSize(new Dimension(420, 580));
        
        // Add shadow effect and border
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10),
            BorderFactory.createCompoundBorder(
                new LineBorder(new Color(200, 200, 200), 1, true),
                new EmptyBorder(30, 40, 30, 40)
            )
        ));

        // Header Panel for the title
        JPanel headerPanel = new JPanel();
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));// arrange elements vertically
        headerPanel.setBackground(Color.WHITE);
        
        // Icon Panel
        JPanel iconPanel = new JPanel();
        iconPanel.setBackground(Color.WHITE);
        JLabel iconLabel = new JLabel("📧");
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 50));
        iconPanel.add(iconLabel);
        
        //Main title
        titleLabel = new JLabel("Register");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(new Color(51, 51, 51));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        //Subtitle
        subtitleLabel = new JLabel("Join Us and Start Sending message");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(120, 120, 120));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Add the created elements to the header panel
        headerPanel.add(iconPanel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        headerPanel.add(subtitleLabel);

        // Form panel layout for new user info
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(10, 0, 10, 0));

        // Username Field layout
        JPanel usernamePanel = createFieldPanel("Username");
        usernameField = new JTextField();
        styleTextField(usernameField);
        usernamePanel.add(usernameField);
        
        // Email Field layout
        JPanel emailPanel = createFieldPanel("Email");
        emailField = new JTextField();
        styleTextField(emailField);
        emailPanel.add(emailField);
        
        // Password Field layout
        JPanel passwordPanel = createFieldPanel("Password");
        passwordField = new JPasswordField();
        stylePasswordField(passwordField);
        passwordPanel.add(passwordField);
        
        // Confirm Password Field layout
        JPanel confirmPanel = createFieldPanel("Confirm Password");
        confirmPasswordField = new JPasswordField();
        stylePasswordField(confirmPasswordField);
        confirmPanel.add(confirmPasswordField);
        
        // Show Password Checkbox
        showPasswordCheck = new JCheckBox("Show Password");
        showPasswordCheck.setFont(new Font("Arial", Font.PLAIN, 12));
        showPasswordCheck.setBackground(Color.WHITE);
        showPasswordCheck.setForeground(new Color(80, 80, 80));
        showPasswordCheck.setFocusPainted(false);
        showPasswordCheck.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Add all fields to form panel
        formPanel.add(usernamePanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(emailPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(passwordPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(confirmPanel);
        formPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        formPanel.add(showPasswordCheck);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(new EmptyBorder(15, 0, 0, 0));

        // Submit Button layout
        submitButton = new JButton("Regiester");
        submitButton.setFont(new Font("Arial", Font.BOLD, 15));
        submitButton.setForeground(Color.WHITE);
        submitButton.setBackground(new Color(76, 175, 80));
        submitButton.setFocusPainted(false);
        submitButton.setBorderPainted(false);
        submitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        submitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        submitButton.setMaximumSize(new Dimension(340, 45));
        submitButton.setPreferredSize(new Dimension(340, 45));
        
        // Add hover effect on the submit button
        submitButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                submitButton.setBackground(new Color(67, 160, 71));// darker color
            }
            @Override
            public void mouseExited(MouseEvent evt) {
                submitButton.setBackground(new Color(76, 175, 80));
            }
        });

        // Back Button layout
        backButton = new JButton("Have an Account? Login");
        backButton.setFont(new Font("Arial", Font.PLAIN, 13));
        backButton.setForeground(new Color(67, 97, 238));
        backButton.setBackground(Color.WHITE);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setContentAreaFilled(false);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Add hover effect on the back button
        backButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                backButton.setForeground(new Color(50, 70, 200));// darker color
            }
            @Override
            public void mouseExited(MouseEvent evt) {
                backButton.setForeground(new Color(67, 97, 238));
            }
        });

        buttonPanel.add(submitButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        buttonPanel.add(backButton);

        // Add all panels to card
        cardPanel.add(headerPanel, BorderLayout.NORTH);
        cardPanel.add(formPanel, BorderLayout.CENTER);
        cardPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Add card to main panel
        mainPanel.add(cardPanel);
        
        add(mainPanel);
    }

    private JPanel createFieldPanel(String labelText) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);
        
        JLabel label = new JLabel(labelText);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(new Color(70, 70, 70));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setBorder(new EmptyBorder(0, 0, 5, 0));
        
        panel.add(label);
        
        return panel;
    }

    private void styleTextField(JTextField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
        field.setMaximumSize(new Dimension(400, 50));
        field.setPreferredSize(new Dimension(400, 50));
        
        // Add focus effect
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(67, 97, 238), 2, true),
                    new EmptyBorder(10, 15, 10, 15)
                ));
            }
            @Override
            public void focusLost(FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(200, 200, 200), 1, true),
                    new EmptyBorder(10, 15, 10, 15)
                ));
            }
        });
    }

    private void stylePasswordField(JPasswordField field) {
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(
            new LineBorder(new Color(200, 200, 200), 1, true),
            new EmptyBorder(10, 15, 10, 15)
        ));
         field.setMaximumSize(new Dimension(400, 50));
        field.setPreferredSize(new Dimension(400, 50));
        
        // Add focus effect
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(67, 97, 238), 2, true),
                    new EmptyBorder(10, 15, 10, 15)
                ));
            }
            @Override
            public void focusLost(FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(200, 200, 200), 1, true),
                    new EmptyBorder(10, 15, 10, 15)
                ));
            }
        });
    }

    // A method to handle Actions
    private void addEventListeners() {
        // Show/Hide Password checkbox action
        showPasswordCheck.addActionListener(e -> {
            if (showPasswordCheck.isSelected()) {
                passwordField.setEchoChar((char) 0);// show password
                confirmPasswordField.setEchoChar((char) 0);// show confirm password
            } else {
                passwordField.setEchoChar('•');// hide password
                confirmPasswordField.setEchoChar('•');// hide confirm password
            }
        });

        // Back Button - Return to LoginFrame
        backButton.addActionListener(e -> {
            returnToLogin();
        });

        // Submit Button - Register new user
        submitButton.addActionListener(e -> {
            handleRegistration();
        });
    }

    // Method to return to LoginFrame
    private void returnToLogin() {
        if (loginFrame != null) {
            loginFrame.showLoginFrame();// show the login frame
            this.dispose();// close register frame
        } else {
            // If no parent LoginFrame, create a new one
            LoginFrame newLoginFrame = new LoginFrame();
            newLoginFrame.setVisible(true);
            this.dispose();
        }
    }

    // Method to handle registration process with validation
    private void handleRegistration() {
        // Get input values from fields
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());

        // Validation: Check if all fields are filled
        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please fill out all the field",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Username length validation (minimum 3 characters)
        if (username.length() < 3) {
            JOptionPane.showMessageDialog(this,
                " Username must be at least 3 characters",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Email validation using regex pattern
        if (!isValidEmail(email)) {
            JOptionPane.showMessageDialog(this,
                "Please enter a valid Email Address",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Password length validation (minimum 6 characters)
        if (password.length() < 6) {
            JOptionPane.showMessageDialog(this,
                "Password must be at least 6 characters",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Password match validation
        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this,
                "Unmatching password",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // TODO: Phase 3 - Add database insertion to save user data
        // For now, show success message
        JOptionPane.showMessageDialog(this,
            "Account Created Successfully!\n" +
            "سيتم حفظ البيانات في قاعدة البيانات في Phase 3\n\n" +
            "Username: " + username + "\n" +
            "Email: " + email,
            "Success",
            JOptionPane.INFORMATION_MESSAGE);

        // Return to login frame after successful registration
        returnToLogin();
    }

    // Method to validate email format using regex
    private boolean isValidEmail(String email) {
        // Simple email validation regex pattern
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    public static void main(String[] args) {
        // Set system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            RegisterFrame frame = new RegisterFrame();
            frame.setVisible(true);
        });
    }
}