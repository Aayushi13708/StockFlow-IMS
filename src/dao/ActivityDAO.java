package dao;

import connection.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ActivityDAO {

    // ==========================================
    // ADD ACTIVITY
    // ==========================================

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

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }


    // ==========================================
    // GET RECENT ACTIVITIES
    // ==========================================

    public ArrayList<String> getRecentActivities() {

        ArrayList<String> activities =
                new ArrayList<>();


        String query =
                "SELECT activity_type, description, activity_time " +
                "FROM activity_log " +
                "ORDER BY activity_time DESC " +
                "LIMIT 10";


        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();


            while (
                    rs.next()
            ) {

                String activity =
                        rs.getString(
                                "activity_type"
                        )
                        + " - "
                        + rs.getString(
                                "description"
                        )
                        + " ("
                        + rs.getTimestamp(
                                "activity_time"
                        )
                        + ")";


                activities.add(
                        activity
                );

            }

        } catch (Exception e) {

            e.printStackTrace();

        }


        return activities;

    }

}
