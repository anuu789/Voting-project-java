package com.voting.service;

import java.util.List;
import java.util.Scanner;

import com.voting.dao.CandidateDAO;
import com.voting.model.Candidate;

public class CandidateService {
	 CandidateDAO candidateDAO = new CandidateDAO();
	    Scanner sc = new Scanner(System.in);

	    public void addCandidate() {
	        System.out.print("Enter Candidate Name: ");
	        String name = sc.nextLine();

	        Candidate candidate = new Candidate();
	        candidate.setName(name);
	        candidate.setVoteCount(0);

	        boolean success = candidateDAO.addCandidate(candidate);
	        if (success)
	            System.out.println("Candidate added successfully.");
	        else
	            System.out.println("Failed to add candidate.");
	    }

	    public void viewAllCandidates() {
	        List<Candidate> candidates = candidateDAO.getAllCandidates();
	        for (Candidate c : candidates) {
	            System.out.println(c);
	        }
	    }

	    public void displayResults() {
	        List<Candidate> candidates = candidateDAO.getAllCandidates();
	        System.out.println("\n--- Voting Results ---");
	        for (Candidate c : candidates) {
	            System.out.println("Name: " + c.getName() + ", Votes: " + c.getVoteCount());
	        }
	    }

}

