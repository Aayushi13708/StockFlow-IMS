package dao;

import connection.DBConnection;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class UserDAO {

    // =====================================================
    // LOGIN
    // =====================================================

    public User login(String username, String password) {

        String query =
                "SELECT * FROM users WHERE username=? AND password=?";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, username);

            ps.setString(2, password);

            ResultSet rs =
                    ps.executeQuery();

            if (rs.next()) {

                User user =
                        new User();

                user.setUserId(
                        rs.getInt("user_id")
                );

                user.setFullName(
                        rs.getString("full_name")
                );

                user.setUsername(
                        rs.getString("username")
                );

                user.setPassword(
                        rs.getString("password")
                );

                user.setRole(
                        rs.getString("role")
                );

                return user;

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }


    // =====================================================
    // GET ALL USERS
    // =====================================================

    public ArrayList<User> getAllUsers() {

        ArrayList<User> users =
                new ArrayList<>();

        String query =
                "SELECT * FROM users";

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            while (rs.next()) {

                User user =
                        new User();

                user.setUserId(
                        rs.getInt("user_id")
                );

                user.setFullName(
                        rs.getString("full_name")
                );

                user.setUsername(
                        rs.getString("username")
                );

                user.setPassword(
                        rs.getString("password")
                );

                user.setRole(
                        rs.getString("role")
                );

                users.add(user);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return users;

    }


    // =====================================================
    // ADD USER
    // =====================================================

   public boolean addUser(User user) {

    String query =
            "INSERT INTO users " +
            "(full_name, username, password, role) " +
            "VALUES (?, ?, ?, ?)";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);


        ps.setString(
                1,
                user.getFullName()
        );

        ps.setString(
                2,
                user.getUsername()
        );

        ps.setString(
                3,
                user.getPassword()
        );

        ps.setString(
                4,
                user.getRole()
        );


        int rows =
                ps.executeUpdate();


        if (rows > 0) {

            // =====================================
            // LOG USER ADDITION
            // =====================================

            ActivityDAO activityDAO =
                    new ActivityDAO();

            activityDAO.addActivity(
                    "USER ADDED",
                    "User '" +
                            user.getUsername() +
                            "' was added with role " +
                            user.getRole()
            );

            return true;

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return false;

}

    // =====================================================
    // UPDATE USER
    // =====================================================

   public boolean updateUser(User user) {

    String query;

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps;


        // ==========================================
        // PASSWORD NOT CHANGED
        // ==========================================

        if (
                user.getPassword() == null
                || user.getPassword().isEmpty()
        ) {

            query =
                    "UPDATE users SET " +
                    "full_name=?, " +
                    "username=?, " +
                    "role=? " +
                    "WHERE user_id=?";


            ps =
                    con.prepareStatement(query);


            ps.setString(
                    1,
                    user.getFullName()
            );

            ps.setString(
                    2,
                    user.getUsername()
            );

            ps.setString(
                    3,
                    user.getRole()
            );

            ps.setInt(
                    4,
                    user.getUserId()
            );

        }


        // ==========================================
        // PASSWORD CHANGED
        // ==========================================

        else {

            query =
                    "UPDATE users SET " +
                    "full_name=?, " +
                    "username=?, " +
                    "password=?, " +
                    "role=? " +
                    "WHERE user_id=?";


            ps =
                    con.prepareStatement(query);


            ps.setString(
                    1,
                    user.getFullName()
            );

            ps.setString(
                    2,
                    user.getUsername()
            );

            ps.setString(
                    3,
                    user.getPassword()
            );

            ps.setString(
                    4,
                    user.getRole()
            );

            ps.setInt(
                    5,
                    user.getUserId()
            );

        }


        int rows =
                ps.executeUpdate();


        if (rows > 0) {

            // =====================================
            // LOG USER UPDATE
            // =====================================

            ActivityDAO activityDAO =
                    new ActivityDAO();

            activityDAO.addActivity(
                    "USER UPDATED",
                    "User '" +
                            user.getUsername() +
                            "' was updated."
            );

            return true;

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return false;

}


    // =====================================================
    // DELETE USER
    // =====================================================

    public boolean deleteUser(int userId) {

    String query =
            "DELETE FROM users " +
            "WHERE user_id=?";

    try {

        Connection con =
                DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(query);


        ps.setInt(
                1,
                userId
        );


        int rows =
                ps.executeUpdate();


        if (rows > 0) {

            // =====================================
            // LOG USER DELETION
            // =====================================

            ActivityDAO activityDAO =
                    new ActivityDAO();

            activityDAO.addActivity(
                    "USER DELETED",
                    "User with ID " +
                            userId +
                            " was deleted."
            );

            return true;

        }

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return false;

}
}