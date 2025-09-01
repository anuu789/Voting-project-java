package com.voting.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.voting.model.Candidate;



public class CandidateDAO {
	private final String url = "jdbc:mysql://localhost:3306/project1";
	private final String user = "root";
	private final String pass = "Anuu@789";

	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, user, pass);
	}
	

	    public boolean addCandidate(Candidate candidate) {
	        String sql = "INSERT INTO candidates (name, vote_count) VALUES (?, ?)";
	        try ( Connection conn = getConnection();
	        		PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setString(1, candidate.getName());
	            ps.setInt(2, 0);  // Default vote count
	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	    }

	    public List<Candidate> getAllCandidates() {
	        List<Candidate> list = new ArrayList<>();
	        String sql = "SELECT * FROM candidates";
	        try ( Connection conn = getConnection();
	        		Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                list.add(new Candidate(rs.getInt("id"), rs.getString("name"), rs.getInt("vote_count")));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }

	    public boolean incrementVote(int candidateId) {
	        String sql = "UPDATE candidates SET vote_count = vote_count + 1 WHERE id = ?";
	        try ( Connection conn = getConnection();
	        		PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setInt(1, candidateId);
	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	    }

	    public Candidate getWinner() {
	        String sql = "SELECT * FROM candidates ORDER BY vote_count DESC LIMIT 1";
	        try ( Connection conn = getConnection();
	        		Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {
	            if (rs.next()) {
	                return new Candidate(rs.getInt("id"), rs.getString("name"), rs.getInt("vote_count"));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return null;
	    }
}

