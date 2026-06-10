package dao;

import model.Note;
import util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoteDao {
    public boolean save(Note note) throws SQLException {
        String sql = "INSERT INTO notes(subject, title, description, file_path) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, note.getSubject());
            ps.setString(2, note.getTitle());
            ps.setString(3, note.getDescription());
            ps.setString(4, note.getFilePath());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Note> findAll(String keyword) throws SQLException {
        List<Note> list = new ArrayList<>();
        String sql = "SELECT * FROM notes WHERE subject LIKE ? OR title LIKE ? OR description LIKE ? ORDER BY id DESC";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            String k = "%" + keyword + "%";
            ps.setString(1, k);
            ps.setString(2, k);
            ps.setString(3, k);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Note note = new Note();
                    note.setId(rs.getInt("id"));
                    note.setSubject(rs.getString("subject"));
                    note.setTitle(rs.getString("title"));
                    note.setDescription(rs.getString("description"));
                    note.setFilePath(rs.getString("file_path"));
                    note.setUploadedAt(rs.getTimestamp("uploaded_at").toString());
                    list.add(note);
                }
            }
        }
        return list;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM notes WHERE id=?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
