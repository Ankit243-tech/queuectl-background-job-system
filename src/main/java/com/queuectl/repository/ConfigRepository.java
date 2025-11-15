package com.queuectl.repository;

import com.queuectl.db.Database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ConfigRepository {

    public void set(String name, String value) {
        try (Connection conn = Database.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "REPLACE INTO config(name,value) VALUES(?,?)"
            );
            stmt.setString(1, name);
            stmt.setString(2, value);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String get(String name, String defaultValue) {
        try (Connection conn = Database.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT value FROM config WHERE name=?"
            );
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) return rs.getString("value");
        } catch (Exception ignored) {}

        return defaultValue;
    }
}
