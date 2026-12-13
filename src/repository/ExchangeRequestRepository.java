
package repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.ExchangeRequest;
import util.DBConnection;

public class ExchangeRequestRepository {

    // Add request to database
    public int addRequest(ExchangeRequest request) {

        String sql = "INSERT INTO exchange_requests "
                + "(book_id, requester_student_id, owner_student_id, status) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, request.getBookId());
            ps.setInt(2, request.getRequesterStudentId());
            ps.setInt(3, request.getOwnerStudentId());
            ps.setString(4, request.getStatus());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    // Get all requests
    public List<ExchangeRequest> getAllRequests() {

        List<ExchangeRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM exchange_requests";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new ExchangeRequest(
                        rs.getInt("request_id"),
                        rs.getInt("book_id"),
                        rs.getInt("requester_student_id"),
                        rs.getInt("owner_student_id")
                ));
                list.get(list.size() - 1)
                        .setStatus(rs.getString("status"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Find request by ID
    public ExchangeRequest findById(int requestId) {

        String sql = "SELECT * FROM exchange_requests WHERE request_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, requestId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                ExchangeRequest request = new ExchangeRequest(
                        rs.getInt("request_id"),
                        rs.getInt("book_id"),
                        rs.getInt("requester_student_id"),
                        rs.getInt("owner_student_id")
                );

                request.setStatus(rs.getString("status"));
                return request;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Get requests received by owner
    public List<ExchangeRequest> getRequestsByOwner(int studentId) {

        List<ExchangeRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM exchange_requests WHERE owner_student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ExchangeRequest request = new ExchangeRequest(
                        rs.getInt("request_id"),
                        rs.getInt("book_id"),
                        rs.getInt("requester_student_id"),
                        rs.getInt("owner_student_id")
                );

                request.setStatus(rs.getString("status"));
                list.add(request);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Get requests sent by requester
    public List<ExchangeRequest> getRequestsByRequester(int studentId) {

        List<ExchangeRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM exchange_requests WHERE requester_student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                ExchangeRequest request = new ExchangeRequest(
                        rs.getInt("request_id"),
                        rs.getInt("book_id"),
                        rs.getInt("requester_student_id"),
                        rs.getInt("owner_student_id")
                );

                request.setStatus(rs.getString("status"));
                list.add(request);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Update request status
    public boolean updateStatus(int requestId, String status) {

        String sql = "UPDATE exchange_requests SET status = ? "
                   + "WHERE request_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, requestId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Reject other pending requests for the same book
    public void rejectOtherRequests(int bookId, int acceptedRequestId) {

        String sql = "UPDATE exchange_requests SET status = 'REJECTED' "
                   + "WHERE book_id = ? AND request_id != ? "
                   + "AND status = 'PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, bookId);
            ps.setInt(2, acceptedRequestId);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
