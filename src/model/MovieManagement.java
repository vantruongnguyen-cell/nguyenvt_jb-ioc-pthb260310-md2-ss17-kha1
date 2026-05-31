package model;

import java.sql.*;

public class MovieManagement {
    private String url = "jdbc:postgresql://localhost:5432/MovieApp";
    private String user = "postgres";
    private String password = "nguyenrikkei";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public void addMovie(String title, String director, int year) {
        String sql = "call add_movie(?, ?, ?)";
        try (Connection conn = connect(); CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setString(1, title);
            stmt.setString(2, director);
            stmt.setInt(3, year);
            stmt.execute();
            System.out.println("Thêm phim thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }

    public void listMovies() {
        String sql = "SELECT * FROM list_movies()"; // Gọi function trong Postgres
        try (Connection conn = connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- DANH SÁCH PHIM ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Tên: %s | Đạo diễn: %s | Năm: %d\n",
                        rs.getInt("id"), rs.getString("title"),
                        rs.getString("director"), rs.getInt("release_year"));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }

    public void updateMovie(int id, String title, String director, int year) {
        String sql = "call update_movie(?, ?, ?, ?)";
        try (Connection conn = connect(); CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setInt(1, id);
            stmt.setString(2, title);
            stmt.setString(3, director);
            stmt.setInt(4, year);
            stmt.execute();
            System.out.println("Cập nhật thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }

    public void deleteMovie(int id) {
        String sql = "call delete_movie(?)";
        try (Connection conn = connect(); CallableStatement stmt = conn.prepareCall(sql)) {
            stmt.setInt(1, id);
            stmt.execute();
            System.out.println("Xóa phim thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi: " + e.getMessage());
        }
    }
}
