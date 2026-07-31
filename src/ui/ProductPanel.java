package ui;

import model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import dao.ProductDAO;
import model.Product;


import java.util.ArrayList;

public class ProductPanel extends JPanel {

    private JTable productTable;
    private DefaultTableModel tableModel;

    private JTextField idField;
    private JTextField nameField;
    private JTextField categoryField;
    private JTextField priceField;
    private JTextField stockField;
    private JTextField searchField;
    private User currentUser;

    private JButton saveButton;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton clearButton;
    private JButton refreshButton;
    private ProductDAO productDAO;
    private JButton searchButton;


    public ProductPanel(User currentUser) {
         this.currentUser = currentUser;

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        productDAO = new ProductDAO();
        createTopPanel();
        createCenterPanel();
        loadProducts();
         applyRolePermissions();
    }

    private void createTopPanel() {

        JPanel topPanel = new JPanel(new BorderLayout());

        JLabel heading = new JLabel("Product Management");
        heading.setFont(new Font("Arial", Font.BOLD, 28));

        topPanel.add(heading, BorderLayout.WEST);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        searchField = new JTextField(15);
        searchButton = new JButton("Search");

        refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadProducts());
        searchButton.addActionListener(e -> searchProducts());

        rightPanel.add(new JLabel("Search"));

       

rightPanel.add(searchField);

rightPanel.add(searchButton);

rightPanel.add(refreshButton);

        topPanel.add(rightPanel, BorderLayout.EAST);

