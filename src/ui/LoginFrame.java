package ui;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        setTitle("StockFlow IMS - Login");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Main background panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(245, 245, 245));

        // ==============================
        // TOP SECTION
        // ==============================

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        titlePanel.setBackground(
                new Color(45, 62, 80)
        );

        titlePanel.setBorder(
                new EmptyBorder(
                        25,
                        10,
                        25,
                        10
                )
        );


        JLabel title =
                new JLabel(
                        "STOCKFLOW IMS"
                );

        title.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        title.setForeground(
                Color.WHITE
        );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );


        JLabel subtitle =
                new JLabel(
                        "Inventory Management System"
                );

        subtitle.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        subtitle.setForeground(
                Color.WHITE
        );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        titlePanel.add(title);

        titlePanel.add(
                Box.createVerticalStrut(5)
        );

        titlePanel.add(subtitle);


        mainPanel.add(
                titlePanel,
                BorderLayout.NORTH
        );


        // ==============================
        // FORM SECTION
        // ==============================

        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );

        formPanel.setBackground(
                new Color(245, 245, 245)
        );


        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        10,
                        10,
                        10,
                        10
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // Username Label

        JLabel usernameLabel =
                new JLabel(
                        "Username"
                );

        usernameLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        formPanel.add(
                usernameLabel,
                gbc
        );


        // Username Field

        usernameField =
                new JTextField();

        usernameField.setPreferredSize(
                new Dimension(
                        220,
                        32
                )
        );


        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1;

        formPanel.add(
                usernameField,
                gbc
        );


        // Password Label

        JLabel passwordLabel =
                new JLabel(
                        "Password"
                );

        passwordLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 1;

        formPanel.add(
                passwordLabel,
                gbc
        );


        // Password Field

        passwordField =
                new JPasswordField();

        passwordField.setPreferredSize(
                new Dimension(
                        220,
                        32
                )
        );


        gbc.gridx = 1;
        gbc.gridy = 1;

        formPanel.add(
                passwordField,
                gbc
        );


        // Login Button

        loginButton =
                new JButton(
                        "Login"
                );

        loginButton.setPreferredSize(
                new Dimension(
                        120,
                        35
                )
        );

        loginButton.setFocusPainted(
                false
        );

        loginButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        loginButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );


        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor =
                GridBagConstraints.CENTER;

        formPanel.add(
                loginButton,
                gbc
        );


        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );


        add(
                mainPanel
        );


        // ==============================
        // LOGIN ACTION
        // ==============================

        loginButton.addActionListener(
                e -> login()
        );


        // Pressing Enter in password field
        // will also perform login

        passwordField.addActionListener(
                e -> login()
        );

    }


    // ==============================
    // LOGIN METHOD
    // ==============================

    private void login() {

        String username =
                usernameField
                        .getText()
                        .trim();


        String password =
                String.valueOf(
                        passwordField
                                .getPassword()
                );


        // Validate empty username

        if (username.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your username."
            );

            usernameField.requestFocus();

            return;
        }


        // Validate empty password

        if (password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your password."
            );

            passwordField.requestFocus();

            return;
        }


        // Authenticate user

        UserDAO dao =
                new UserDAO();


        User user =
                dao.login(
                        username,
                        password
                );


        if (user != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome "
                    + user.getFullName()
            );


            dispose();


            new DashboardFrame(
                    user
            ).setVisible(true);


        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );


            passwordField.setText(" ");

            passwordField.requestFocus();

        }

    }

}