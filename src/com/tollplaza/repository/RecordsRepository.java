package com.tollplaza.repository;

import com.tollplaza.main.DBConnection;

import java.sql.*;
import java.time.LocalDate;

public class RecordsRepository {

    public static void addRecord(LocalDate date, int fees) {

        String checkSql = "SELECT * FROM records WHERE date=?";
        String insertSql = "INSERT INTO records (date,amount_collected,vehicles_crossed,blacklisted) VALUES (?,?,?,?)";
        String updateSql = "UPDATE records SET amount_collected=?,vehicles_crossed=? WHERE date=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {

            checkStmt.setDate(1, Date.valueOf(date));
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {

                int newAmount = rs.getInt("amount_collected") + fees;
                int newVehicles = rs.getInt("vehicles_crossed") + 1;

                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, newAmount);
                updateStmt.setInt(2, newVehicles);
                updateStmt.setDate(3, Date.valueOf(date));
                updateStmt.executeUpdate();

            } else {

                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                insertStmt.setDate(1, Date.valueOf(date));
                insertStmt.setInt(2, fees);
                insertStmt.setInt(3, 1);
                insertStmt.setInt(4, 0);
                insertStmt.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void getRecords() {

        String sql = "SELECT * FROM records";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {

                System.out.println(
                        "Date: " + rs.getDate("date") +
                                ", Amount Collected: " + rs.getInt("amount_collected") +
                                ", Vehicles Crossed: " + rs.getInt("vehicles_crossed") +
                                ", Blacklisted: " + rs.getInt("blacklisted")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void getRecord(LocalDate date) {

        String sql = "SELECT * FROM records WHERE date=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDate(1, Date.valueOf(date));

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Date: " + rs.getDate("date") +
                                ", Amount Collected: " + rs.getInt("amount_collected") +
                                ", Vehicles Crossed: " + rs.getInt("vehicles_crossed") +
                                ", Blacklisted: " + rs.getInt("blacklisted")
                );

            } else {
                System.out.println("Record Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void addBlackListedRecord(LocalDate date) {

        String checkSql = "SELECT * FROM records WHERE date=?";
        String updateSql = "UPDATE records SET blacklisted=? WHERE date=?";
        String insertSql = "INSERT INTO records (date,amount_collected,vehicles_crossed,blacklisted) VALUES (?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {

            checkStmt.setDate(1, Date.valueOf(date));
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {

                int newBlacklisted = rs.getInt("blacklisted") + 1;

                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, newBlacklisted);
                updateStmt.setDate(2, Date.valueOf(date));
                updateStmt.executeUpdate();

            } else {

                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                insertStmt.setDate(1, Date.valueOf(date));
                insertStmt.setInt(2, 0);
                insertStmt.setInt(3, 0);
                insertStmt.setInt(4, 1);
                insertStmt.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}