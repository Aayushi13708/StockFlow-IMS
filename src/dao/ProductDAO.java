package dao;

import connection.DBConnection;
import model.Product;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProductDAO {

    // ==================== ADD PRODUCT ====================

    public boolean addProduct(Product product) {

    String query =
            "INSERT INTO products" +
            "(product_id, product_name, category, price, stock_quantity) " +
            "VALUES (?, ?, ?, ?, ?)";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(
                1,
                product.getProductId()
        );

        ps.setString(
                2,
                product.getProductName()
        );

        ps.setString(
                3,
                product.getCategory()
        );

        ps.setDouble(
                4,
                product.getPrice()
        );

        ps.setInt(
                5,
                product.getQuantity()
        );


        int rowsAffected =
                ps.executeUpdate();


        if (rowsAffected > 0) {

            // =====================================
            // LOG PRODUCT ADDITION
            // =====================================

            ActivityDAO activityDAO =
                    new ActivityDAO();

            activityDAO.addActivity(
                    "PRODUCT ADDED",
                    "Product '" +
                            product.getProductName() +
                            "' was added."
            );

            return true;

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return false;

}
    // ==================== VIEW ALL PRODUCTS ====================

    public void viewProducts() {

        String query = "SELECT * FROM products";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n=================================================================================");
            System.out.printf("%-10s %-20s %-20s %-12s %-10s\n",
                    "ID", "NAME", "CATEGORY", "PRICE", "STOCK");
            System.out.println("=================================================================================");

            while (rs.next()) {

                System.out.printf("%-10d %-20s %-20s %-12.2f %-10d\n",

                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock_quantity"));

            }

            System.out.println("=================================================================================");

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    // ==================== SEARCH PRODUCT ====================

    public void searchProduct(int productId) {

        String query = "SELECT * FROM products WHERE product_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, productId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n========== PRODUCT FOUND ==========");

                System.out.println("Product ID   : " + rs.getInt("product_id"));
                System.out.println("Product Name : " + rs.getString("product_name"));
                System.out.println("Category     : " + rs.getString("category"));
                System.out.println("Price        : " + rs.getDouble("price"));
                System.out.println("Stock        : " + rs.getInt("stock_quantity"));

            } else {

                System.out.println("\n❌ Product Not Found!");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    // ==================== UPDATE PRODUCT ====================

   public boolean updateProduct(Product product) {

    String query =
            "UPDATE products SET " +
            "product_name=?, " +
            "category=?, " +
            "price=?, " +
            "stock_quantity=? " +
            "WHERE product_id=?";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);


        ps.setString(
                1,
                product.getProductName()
        );

        ps.setString(
                2,
                product.getCategory()
        );

        ps.setDouble(
                3,
                product.getPrice()
        );

        ps.setInt(
                4,
                product.getQuantity()
        );

        ps.setInt(
                5,
                product.getProductId()
        );


        int rowsAffected =
                ps.executeUpdate();


        if (rowsAffected > 0) {

            // =====================================
            // LOG PRODUCT UPDATE
            // =====================================

            ActivityDAO activityDAO =
                    new ActivityDAO();

            activityDAO.addActivity(
                    "PRODUCT UPDATED",
                    "Product '" +
                            product.getProductName() +
                            "' was updated."
            );

            return true;

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return false;

}

    // ==================== DELETE PRODUCT ====================

  public boolean deleteProduct(int productId) {

    String query =
            "DELETE FROM products " +
            "WHERE product_id=?";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);

        ps.setInt(
                1,
                productId
        );


        int rowsAffected =
                ps.executeUpdate();


        if (rowsAffected > 0) {

            // =====================================
            // LOG PRODUCT DELETION
            // =====================================

            ActivityDAO activityDAO =
                    new ActivityDAO();

            activityDAO.addActivity(
                    "PRODUCT DELETED",
                    "Product with ID " +
                            productId +
                            " was deleted."
            );

            return true;

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return false;

}
    public void lowStockProducts() {

    String query = "SELECT * FROM products WHERE stock_quantity < 10";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n========= LOW STOCK PRODUCTS =========");

        while (rs.next()) {

            System.out.println("ID : " + rs.getInt("product_id"));
            System.out.println("Name : " + rs.getString("product_name"));
            System.out.println("Stock : " + rs.getInt("stock_quantity"));
            System.out.println("--------------------------------");

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

}
public void totalInventoryValue() {

    String query = "SELECT SUM(price * stock_quantity) AS total FROM products";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\nTotal Inventory Value : ₹" + rs.getDouble("total"));

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

}
public void totalProducts() {

    String query = "SELECT COUNT(*) AS total FROM products";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\nTotal Products : " + rs.getInt("total"));

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

}
public void highestPriceProduct() {

    String query = "SELECT * FROM products ORDER BY price DESC LIMIT 1";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            System.out.println("\n===== HIGHEST PRICE PRODUCT =====");
            System.out.println("ID : " + rs.getInt("product_id"));
            System.out.println("Name : " + rs.getString("product_name"));
            System.out.println("Category : " + rs.getString("category"));
            System.out.println("Price : ₹" + rs.getDouble("price"));
            System.out.println("Stock : " + rs.getInt("stock_quantity"));
        }

    } catch(SQLException e) {

        e.printStackTrace();

    }

}
public void lowestPriceProduct() {

    String query = "SELECT * FROM products ORDER BY price ASC LIMIT 1";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        if(rs.next()) {

            System.out.println("\n===== LOWEST PRICE PRODUCT =====");
            System.out.println("ID : " + rs.getInt("product_id"));
            System.out.println("Name : " + rs.getString("product_name"));
            System.out.println("Category : " + rs.getString("category"));
            System.out.println("Price : ₹" + rs.getDouble("price"));
            System.out.println("Stock : " + rs.getInt("stock_quantity"));
        }

    } catch(SQLException e) {

        e.printStackTrace();

    }

}
public void sortByPrice() {

    String query = "SELECT * FROM products ORDER BY price ASC";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n=========== SORTED BY PRICE ===========");

        while(rs.next()) {

            System.out.printf("%d | %s | ₹%.2f | Stock : %d%n",

                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getDouble("price"),
                    rs.getInt("stock_quantity"));

        }

    } catch(SQLException e) {

        e.printStackTrace();

    }

}
public void sortByName() {

    String query = "SELECT * FROM products ORDER BY product_name";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n=========== SORTED BY NAME ===========");

        while(rs.next()) {

            System.out.printf("%d | %s | %s | ₹%.2f%n",

                    rs.getInt("product_id"),
                    rs.getString("product_name"),
                    rs.getString("category"),
                    rs.getDouble("price"));

        }

    } catch(SQLException e) {

        e.printStackTrace();

    }

}
public void dashboard() {

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps1 = con.prepareStatement(
                "SELECT COUNT(*) FROM products");

        ResultSet rs1 = ps1.executeQuery();

        int totalProducts = 0;

        if(rs1.next())
            totalProducts = rs1.getInt(1);

        PreparedStatement ps2 = con.prepareStatement(
                "SELECT SUM(price*stock_quantity) FROM products");

        ResultSet rs2 = ps2.executeQuery();

        double inventoryValue = 0;

        if(rs2.next())
            inventoryValue = rs2.getDouble(1);

        PreparedStatement ps3 = con.prepareStatement(
                "SELECT COUNT(*) FROM products WHERE stock_quantity<10");

        ResultSet rs3 = ps3.executeQuery();

        int lowStock = 0;

        if(rs3.next())
            lowStock = rs3.getInt(1);

        System.out.println("\n==================================");
        System.out.println(" INVENTORY DASHBOARD");
        System.out.println("==================================");
        System.out.println("Total Products  : " + totalProducts);
        System.out.println("Low Stock Items : " + lowStock);
        System.out.println("Inventory Value : ₹" + inventoryValue);
        System.out.println("==================================");

    } catch(SQLException e) {

        e.printStackTrace();

    }

}
public ArrayList<Product> getAllProducts() {

    ArrayList<Product> productList = new ArrayList<>();

    String query = "SELECT * FROM products";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while(rs.next()) {

            Product product = new Product();

            product.setProductId(rs.getInt("product_id"));
            product.setProductName(rs.getString("product_name"));
            product.setCategory(rs.getString("category"));
            product.setPrice(rs.getDouble("price"));
            product.setQuantity(rs.getInt("stock_quantity"));

            productList.add(product);

        }

    }
    catch(Exception e) {

        e.printStackTrace();

    }

    return productList;

}

}
