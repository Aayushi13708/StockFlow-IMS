package ui;

import dao.ProductDAO;
import model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ReportsPanel extends JPanel {

    private JTable reportTable;
    private DefaultTableModel tableModel;

    private JButton allProductsButton;
    private JButton lowStockButton;
    private JButton outOfStockButton;
    private JButton refreshButton;

    private ProductDAO productDAO;

    public ReportsPanel() {

        productDAO = new ProductDAO();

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

        createTable();

        loadAllProducts();

    }


    // ==========================================
    // TOP PANEL
    // ==========================================

    private void createTopPanel() {

        JPanel topPanel =
                new JPanel(
                        new BorderLayout()
                );


        JLabel heading =
                new JLabel(
                        "Inventory Reports"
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
                BorderLayout.WEST
        );


        JPanel buttonPanel =
                new JPanel();


        allProductsButton =
                new JButton(
                        "All Products"
                );


        lowStockButton =
                new JButton(
                        "Low Stock"
                );


        outOfStockButton =
                new JButton(
                        "Out of Stock"
                );


        refreshButton =
                new JButton(
                        "Refresh"
                );


        buttonPanel.add(
                allProductsButton
        );


        buttonPanel.add(
                lowStockButton
        );


        buttonPanel.add(
                outOfStockButton
        );


        buttonPanel.add(
                refreshButton
        );


        topPanel.add(
                buttonPanel,
                BorderLayout.EAST
        );


        add(
                topPanel,
                BorderLayout.NORTH
        );


        // ==========================================
        // BUTTON ACTIONS
        // ==========================================

        allProductsButton.addActionListener(
                e -> loadAllProducts()
        );


        lowStockButton.addActionListener(
                e -> loadLowStockProducts()
        );


        outOfStockButton.addActionListener(
                e -> loadOutOfStockProducts()
        );


        refreshButton.addActionListener(
                e -> loadAllProducts()
        );

    }


    // ==========================================
    // CREATE TABLE
    // ==========================================

    private void createTable() {

        String[] columns = {

                "Product ID",

                "Product Name",

                "Category",

                "Price",

                "Stock",

                "Status"

        };


        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                );


        reportTable =
                new JTable(
                        tableModel
                );


        reportTable.setRowHeight(
                28
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        reportTable
                );


        add(
                scrollPane,
                BorderLayout.CENTER
        );

    }


    // ==========================================
    // LOAD ALL PRODUCTS
    // ==========================================

    private void loadAllProducts() {

        tableModel.setRowCount(
                0
        );


        ArrayList<Product> products =
                productDAO.getAllProducts();


        for (
                Product product : products
        ) {

            addProductToTable(
                    product
            );

        }

    }


    // ==========================================
    // LOW STOCK PRODUCTS
    // ==========================================

    private void loadLowStockProducts() {

        tableModel.setRowCount(
                0
        );


        ArrayList<Product> products =
                productDAO.getAllProducts();


        for (
                Product product : products
        ) {

            if (
                    product.getQuantity() > 0
                    &&
                    product.getQuantity() < 10
            ) {

                addProductToTable(
                        product
                );

            }

        }

    }


    // ==========================================
    // OUT OF STOCK PRODUCTS
    // ==========================================

    private void loadOutOfStockProducts() {

        tableModel.setRowCount(
                0
        );


        ArrayList<Product> products =
                productDAO.getAllProducts();


        for (
                Product product : products
        ) {

            if (
                    product.getQuantity() == 0
            ) {

                addProductToTable(
                        product
                );

            }

        }

    }


    // ==========================================
    // ADD PRODUCT TO TABLE
    // ==========================================

    private void addProductToTable(
            Product product
    ) {

        String status;


        if (
                product.getQuantity() == 0
        ) {

            status =
                    "OUT OF STOCK";

        }

        else if (
                product.getQuantity() < 10
        ) {

            status =
                    "LOW STOCK";

        }

        else {

            status =
                    "AVAILABLE";

        }


        tableModel.addRow(
                new Object[]{

                        product.getProductId(),

                        product.getProductName(),

                        product.getCategory(),

                        product.getPrice(),

                        product.getQuantity(),

                        status

                }
        );

    }

}
