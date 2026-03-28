package com.experiment;

import java.sql.*;

public class Main {

    // Hash function
    public static int getShardId(String userId) {
        return Math.abs(userId.hashCode()) % 3 + 1;
    }

    public static void main(String[] args) {

        try {
            // Connections
            Connection shard1 = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/shard1_master", "postgres", "@Nandan1321");

            Connection shard2 = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/shard2_master", "postgres", "@Nandan1321");

            Connection shard3 = DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/shard3_master", "postgres", "@Nandan1321");

            System.out.println("Connected to all shards!");

            // Insert
            String userId = "user_" + System.currentTimeMillis();
            int shardId = getShardId(userId);

            Connection conn = (shardId == 1) ? shard1 :
                    (shardId == 2) ? shard2 : shard3;

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO users (user_id, username, email) VALUES (?, ?, ?)");

            ps.setString(1, userId);
            ps.setString(2, "Nandan");
            ps.setString(3, "nandan@gmail.com");
            ps.executeUpdate();

            System.out.println("Inserted in shard: " + shardId);

            //READ DATA FROM SAME SHARD
            PreparedStatement read = conn.prepareStatement(
                    "SELECT * FROM users WHERE user_id = ?");
            read.setString(1, userId);

            ResultSet rs = read.executeQuery();

            while (rs.next()) {
                System.out.println("Fetched User:");
                System.out.println("ID: " + rs.getString("user_id"));
                System.out.println("Name: " + rs.getString("username"));
                System.out.println("Email: " + rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}