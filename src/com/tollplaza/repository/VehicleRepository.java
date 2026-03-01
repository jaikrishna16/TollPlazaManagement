package com.tollplaza.repository;

import com.tollplaza.main.DBConnection;

import java.sql.*;
import java.time.Duration;
import java.time.LocalDateTime;

public class VehicleRepository {

    public static void addVehicle(String vehicleNo,
                                  String vehicleType,
                                  LocalDateTime time) {

        String checkSql = "SELECT * FROM vehicles WHERE vehicle_no=?";
        String insertSql = "INSERT INTO vehicles (vehicle_no,vehicle_type,last_crossed) VALUES (?,?,?)";
        String updateSql = "UPDATE vehicles SET last_crossed=? WHERE vehicle_no=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {

            checkStmt.setString(1, vehicleNo);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {

                LocalDateTime previous =
                        rs.getTimestamp("last_crossed").toLocalDateTime();

                Duration duration = Duration.between(previous, time);

                if (duration.toHours() < 24) {
                    System.out.println("Vehicle crossed within 24 hours → 50% Fee");
                } else {
                    System.out.println("Vehicle crossed after 24 hours");
                }

                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setTimestamp(1, Timestamp.valueOf(time));
                updateStmt.setString(2, vehicleNo);
                updateStmt.executeUpdate();

            } else {

                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                insertStmt.setString(1, vehicleNo);
                insertStmt.setString(2, vehicleType);
                insertStmt.setTimestamp(3, Timestamp.valueOf(time));
                insertStmt.executeUpdate();

                System.out.println("Vehicle Added Successfully");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void blackListVehicle(String vehicleNo,
                                        String vehicleType,
                                        LocalDateTime time) {

        String sql = "INSERT INTO blacklist (vehicle_no,vehicle_type,time) VALUES (?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, vehicleNo);
            pstmt.setString(2, vehicleType);
            pstmt.setTimestamp(3, Timestamp.valueOf(time));

            pstmt.executeUpdate();

            System.out.println("Blacklisted Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static int feeChart(String vehicleType) {

        String sql = "SELECT amount FROM fees WHERE vehicle_type=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, vehicleType);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("amount");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0; // if not found
    }
    public static boolean vehicleCrossedToday(String vehicleNo,
                                              LocalDateTime currentTime) {

        String sql = "SELECT last_crossed FROM vehicles WHERE vehicle_no=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, vehicleNo);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                LocalDateTime previousTime =
                        rs.getTimestamp("last_crossed").toLocalDateTime();

                Duration duration = Duration.between(previousTime, currentTime);

                return duration.toHours() < 24;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    public static void deleteOldRecords() {

        String sql = "DELETE FROM vehicles WHERE last_crossed < NOW() - INTERVAL 30 DAY";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            int rowsDeleted = pstmt.executeUpdate();

            System.out.println("Number of records deleted: " + rowsDeleted);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}