        add(topPanel, BorderLayout.NORTH);

    }

    private void createCenterPanel() {

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 20));

        centerPanel.add(createTablePanel());

        centerPanel.add(createFormPanel());

        add(centerPanel, BorderLayout.CENTER);

    }

    private JPanel createTablePanel() {

        JPanel panel = new JPanel(new BorderLayout());

        String columns[] = {
                "ID",
                "Name",
                "Category",
                "Price",
                "Stock"
        };

        tableModel = new DefaultTableModel(columns, 0);

        productTable = new JTable(tableModel);
        productTable.getSelectionModel().addListSelectionListener(e -> {

    int selectedRow = productTable.getSelectedRow();

    if (selectedRow != -1) {

        idField.setText(
                tableModel.getValueAt(selectedRow, 0).toString()
        );

        nameField.setText(
                tableModel.getValueAt(selectedRow, 1).toString()
        );

        categoryField.setText(
                tableModel.getValueAt(selectedRow, 2).toString()
        );

        priceField.setText(
                tableModel.getValueAt(selectedRow, 3).toString()
        );

        stockField.setText(
                tableModel.getValueAt(selectedRow, 4).toString()
        );

    }

});

        JScrollPane scrollPane = new JScrollPane(productTable);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;

    }

    private JPanel createFormPanel() {

        JPanel panel = new JPanel(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(10, 1, 8, 8));

        idField = new JTextField();

        nameField = new JTextField();

        categoryField = new JTextField();

        priceField = new JTextField();

        stockField = new JTextField();

        form.add(new JLabel("Product ID"));

        form.add(idField);

        form.add(new JLabel("Product Name"));

        form.add(nameField);

        form.add(new JLabel("Category"));

        form.add(categoryField);

        form.add(new JLabel("Price"));

        form.add(priceField);

        form.add(new JLabel("Stock Quantity"));

        form.add(stockField);

        panel.add(form, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        saveButton = new JButton("Save");

        updateButton = new JButton("Update");

        deleteButton = new JButton("Delete");

        clearButton = new JButton("Clear");
        if (isCashier()) {

    saveButton.setEnabled(false);

    updateButton.setEnabled(false);

    deleteButton.setEnabled(false);

}
if (isEmployee()) {

    deleteButton.setEnabled(false);

}
        saveButton.addActionListener(e -> saveProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        clearButton.addActionListener(e -> clearFields());

        buttonPanel.add(saveButton);

        buttonPanel.add(updateButton);

        buttonPanel.add(deleteButton);

        buttonPanel.add(clearButton);

        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;

    }
    private void loadProducts() {

    tableModel.setRowCount(0);

    ArrayList<Product> products = productDAO.getAllProducts();

    for(Product product : products) {

        tableModel.addRow(new Object[] {

                product.getProductId(),
                product.getProductName(),
                product.getCategory(),
                product.getPrice(),
                product.getQuantity()

        });

    }

}
private void saveProduct() {

    try {

        // Get values from fields
        String idText = idField.getText().trim();
        String name = nameField.getText().trim();
        String category = categoryField.getText().trim();
        String priceText = priceField.getText().trim();
        String quantityText = stockField.getText().trim();


        // Check empty fields

        if (idText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Product ID!"
            );

            return;
        }


        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Product Name!"
            );

            return;
        }


        if (category.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Category!"
            );

            return;
        }


        if (priceText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Price!"
            );

            return;
        }


        if (quantityText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Stock Quantity!"
            );

            return;
        }


        // Convert values

        int id =
                Integer.parseInt(idText);

        double price =
                Double.parseDouble(priceText);

        int quantity =
                Integer.parseInt(quantityText);


        // Validate numeric values

        if (id <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Product ID must be greater than 0!"
            );

            return;
        }


        if (price <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Price must be greater than 0!"
            );

            return;
        }


        if (quantity < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Stock Quantity cannot be negative!"
            );

            return;
        }


        // Create Product object

        Product product =
                new Product(
                        id,
                        name,
                        category,
                        price,
                        quantity
                );


        // Add product

        boolean success =
                productDAO.addProduct(
                        product
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Product Added Successfully!"
            );

            loadProducts();

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to Add Product!"
            );

        }


    } catch (
            NumberFormatException e
    ) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter valid numbers for ID, Price and Quantity!"
        );

    }

}
private void clearFields() {

    idField.setText("");

    nameField.setText("");

    categoryField.setText("");

    priceField.setText("");

    stockField.setText("");

}
private void updateProduct() {

    try {

        // Get values

        String idText =
                idField.getText().trim();

        String name =
                nameField.getText().trim();

        String category =
                categoryField.getText().trim();

        String priceText =
                priceField.getText().trim();

        String quantityText =
                stockField.getText().trim();


        // Check empty fields

        if (idText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Product ID!"
            );

            return;
        }


        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Product Name!"
            );

            return;
        }


        if (category.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Category!"
            );

            return;
        }


        if (priceText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Price!"
            );

            return;
        }


        if (quantityText.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter Stock Quantity!"
            );

            return;
        }


        // Convert values

        int id =
                Integer.parseInt(idText);

        double price =
                Double.parseDouble(priceText);

        int quantity =
                Integer.parseInt(quantityText);


        // Validate values

        if (id <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Product ID must be greater than 0!"
            );

            return;
        }


        if (price <= 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Price must be greater than 0!"
            );

            return;
        }


        if (quantity < 0) {

            JOptionPane.showMessageDialog(
                    this,
                    "Stock Quantity cannot be negative!"
            );

            return;
        }


        // Create Product object

        Product product =
                new Product(
                        id,
                        name,
                        category,
                        price,
                        quantity
                );


        // Update product

        boolean success =
                productDAO.updateProduct(
                        product
                );


        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Product Updated Successfully!"
            );

            loadProducts();

            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to Update Product!"
            );

        }


    } catch (
            NumberFormatException e
    ) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter valid numbers for ID, Price and Quantity!"
        );

    }

}
private void deleteProduct() {

    try {

        int id = Integer.parseInt(idField.getText());

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this product?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            boolean success = productDAO.deleteProduct(id);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Product Deleted Successfully!"
                );

                loadProducts();

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to Delete Product!"
                );

            }

        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(
                this,
                "Please enter a valid Product ID!"
        );

    }

}
private void searchProducts() {

    String searchText = searchField.getText().trim().toLowerCase();

    if (searchText.isEmpty()) {

        loadProducts();

        return;
    }

    tableModel.setRowCount(0);

    ArrayList<Product> products = productDAO.getAllProducts();

    for (Product product : products) {

        String productName = product.getProductName().toLowerCase();

        String category = product.getCategory().toLowerCase();

        if (productName.contains(searchText)
                || category.contains(searchText)) {

            tableModel.addRow(new Object[]{

                    product.getProductId(),
                    product.getProductName(),
                    product.getCategory(),
                    product.getPrice(),
                    product.getQuantity()

            });

        }

    }

}
private boolean isAdmin() {

    return currentUser.getRole()
            .equalsIgnoreCase("ADMIN");

}

private boolean isEmployee() {

    return currentUser.getRole()
            .equalsIgnoreCase("EMPLOYEE");

}

private boolean isCashier() {

    return currentUser.getRole()
            .equalsIgnoreCase("CASHIER");

}
private void applyRolePermissions() {

    String role =
            currentUser.getRole();


    // ADMIN
    // Can add, update and delete products

    if (
            role.equalsIgnoreCase("ADMIN")
    ) {

        saveButton.setEnabled(true);

        updateButton.setEnabled(true);

        deleteButton.setEnabled(true);

    }


    // EMPLOYEE
    // Can add and update products
    // Cannot delete products

    else if (
            role.equalsIgnoreCase("EMPLOYEE")
    ) {

        saveButton.setEnabled(true);

        updateButton.setEnabled(true);

        deleteButton.setEnabled(false);

    }


    // CASHIER
    // Can only view products

    else if (
            role.equalsIgnoreCase("CASHIER")
    ) {

        saveButton.setEnabled(false);

        updateButton.setEnabled(false);

        deleteButton.setEnabled(false);

    }

}


}