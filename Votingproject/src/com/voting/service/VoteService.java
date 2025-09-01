package com.voting.service;

import java.util.List;
import java.util.Scanner;

import com.voting.dao.VoteDAO;
import com.voting.model.Candidate;

public class VoteService {

    private VoteDAO voteDAO = new VoteDAO();
    private Scanner sc = new Scanner(System.in);

    // Method to allow a voter to cast a vote
    public void castVote(int voterId) {
        List<Candidate> candidates = voteDAO.getAllCandidates();

        if (candidates.isEmpty()) {
            System.out.println(" No candidates available for voting.");
            return;
        }

        System.out.println("\n--- 🗳️ Candidates List ---");
        for (Candidate c : candidates) {
            System.out.println("ID: " + c.getId() + " | Name: " + c.getName());
        }

        System.out.print("\nEnter Candidate ID to vote: ");
        while (!sc.hasNextInt()) {
            System.out.println("Please enter a valid numeric ID.");
            sc.next(); // consume invalid input
        }
        int candidateId = sc.nextInt();
        sc.nextLine(); // clear the newline

        // Validate candidate ID
        boolean isValidCandidate = candidates.stream()
                                             .anyMatch(c -> c.getId() == candidateId);

        if (!isValidCandidate) {
            System.out.println("Invalid Candidate ID.");
            return;
        }

        // Cast the vote
        boolean success = voteDAO.castVote(voterId, candidateId);
        if (success) {
            System.out.println("Your vote has been cast successfully!");
        } else {
            System.out.println(" You have already voted or an error occurred.");
        }
    }
}