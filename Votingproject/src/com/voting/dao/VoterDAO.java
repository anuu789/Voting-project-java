package com.voting.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.voting.model.Voter;

public class VoterDAO {
	
	private final String url = "jdbc:mysql://localhost:3306/project1";
	private final String user = "root";
	private final String pass = "Anuu@789";

	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, user, pass);
	}
	    public boolean registerVoter(Voter voter) {
	        String sql = "INSERT INTO voters (name, password) VALUES (?, ?)";
	        try (Connection conn=getConnection();
	        		PreparedStatement ps = conn.prepareStatement(sql)) {
	            ps.setString(1, voter.getName());
	            ps.setString(2, voter.getPassword());
	            return ps.executeUpdate() > 0;
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return false;
	    }

	    public Voter login(int id, String password) {
	        Voter voter = null;
	        try (Connection conn =getConnection();
	             PreparedStatement stmt = conn.prepareStatement("SELECT * FROM voters WHERE id = ? AND password = ?")) {
	            
	            stmt.setInt(1, id);
	            stmt.setString(2, password);
	            ResultSet rs = stmt.executeQuery();

	            if (rs.next()) {
	                String name = rs.getString("name");
	                voter = new Voter(id, name, password);
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return voter;
	    }

	    public List<Voter> getAllVoters() {
	        List<Voter> list = new ArrayList<>();
	        String sql = "SELECT * FROM voters";
	        try (Connection conn=getConnection();
	        		Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                list.add(new Voter(rs.getInt("id"), rs.getString("name"), rs.getString("password")));
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return list;
	    }
}