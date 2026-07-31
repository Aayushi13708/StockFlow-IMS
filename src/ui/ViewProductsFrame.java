package ui;

import connection.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewProductsFrame extends JFrame {

    JTable table;

    DefaultTableModel model;

    public ViewProductsFrame() {

        setTitle("View Products");

        setSize(700,400);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        model = new DefaultTableModel();

        model.addColumn("Product ID");
        model.addColumn("Product Name");
        model.addColumn("Category");
        model.addColumn("Price");
        model.addColumn("Stock");

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        loadProducts();

        setVisible(true);

    }

    private void loadProducts() {

        try {

            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while(rs.next()){

                model.addRow(new Object[]{

                        rs.getInt("product_id"),

                        rs.getString("product_name"),

                        rs.getString("category"),

                        rs.getDouble("price"),

                        rs.getInt("stock_quantity")

                });

            }

        } catch(Exception e){

            JOptionPane.showMessageDialog(this,e.getMessage());

        }

    }

}
