package ui;

import dao.UserDAO;
import model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class UserManagementPanel extends JPanel {

    private JTable userTable;
    private DefaultTableModel tableModel;

    private JTextField idField;
    private JTextField nameField;
    private JTextField usernameField;
    private JPasswordField passwordField;

    private JComboBox<String> roleComboBox;

    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;

    private UserDAO userDAO;

    private User currentUser;


    public UserManagementPanel(User currentUser) {

        this.currentUser = currentUser;

        userDAO = new UserDAO();

        setLayout(
                new BorderLayout(
                        15,
                        15
                )
        );

        setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        createTopPanel();

        createCenterPanel();

        loadUsers();

    }


    private void createTopPanel() {

        JLabel heading =
                new JLabel(
                        "User Management"
                );

        heading.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        add(
                heading,
                BorderLayout.NORTH
        );

    }


    private void createCenterPanel() {

        JPanel centerPanel =
                new JPanel(
                        new BorderLayout(
                                20,
                                20
                        )
                );


        // ==============================
        // USER TABLE
        // ==============================

        String[] columns = {

                "User ID",

                "Full Name",

                "Username",

                "Role"

        };


        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                );


        userTable =
                new JTable(
                        tableModel
                );


        userTable
                .getSelectionModel()
                .addListSelectionListener(
                        e -> loadSelectedUser()
                );


        JScrollPane scrollPane =
                new JScrollPane(
                        userTable
                );


        centerPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // ==============================
        // FORM
        // ==============================

        JPanel formPanel =
                new JPanel(
                        new GridLayout(
                                6,
                                2,
                                10,
                                10
                        )
                );


        idField =
                new JTextField();

        idField.setEditable(false);


        nameField =
                new JTextField();


        usernameField =
                new JTextField();


        passwordField =
                new JPasswordField();


        roleComboBox =
                new JComboBox<>(
                        new String[]{

                                "ADMIN",

                                "EMPLOYEE",

                                "CASHIER"

                        }
                );


        formPanel.add(
                new JLabel(
                        "User ID"
                )
        );

        formPanel.add(
                idField
        );


        formPanel.add(
                new JLabel(
                        "Full Name"
                )
        );

        formPanel.add(
                nameField
        );


        formPanel.add(
                new JLabel(
                        "Username"
                )
        );

        formPanel.add(
                usernameField
        );


        formPanel.add(
                new JLabel(
                        "Password"
                )
        );

        formPanel.add(
                passwordField
        );


        formPanel.add(
                new JLabel(
                        "Role"
                )
        );

        formPanel.add(
                roleComboBox
        );


        // ==============================
        // BUTTONS
        // ==============================

        addButton =
                new JButton(
                        "Add User"
                );


        updateButton =
                new JButton(
                        "Update User"
                );


        deleteButton =
                new JButton(
                        "Delete User"
                );


        clearButton =
                new JButton(
                        "Clear"
                );


        formPanel.add(
                addButton
        );

        formPanel.add(
                updateButton
        );


        formPanel.add(
                deleteButton
        );

        formPanel.add(
                clearButton
        );


        centerPanel.add(
                formPanel,
                BorderLayout.SOUTH
        );


        add(
                centerPanel,
                BorderLayout.CENTER
        );


        // ==============================
        // BUTTON ACTIONS
        // ==============================

        addButton.addActionListener(
                e -> addUser()
        );


        updateButton.addActionListener(
                e -> updateUser()
        );


        deleteButton.addActionListener(
                e -> deleteUser()
        );


        clearButton.addActionListener(
                e -> clearFields()
        );

    }


    // ==============================
    // LOAD USERS
    // ==============================

    private void loadUsers() {

        tableModel.setRowCount(0);


        ArrayList<User> users =
                userDAO.getAllUsers();


        for (
                User user : users
        ) {

            tableModel.addRow(
                    new Object[]{

                            user.getUserId(),

                            user.getFullName(),

                            user.getUsername(),

                            user.getRole()

                    }
            );

        }

    }


    // ==============================
    // SELECT USER
    // ==============================

    private void loadSelectedUser() {

        int selectedRow =
                userTable.getSelectedRow();


        if (
                selectedRow == -1
        ) {

            return;

        }


        idField.setText(
                tableModel
                        .getValueAt(
                                selectedRow,
                                0
                        )
                        .toString()
        );


        nameField.setText(
                tableModel
                        .getValueAt(
                                selectedRow,
                                1
                        )
                        .toString()
        );


        usernameField.setText(
                tableModel
                        .getValueAt(
                                selectedRow,
                                2
                        )
                        .toString()
        );


        roleComboBox.setSelectedItem(
                tableModel
                        .getValueAt(
                                selectedRow,
                                3
                        )
                        .toString()
        );


        // Password is intentionally
        // left empty when selecting
        // an existing user.

        passwordField.setText("");

    }


    // ==============================
    // ADD USER
    // ==============================

    private void addUser() {

    String fullName =
            nameField.getText().trim();

    String username =
            usernameField.getText().trim();

    String password =
            String.valueOf(
                    passwordField.getPassword()
            );

    String role =
            roleComboBox
                    .getSelectedItem()
                    .toString();


    // Validate Full Name

    if (fullName.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter Full Name."
        );

        return;
    }


    // Validate Username

    if (username.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter Username."
        );

        return;
    }


    // Validate Password

    if (password.isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter Password."
        );

        return;
    }


    // Validate Password Length

    if (password.length() < 4) {

        JOptionPane.showMessageDialog(
                this,
                "Password must contain at least 4 characters."
        );

        return;
    }


    // Create User object

    User user =
            new User();

    user.setFullName(
            fullName
    );

    user.setUsername(
            username
    );

    user.setPassword(
            password
    );

    user.setRole(
            role
    );


    // Add user to database

    boolean success =
            userDAO.addUser(
                    user
            );


    if (success) {

        JOptionPane.showMessageDialog(
                this,
                "User Added Successfully!"
        );

        loadUsers();

        clearFields();

    } else {

        JOptionPane.showMessageDialog(
                this,
                "Failed to Add User.\n"
                + "Username may already exist."
        );

    }

}


    // ==============================
    // UPDATE USER
    // ==============================

   private void updateUser() {

    // Check if a user is selected

    if (idField.getText().trim().isEmpty()) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a user first."
        );

        return;
    }


    try {

        int userId =
                Integer.parseInt(
                        idField
                                .getText()
                                .trim()
                );


        String fullName =
                nameField
                        .getText()
                        .trim();


        String username =
                usernameField
                        .getText()
                        .trim();


        String password =
                String.valueOf(
                        passwordField
                                .getPassword()
                );


        String role =
                roleComboBox
                        .getSelectedItem()
                        .toString();


        // Validate Full Name

        if (fullName.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Full Name."
            );

            return;
        }


        // Validate Username

        if (username.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Username."
            );

            return;
        }


        // Validate new password only
        // if user entered one

        if (
                !password.isEmpty()
                &&
                password.length() < 4
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Password must contain at least 4 characters."
            );

            return;
        }


        // Create User object

        User user =
                new User();


        user.setUserId(
                userId
        );


        user.setFullName(
                fullName
        );


        user.setUsername(
                username
        );


        user.setPassword(
                password
        );


        user.setRole(
                role
        );


        // Update user

        boolean success =
                userDAO.updateUser(
                        user
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "User Updated Successfully!"
            );

            loadUsers();

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to Update User.\n"
                    + "Username may already exist."
            );

        }

    } catch (
            NumberFormatException e
    ) {

        JOptionPane.showMessageDialog(
                this,
                "Invalid User ID."
        );

    }

}

    // ==============================
    // DELETE USER
    // ==============================

    private void deleteUser() {

        if (
                idField
                        .getText()
                        .isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a user first."
            );

            return;

        }


        int userId =
                Integer.parseInt(
                        idField
                                .getText()
                );


        // Prevent admin from
        // deleting their own account.

        if (
                userId
                == currentUser.getUserId()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "You cannot delete your own account."
            );

            return;

        }


        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this user?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (
                choice
                == JOptionPane.YES_OPTION
        ) {

            boolean success =
                    userDAO.deleteUser(
                            userId
                    );


            if (
                    success
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "User Deleted Successfully!"
                );


                loadUsers();

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to Delete User!"
                );

            }

        }

    }


    // ==============================
    // CLEAR FIELDS
    // ==============================

    private void clearFields() {

        idField.setText("");

        nameField.setText("");

        usernameField.setText("");

        passwordField.setText("");

        roleComboBox.setSelectedIndex(
                0
        );

        userTable.clearSelection();

    }

}
