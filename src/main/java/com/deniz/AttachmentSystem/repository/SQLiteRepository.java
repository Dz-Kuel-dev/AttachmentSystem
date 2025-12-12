package com.deniz.AttachmentSystem.repository;

import com.deniz.AttachmentSystem.factory.DBIF;
import com.deniz.AttachmentSystem.model.Message;
import org.springframework.stereotype.Service;

import java.sql.*;


public class SQLiteRepository implements DBIF {

    private Connection conn;

    public SQLiteRepository() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite:chat.db");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("""
        CREATE TABLE IF NOT EXISTS messages (
            id TEXT PRIMARY KEY,
            sender TEXT,
            recipient TEXT,
            content TEXT,
            time TEXT
        )
    """);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void saveMsg(Message msg) {//time als string
        String sql = "INSERT INTO messages(id, sender, recipient, content, time) VALUES(?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, msg.getId());
            stmt.setString(2, msg.getSender());
            stmt.setString(3, msg.getRecipient());
            stmt.setString(4, msg.getContent());
            stmt.setString(5, msg.getTime().toString());
            stmt.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

