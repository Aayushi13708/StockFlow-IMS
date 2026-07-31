package ui;

import model.User;

import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JPanel {

    private User currentUser;

    private JLabel nameValue;
    private JLabel usernameValue;
    private JLabel roleValue;

    private JButton logoutButton;

    public SettingsPanel(User currentUser) {

        this.currentUser = currentUser;

        setLayout(new BorderLayout());

        setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        40,
                        30,
                        40
                )
        );

        createSettingsPanel();

    }

    private void createSettingsPanel() {

        JLabel heading =
                new JLabel("Settings");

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


        JPanel detailsPanel =
                new JPanel(
                        new GridLayout(
                                3,
                                2,
                                15,
                                15
                        )
                );

        detailsPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        40,
                        0,
                        20,
                        0
                )
        );


        JLabel nameLabel =
                new JLabel("Full Name");

        nameValue =
                new JLabel(
                        currentUser.getFullName()
                );


        JLabel usernameLabel =
                new JLabel("Username");

        usernameValue =
                new JLabel(
                        currentUser.getUsername()
                );


        JLabel roleLabel =
                new JLabel("Role");

        roleValue =
                new JLabel(
                        currentUser.getRole()
                );


        nameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        usernameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        roleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );


        detailsPanel.add(
                nameLabel
        );

        detailsPanel.add(
                nameValue
        );


        detailsPanel.add(
                usernameLabel
        );

        detailsPanel.add(
                usernameValue
        );


        detailsPanel.add(
                roleLabel
        );

        detailsPanel.add(
                roleValue
        );


        add(
                detailsPanel,
                BorderLayout.CENTER
        );


        // Logout Button

        logoutButton =
                new JButton(
                        "Logout"
                );

        logoutButton.setFocusPainted(
                false
        );

        logoutButton.setPreferredSize(
                new Dimension(
                        120,
                        40
                )
        );


        logoutButton.addActionListener(
                e -> logout()
        );


        JPanel buttonPanel =
                new JPanel();

        buttonPanel.add(
                logoutButton
        );


        add(
                buttonPanel,
                BorderLayout.SOUTH
        );

    }


    private void logout() {

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to logout?",
                        "Confirm Logout",
                        JOptionPane.YES_NO_OPTION
                );


        if (
                choice
                == JOptionPane.YES_OPTION
        ) {

            Window window =
                    SwingUtilities
                            .getWindowAncestor(
                                    this
                            );

            if (
                    window != null
            ) {

                window.dispose();

            }


            new LoginFrame()
                    .setVisible(true);

        }

    }

}