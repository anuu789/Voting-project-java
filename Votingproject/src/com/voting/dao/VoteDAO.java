package com.voting.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.List;
import com.voting.model.Candidate;

public class VoteDAO {
	private final String url = "jdbc:mysql://localhost:3306/project1";
	private final String user = "root";
	private final String pass = "Anuu@789";

	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, user, pass);
	}
	
    public boolean hasVoted(int voterId) {
        String sql = "SELECT * FROM votes WHERE voter_id = ?";
        try (Connection conn=getConnection();
        		PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, voterId);
            ResultSet rs = ps.executeQuery();
            return rs.next();  // If there's a record, they've voted
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean recordVote(int voterId, int candidateId) {
        String sql = "INSERT INTO votes (voter_id, candidate_id) VALUES (?, ?)";
        try (Connection conn=getConnection();
        		PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, voterId);
            ps.setInt(2, candidateId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

public boolean castVote(int voterId, int candidateId) {
    String checkQuery = "SELECT * FROM votes WHERE voter_id = ?";
    String insertVote = "INSERT INTO votes (voter_id, candidate_id) VALUES (?, ?)";
    String updateCandidate = "UPDATE candidates SET vote_count = vote_count + 1 WHERE id = ?";

    try (Connection conn = getConnection();
         PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {

        checkStmt.setInt(1, voterId);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            return false; // already voted
        }

        // Begin transaction
        conn.setAutoCommit(false);

        try (PreparedStatement insertStmt = conn.prepareStatement(insertVote);
             PreparedStatement updateStmt = conn.prepareStatement(updateCandidate)) {

            insertStmt.setInt(1, voterId);
            insertStmt.setInt(2, candidateId);
            insertStmt.executeUpdate();

            updateStmt.setInt(1, candidateId);
            updateStmt.executeUpdate();

            conn.commit();
            return true;
        } catch (SQLException e) {
            conn.rollback(); // rollback if anything fails
            e.printStackTrace();
        } finally {
            conn.setAutoCommit(true);
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return false;
}
private CandidateDAO candidateDAO = new CandidateDAO();

public List<Candidate> getAllCandidates() {
    return candidateDAO.getAllCandidates();
}


}