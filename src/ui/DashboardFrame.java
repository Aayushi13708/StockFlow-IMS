package ui;

import dao.DashboardDAO;
import model.User;
import dao.ActivityDAO;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;

public class DashboardFrame extends JFrame {

    private User currentUser;

    private DashboardDAO dashboardDAO;
    private ActivityDAO activityDAO;

    private JPanel navigationPanel;
    private JPanel contentPanel;
    private JPanel dashboardPanel;

    private JPanel cardPanel;
    private JPanel bottomPanel;
private JPanel activityPanel;
private JPanel quickActionsPanel;

    private JPanel totalProductsCard;
    
    private JPanel categoryCard;
    private JPanel inventoryValueCard;

    private JButton dashboardButton;
    private JButton productsButton;
    private JButton reportsButton;
    private JButton userManagementButton;
    private JButton settingsButton;
    private JButton logoutButton;


    public DashboardFrame(User user) {

        this.currentUser = user;

        dashboardDAO = new DashboardDAO();
        activityDAO = new ActivityDAO();

        setTitle("StockFlow IMS - Dashboard");

        setSize(1200, 700);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());


        createHeader();

        createNavigationPanel();

        createContentPanel();

        setVisible(true);

    }


    // =====================================================
    // HEADER
    // =====================================================

    private void createHeader() {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                new Color(
                        45,
                        62,
                        80
                )
        );

        header.setPreferredSize(
                new Dimension(
                        1200,
                        70
                )
        );


        JLabel title =
                new JLabel(
                        "  STOCKFLOW IMS"
                );

        title.setForeground(
                Color.WHITE
        );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );


        JLabel welcome =
                new JLabel(
                        "Welcome, "
                                + currentUser.getFullName()
                                + "   "
                );

        welcome.setForeground(
                Color.WHITE
        );

        welcome.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );


        header.add(
                title,
                BorderLayout.WEST
        );

        header.add(
                welcome,
                BorderLayout.EAST
        );


        add(
                header,
                BorderLayout.NORTH
        );

    }


    // =====================================================
    // NAVIGATION PANEL
    // =====================================================

    private void createNavigationPanel() {

        navigationPanel =
                new JPanel();


        navigationPanel.setLayout(
                new BoxLayout(
                        navigationPanel,
                        BoxLayout.Y_AXIS
                )
        );


        navigationPanel.setPreferredSize(
                new Dimension(
                        210,
                        0
                )
        );


        navigationPanel.setBackground(
                new Color(
                        235,
                        235,
                        235
                )
        );


        navigationPanel.setBorder(
                new EmptyBorder(
                        20,
                        10,
                        20,
                        10
                )
        );


        // ==============================
        // CREATE BUTTONS
        // ==============================

        dashboardButton =
                new JButton(
                        "Dashboard"
                );


        productsButton =
                new JButton(
                        "Products"
                );


        reportsButton =
                new JButton(
                        "Reports"
                );


        userManagementButton =
                new JButton(
                        "User Management"
                );


        settingsButton =
                new JButton(
                        "Settings"
                );


        logoutButton =
                new JButton(
                        "Logout"
                );


        // ==============================
        // STYLE BUTTONS
        // ==============================

        styleButton(
                dashboardButton
        );

        styleButton(
                productsButton
        );

        styleButton(
                reportsButton
        );

        styleButton(
                userManagementButton
        );

        styleButton(
                settingsButton
        );

        styleButton(
                logoutButton
        );


        // ==============================
        // ADD BUTTONS
        // ==============================

        addNavigationButton(
                dashboardButton
        );


        addNavigationButton(
                productsButton
        );


        // Reports: ADMIN + EMPLOYEE

        if (
                isAdmin()
                ||
                isEmployee()
        ) {

            addNavigationButton(
                    reportsButton
            );

        }


        // User Management: ADMIN only

        if (
                isAdmin()
        ) {

            addNavigationButton(
                    userManagementButton
            );

        }


        // Settings: Everyone

        addNavigationButton(
                settingsButton
        );


        // Push Logout to bottom

        navigationPanel.add(
                Box.createVerticalGlue()
        );


        addNavigationButton(
                logoutButton
        );


        // ==============================
        // BUTTON ACTIONS
        // ==============================

        dashboardButton.addActionListener(
                e -> showDashboard()
        );


        productsButton.addActionListener(
                e -> showPanel(
                        new ProductPanel(
                                currentUser
                        )
                )
        );


        reportsButton.addActionListener(
                e -> showPanel(
                        new ReportsPanel()
                )
        );


        userManagementButton.addActionListener(
                e -> showPanel(
                        new UserManagementPanel(
                                currentUser
                        )
                )
        );


        settingsButton.addActionListener(
                e -> showPanel(
                        new SettingsPanel(
                                currentUser
                        )
                )
        );


        logoutButton.addActionListener(
                e -> logout()
        );


        add(
                navigationPanel,
                BorderLayout.WEST
        );

    }


    // =====================================================
    // ADD NAVIGATION BUTTON
    // =====================================================

    private void addNavigationButton(
            JButton button
    ) {

        button.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        navigationPanel.add(
                button
        );


        navigationPanel.add(
                Box.createVerticalStrut(
                        10
                )
        );

    }


    // =====================================================
    // ROLE CHECKING
    // =====================================================

    private boolean isAdmin() {

        return currentUser
                .getRole()
                .equalsIgnoreCase(
                        "ADMIN"
                );

    }


    private boolean isEmployee() {

        return currentUser
                .getRole()
                .equalsIgnoreCase(
                        "EMPLOYEE"
                );

    }


    private boolean isCashier() {

        return currentUser
                .getRole()
                .equalsIgnoreCase(
                        "CASHIER"
                );

    }


    // =====================================================
    // SHOW DASHBOARD
    // =====================================================

    private void showDashboard() {

        contentPanel.removeAll();

        createDashboardHome();

        contentPanel.add(
                dashboardPanel,
                BorderLayout.CENTER
        );

        contentPanel.revalidate();

        contentPanel.repaint();

    }


    // =====================================================
    // LOGOUT
    // =====================================================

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
                ==
                JOptionPane.YES_OPTION
        ) {

            dispose();

            new LoginFrame()
                    .setVisible(
                            true
                    );

        }

    }


    // =====================================================
    // CONTENT PANEL
    // =====================================================

    private void createContentPanel() {

        contentPanel =
                new JPanel(
                        new BorderLayout()
                );


        createDashboardHome();


        contentPanel.add(
                dashboardPanel,
                BorderLayout.CENTER
        );


        add(
                contentPanel,
                BorderLayout.CENTER
        );

    }


    // =====================================================
    // DASHBOARD HOME
    // =====================================================

   private void createDashboardHome() {

    dashboardPanel =
            new JPanel();

    dashboardPanel.setLayout(
            new BorderLayout(
                    15,
                    15
            )
    );

    dashboardPanel.setBorder(
            BorderFactory.createEmptyBorder(
                    20,
                    20,
                    20,
                    20
            )
    );


    // ==============================
    // TOP SECTION
    // ==============================

    JPanel topPanel =
            new JPanel(
                    new BorderLayout(
                            0,
                            15
                    )
            );


    JLabel heading =
            new JLabel(
                    "Dashboard"
            );

    heading.setFont(
            new Font(
                    "Arial",
                    Font.BOLD,
                    28
            )
    );


    topPanel.add(
            heading,
            BorderLayout.NORTH
    );


    createCards();


    topPanel.add(
            cardPanel,
            BorderLayout.CENTER
    );


    dashboardPanel.add(
            topPanel,
            BorderLayout.NORTH
    );


    // ==============================
    // BOTTOM SECTION
    // ==============================

    createBottomSection();


    dashboardPanel.add(
            bottomPanel,
            BorderLayout.CENTER
    );

}


    // =====================================================
    // CREATE CARDS
    // =====================================================

    private void createCards() {

        cardPanel =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                20,
                                0
                        )
                );
                cardPanel.setPreferredSize(
        new Dimension(
                0,
                150
        )
);


        cardPanel.setBackground(
                new Color(
                        250,
                        250,
                        250
                )
        );


        totalProductsCard =
                createCard(
                        "Total Products",
                        String.valueOf(
                                dashboardDAO
                                        .getTotalProducts()
                        )
                );


       


        categoryCard =
                createCard(
                        "Categories",
                        String.valueOf(
                                dashboardDAO
                                        .getTotalCategories()
                        )
                );


        inventoryValueCard =
                createCard(
                        "Inventory Value",
                        "₹ "
                                + dashboardDAO
                                .getInventoryValue()
                );


        cardPanel.add(
                totalProductsCard
        );


       

        cardPanel.add(
                categoryCard
        );


        cardPanel.add(
                inventoryValueCard
        );

    }


    // =====================================================
    // CREATE CARD
    // =====================================================

    private JPanel createCard(
            String title,
            String value
    ) {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );


        panel.setBackground(
                Color.WHITE
        );


        panel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                Color.LIGHT_GRAY
                        ),
                        BorderFactory.createEmptyBorder(
                                15,
                                10,
                                15,
                                10
                        )
                )
        );


        JLabel titleLabel =
                new JLabel(
                        title
                );


        titleLabel.setHorizontalAlignment(
                JLabel.CENTER
        );


        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );


        JLabel valueLabel =
                new JLabel(
                        value
                );


        valueLabel.setHorizontalAlignment(
                JLabel.CENTER
        );


        valueLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );


        panel.add(
                titleLabel,
                BorderLayout.NORTH
        );


        panel.add(
                valueLabel,
                BorderLayout.CENTER
        );


        return panel;

    }


    // =====================================================
    // SHOW PANEL
    // =====================================================

    private void showPanel(
            JPanel panel
    ) {

        contentPanel.removeAll();


        contentPanel.add(
                panel,
                BorderLayout.CENTER
        );


        contentPanel.revalidate();


        contentPanel.repaint();

    }


    // =====================================================
    // STYLE BUTTON
    // =====================================================

    private void styleButton(
            JButton button
    ) {

        button.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );


        button.setFocusPainted(
                false
        );


        button.setBorderPainted(
                false
        );


        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );


        button.setPreferredSize(
                new Dimension(
                        180,
                        42
                )
        );


        button.setBackground(
                new Color(
                        245,
                        245,
                        245
                )
        );


        button.setForeground(
                new Color(
                        50,
                        50,
                        50
                )
        );


        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

    }
    private void createBottomSection() {

    bottomPanel =
            new JPanel(
                    new GridLayout(
                            1,
                            2,
                            20,
                            0
                    )
            );


    createActivityPanel();

    createQuickActionsPanel();


    bottomPanel.add(
            activityPanel
    );


    bottomPanel.add(
            quickActionsPanel
    );

}
private void createActivityPanel() {

    activityPanel =
            new JPanel(
                    new BorderLayout(
                            10,
                            10
                    )
            );


    activityPanel.setBorder(
            BorderFactory.createTitledBorder(
                    "Recent Activity"
            )
    );


    JTextArea activityArea =
            new JTextArea();


    activityArea.setEditable(
            false
    );


    activityArea.setFont(
            new Font(
                    "Arial",
                    Font.PLAIN,
                    14
            )
    );


    ArrayList<String> activities =
            activityDAO.getRecentActivities();


    if (
            activities.isEmpty()
    ) {

        activityArea.setText(
                "No recent activity available."
        );

    } else {

        StringBuilder text =
                new StringBuilder();


        for (
                String activity
                : activities
        ) {

            text.append(
                    "• "
            );

            text.append(
                    activity
            );

            text.append(
                    "\n\n"
            );

        }


        activityArea.setText(
                text.toString()
        );

    }


    JScrollPane scrollPane =
            new JScrollPane(
                    activityArea
            );


    activityPanel.add(
            scrollPane,
            BorderLayout.CENTER
    );

}
private void createQuickActionsPanel() {

    quickActionsPanel =
            new JPanel();


    quickActionsPanel.setLayout(
            new GridLayout(
                    4,
                    1,
                    10,
                    10
            )
    );


    quickActionsPanel.setBorder(
            BorderFactory.createTitledBorder(
                    "Quick Actions"
            )
    );


    JButton addProductButton =
            new JButton(
                    "Add Product"
            );


    JButton viewProductsButton =
            new JButton(
                    "View Products"
            );


    JButton viewReportsButton =
            new JButton(
                    "View Reports"
            );


    JButton manageUsersButton =
            new JButton(
                    "Manage Users"
            );


    styleButton(
            addProductButton
    );

    styleButton(
            viewProductsButton
    );

    styleButton(
            viewReportsButton
    );

    styleButton(
            manageUsersButton
    );


    quickActionsPanel.add(
            addProductButton
    );


    quickActionsPanel.add(
            viewProductsButton
    );


    quickActionsPanel.add(
            viewReportsButton
    );


    quickActionsPanel.add(
            manageUsersButton
    );


    // ==============================
    // BUTTON ACTIONS
    // ==============================

    addProductButton.addActionListener(
            e -> {

                showPanel(
                        new ProductPanel(
                                currentUser
                        )
                );

            }
    );


    viewProductsButton.addActionListener(
            e -> {

                showPanel(
                        new ProductPanel(
                                currentUser
                        )
                );

            }
    );


    viewReportsButton.addActionListener(
            e -> {

                showPanel(
                        new ReportsPanel()
                );

            }
    );


    manageUsersButton.addActionListener(
            e -> {

                if (isAdmin()) {

                    showPanel(
                            new UserManagementPanel(
                                    currentUser
                            )
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            this,
                            "Only Admin can manage users."
                    );

                }

            }
    );

}

}