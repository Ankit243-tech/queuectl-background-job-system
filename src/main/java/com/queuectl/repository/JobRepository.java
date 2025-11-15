package com.queuectl.repository;

import com.queuectl.db.Database;
import com.queuectl.models.Job;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobRepository {

    public void save(Job job) {
        try (Connection conn = Database.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO jobs (id, command, state, attempts, max_retries) VALUES (?, ?, ?, ?, ?)"
            );
            stmt.setString(1, job.id);
            stmt.setString(2, job.command);
            stmt.setString(3, job.state);
            stmt.setInt(4, job.attempts);
            stmt.setInt(5, job.maxRetries);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Job> findPending() {
        List<Job> jobs = new ArrayList<>();
        try (Connection conn = Database.getConnection()) {
            ResultSet rs = conn.prepareStatement(
                    "SELECT * FROM jobs WHERE state='pending'"
            ).executeQuery();

            while (rs.next()) {
                jobs.add(new Job(
                        rs.getString("id"),
                        rs.getString("command"),
                        rs.getString("state"),
                        rs.getInt("attempts"),
                        rs.getInt("max_retries")
                ));
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return jobs;
    }

    public void updateState(String id, String state) {
        try (Connection conn = Database.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE jobs SET state=? WHERE id=?"
            );
            stmt.setString(1, state);
            stmt.setString(2, id);
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
