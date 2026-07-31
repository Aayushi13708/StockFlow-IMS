package dao;

import connection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DashboardDAO {


    // =====================================================
    // TOTAL PRODUCTS
    // =====================================================

    public int getTotalProducts() {

        String query =
                "SELECT COUNT(*) FROM products";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return 0;

    }


    // =====================================================
    // TOTAL CATEGORIES
    // =====================================================

    public int getTotalCategories() {

        String query =
                "SELECT COUNT(DISTINCT category) FROM products";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return 0;

    }


    // =====================================================
    // INVENTORY VALUE
    // =====================================================

    public double getInventoryValue() {

        String query =
                "SELECT SUM(price * stock_quantity) " +
                "FROM products";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                return rs.getDouble(1);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return 0;

    }


    // =====================================================
    // ADD ACTIVITY
    // =====================================================

    public boolean addActivity(
            String activityType,
            String description
    ) {

        String query =
                "INSERT INTO activity_log " +
                "(activity_type, description) " +
                "VALUES (?, ?)";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(
                    1,
                    activityType
            );

            ps.setString(
                    2,
                    description
            );

            int rows =
                    ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }


    // =====================================================
    // GET RECENT ACTIVITIES
    // =====================================================

    public ArrayList<String[]> getRecentActivities() {

        ArrayList<String[]> activities =
                new ArrayList<>();


        String query =
                "SELECT activity_type, description, activity_time " +
                "FROM activity_log " +
                "ORDER BY activity_time DESC " +
                "LIMIT 5";


        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();


            while (rs.next()) {

                String[] activity =
                        new String[3];


                activity[0] =
                        rs.getString(
                                "activity_type"
                        );


                activity[1] =
                        rs.getString(
                                "description"
                        );


                activity[2] =
                        rs.getTimestamp(
                                "activity_time"
                        ).toString();


                activities.add(
                        activity
                );

            }


        } catch (SQLException e) {

            e.printStackTrace();

        }


        return activities;

    }

}