package cpit305_project;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.*;

public class LoginFrame extends JFrame {
    //improtant variables for users information
    private JTextField usernameField;
    private JPasswordField passwordField;
    //buttons for login and regisgter 
    private JButton loginButton;
    private JButton registerButton;
    //labels for the titles
    private JLabel titleLabel;
    private JLabel subtitleLabel;
    private JCheckBox showPasswordCheck;
    
    //First constuctor : main window layout 
    public LoginFrame() {
        setTitle("Email System - Login");
        setSize(500, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);//make the window in the middle 
        setResizable(false); //preventing resizing the window

        initComponents();// calling a method to intiate 
        addEventListeners();
    }

    private void initComponents() {
        // Main Panel with solid blue background
        JPanel mainPanel = new JPanel() {
            @Override
            // method to color the background
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);//improve the quality og drawing
                int w = getWidth(); // width of the window 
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
        cardPanel.setPreferredSize(new Dimension(420, 480));
        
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
        titleLabel = new JLabel("Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 26));
        titleLabel.setForeground(new Color(51, 51, 51));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        //Subtitle
        subtitleLabel = new JLabel("Welecome Back! Login to continue");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitleLabel.setForeground(new Color(120, 120, 120));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Add the created elements to the header panel
        headerPanel.add(iconPanel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        headerPanel.add(titleLabel);
        headerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        headerPanel.add(subtitleLabel);

        // Form panel layout for user info 
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(new EmptyBorder(10, 0, 10, 0));

        // Username Field layout
        JPanel usernamePanel = createFieldPanel("Username");
        usernameField = new JTextField();
        styleTextField(usernameField);
        usernamePanel.add(usernameField);
       
       
        // Password Field layout
        JPanel passwordPanel = createFieldPanel("Password");
        passwordField = new JPasswordField();
        stylePasswordField(passwordField);
        passwordPanel.add(passwordField);
        
        // Show Password Checkbox
      JPanel checkPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 5));
       checkPanel.setBackground(Color.WHITE);
        showPasswordCheck = new JCheckBox("Show password");
        showPasswordCheck.setFont(new Font("Arial", Font.PLAIN, 12));
        showPasswordCheck.setBackground(Color.WHITE);
        showPasswordCheck.setForeground(new Color(80, 80, 80));
        showPasswordCheck.setFocusPainted(false);
        checkPanel.add(showPasswordCheck);

        // Add all fields to form panel
       formPanel.add(usernamePanel);
       formPanel.add(passwordPanel);
      
       formPanel.add(checkPanel);
       formPanel.add(Box.createRigidArea(new Dimension(0, 4)));  // <- THIS LINE IS THE FIX
        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(new EmptyBorder(15, 0, 0, 0));

        // Login Button layout
        loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setForeground(Color.WHITE);
        loginButton.setBackground(new Color(67, 97, 238));
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(340, 45));
        loginButton.setPreferredSize(new Dimension(340, 45));
        
        // Add hover effect on the login button
        loginButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                loginButton.setBackground(new Color(50, 70, 200));
            }
            @Override
            public void mouseExited(MouseEvent evt) {
                loginButton.setBackground(new Color(67, 97, 238));
            }
        });

        // Register Button layout
        registerButton = new JButton("Don't have an account? Register now");
        registerButton.setFont(new Font("Arial", Font.PLAIN, 13));
        registerButton.setForeground(new Color(76, 175, 80));
        registerButton.setBackground(Color.WHITE);
        registerButton.setFocusPainted(false);
        registerButton.setBorderPainted(false);
        registerButton.setContentAreaFilled(false);
        registerButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        registerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Add hover effect on the register button
        registerButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent evt) {
                registerButton.setForeground(new Color(67, 160, 71));// darker color
            }
            @Override
            public void mouseExited(MouseEvent evt) {
                registerButton.setForeground(new Color(76, 175, 80));
            }
        });

        buttonPanel.add(loginButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        buttonPanel.add(registerButton);
  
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
        field.setMaximumSize(new Dimension(340, 42));
        field.setPreferredSize(new Dimension(340, 42));
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Add focus effect
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(67, 97, 238), 2, true),
                    new EmptyBorder(10, 15, 10, 15)
                ));
            }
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
      field.setMaximumSize(new Dimension(340, 42));
        field.setPreferredSize(new Dimension(340, 42));
        field.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Add focus effect
        field.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(67, 97, 238), 2, true),
                    new EmptyBorder(10, 15, 10, 15)
                ));
            }
            public void focusLost(FocusEvent evt) {
                field.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(new Color(200, 200, 200), 1, true),
                    new EmptyBorder(10, 15, 10, 15)
                ));
            }
        });
    }
    // A method to handle Action
    private void addEventListeners() {
         // Open register frame
        registerButton.addActionListener(e -> {
        RegisterFrame registerFrame = new RegisterFrame(this);
        registerFrame.setVisible(true);
        this.setVisible(false); // Hide LoginFrame
    });

        // Login Button - Placeholder for Phase 3
        loginButton.addActionListener(e -> {
            handleLogin();
        });

        // Enter key on password field
        passwordField.addActionListener(e -> {
            handleLogin();
        });
    }



    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        // Validation
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Please enter username and password",
                "Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
       
    }

    // Method to be called from RegisterFrame after successful registration
    public void showLoginFrame() {
       this.setVisible(true);
    usernameField.setText("");
    passwordField.setText("");
    }

  public static void main(String[] args) {
    // Set system look and feel
    try {
        UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
    } catch (Exception e) {
        e.printStackTrace();
    }
    
    SwingUtilities.invokeLater(() -> {
        LoginFrame frame = new LoginFrame();
        frame.setVisible(true);
    });
}
}