package ui;

import dao.ProductDAO;
import model.Product;

import javax.swing.*;
import java.awt.*;

public class AddProductFrame extends JFrame {

    JTextField idField;
    JTextField nameField;
    JTextField categoryField;
    JTextField priceField;
    JTextField stockField;

    JButton saveButton;

    public AddProductFrame() {

        setTitle("Add Product");

        setSize(400,400);

        setLocationRelativeTo(null);

        setLayout(new GridLayout(6,2,10,10));

        add(new JLabel("Product ID"));

        idField = new JTextField();

        add(idField);

        add(new JLabel("Product Name"));

        nameField = new JTextField();

        add(nameField);

        add(new JLabel("Category"));

        categoryField = new JTextField();

        add(categoryField);

        add(new JLabel("Price"));

        priceField = new JTextField();

        add(priceField);

        add(new JLabel("Stock"));

        stockField = new JTextField();

        add(stockField);

        saveButton = new JButton("Save Product");

        add(new JLabel());

        add(saveButton);

        saveButton.addActionListener(e -> saveProduct());

        setVisible(true);

    }

    private void saveProduct() {

        try {

            Product p = new Product();

            p.setProductId(Integer.parseInt(idField.getText()));

            p.setProductName(nameField.getText());

            p.setCategory(categoryField.getText());

            p.setPrice(Double.parseDouble(priceField.getText()));

            p.setQuantity(Integer.parseInt(stockField.getText()));

            ProductDAO dao = new ProductDAO();

            if (dao.addProduct(p)) {

                JOptionPane.showMessageDialog(this,
                        "Product Added Successfully!");

                dispose();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Failed to Add Product!");

            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Invalid Input!");

        }

    }

}
