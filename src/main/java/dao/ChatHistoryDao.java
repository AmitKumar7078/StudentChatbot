package dao;

import model.ChatHistory;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ChatHistoryDao {
    public boolean save(ChatHistory chat) throws SQLException {
        String sql = "INSERT INTO chat_history(student_id, message, response) VALUES (?, ?, ?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, chat.getStudentId());
            ps.setString(2, chat.getMessage());
            ps.setString(3, chat.getResponse());
            return ps.executeUpdate() > 0;
        }
    }

    public List<ChatHistory> findByStudent(int studentId) throws SQLException {
        List<ChatHistory> list = new ArrayList<>();
        String sql = "SELECT * FROM chat_history WHERE student_id=? ORDER BY id DESC LIMIT 20";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ChatHistory item = new ChatHistory();
                    item.setId(rs.getInt("id"));
                    item.setStudentId(rs.getInt("student_id"));
                    item.setMessage(rs.getString("message"));
                    item.setResponse(rs.getString("response"));
                    item.setCreatedAt(rs.getTimestamp("created_at").toString());
                    list.add(item);
                }
            }
        }
        return list;
    }
}
