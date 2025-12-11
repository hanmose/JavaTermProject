package FinalProject.repository;

import FinalProject.domain.MovieVO;
import FinalProject.domain.ReservationVO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MovieRepository {


    public ArrayList<MovieVO> select(String searchWord, int selectedIndex) {
        ArrayList<MovieVO> list = new ArrayList<>();
        Connection con = JDBCConnector.getConnection();
        String[] columns = {"title", "director", "actor"};
        String sql = "SELECT * FROM movie";
        if (!searchWord.equals("")) {
            sql += " WHERE " + columns[selectedIndex] + " LIKE '%" + searchWord + "%'";
        }
        sql += " ORDER BY movie_id ASC";
        try (PreparedStatement psmt = con.prepareStatement(sql);
             ResultSet rs = psmt.executeQuery()) {
            while (rs.next()) {
                MovieVO vo = new MovieVO();
                vo.setMovieId(rs.getInt("movie_id"));
                vo.setTitle(rs.getString("title"));
                vo.setDirector(rs.getString("director"));
                vo.setActor(rs.getString("actor"));

                vo.setGenre(rs.getString("genre"));
                list.add(vo);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }


    public void insert(MovieVO vo) {
        Connection con = JDBCConnector.getConnection();
        String sql = "INSERT INTO movie VALUES(?, ?, ?, ?, ?)";
        try (PreparedStatement psmt = con.prepareStatement(sql)) {
            psmt.setInt(1, vo.getMovieId());
            psmt.setString(2, vo.getTitle());
            psmt.setString(3, vo.getDirector());
            psmt.setString(4, vo.getActor());
            psmt.setString(5, vo.getGenre());
            psmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void update(MovieVO vo) {
        Connection con = JDBCConnector.getConnection();
        String sql = "UPDATE movie SET title=?, director=?, actor=?, genre=? WHERE movie_id=?";
        try (PreparedStatement psmt = con.prepareStatement(sql)) {
            psmt.setString(1, vo.getTitle());
            psmt.setString(2, vo.getDirector());
            psmt.setString(3, vo.getActor());
            psmt.setString(4, vo.getGenre());
            psmt.setInt(5, vo.getMovieId());
            psmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void delete(int movieId) {
        Connection con = JDBCConnector.getConnection();
        String sql = "DELETE FROM movie WHERE movie_id = ?";
        try (PreparedStatement psmt = con.prepareStatement(sql)) {
            psmt.setInt(1, movieId);
            psmt.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public ArrayList<String> getReservedSeats(int movieId) {
        ArrayList<String> seats = new ArrayList<>();
        Connection con = JDBCConnector.getConnection();
        String sql = "SELECT seat_no FROM reservation WHERE movie_id = ?";
        try (PreparedStatement psmt = con.prepareStatement(sql)) {
            psmt.setInt(1, movieId);
            ResultSet rs = psmt.executeQuery();
            while(rs.next()) seats.add(rs.getString("seat_no"));
        } catch (SQLException e) { e.printStackTrace(); }
        return seats;
    }

    public boolean insertReservation(int movieId, String seatNo, String customerName, String ageGroup, int paidAmount) {
        Connection con = JDBCConnector.getConnection();
        String sql = "INSERT INTO reservation (movie_id, seat_no, customer_name, age_group, paid_amount) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement psmt = con.prepareStatement(sql)) {
            psmt.setInt(1, movieId);
            psmt.setString(2, seatNo);
            psmt.setString(3, customerName);
            psmt.setString(4, ageGroup);
            psmt.setInt(5, paidAmount);
            psmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<ReservationVO> getAllReservations() {
        ArrayList<ReservationVO> list = new ArrayList<>();
        Connection con = JDBCConnector.getConnection();
        String sql = "SELECT r.res_id, m.title, r.seat_no, r.customer_name, r.age_group, r.paid_amount " +
                "FROM reservation r, movie m " +
                "WHERE r.movie_id = m.movie_id " +
                "ORDER BY r.res_id DESC";
        try (PreparedStatement psmt = con.prepareStatement(sql);
             ResultSet rs = psmt.executeQuery()) {
            while (rs.next()) {
                ReservationVO vo = new ReservationVO();
                vo.setResId(rs.getInt("res_id"));
                vo.setMovieTitle(rs.getString("title"));
                vo.setSeatNo(rs.getString("seat_no"));
                vo.setCustomerName(rs.getString("customer_name"));
                vo.setAgeGroup(rs.getString("age_group"));
                vo.setPaidAmount(rs.getInt("paid_amount"));
                list.add(vo);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }
}