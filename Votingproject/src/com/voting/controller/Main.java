package com.voting.controller;

import java.util.Scanner;

import com.voting.model.Voter;
import com.voting.service.CandidateService;
import com.voting.service.VoteService;
import com.voting.service.VoterService;

public class Main {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VoterService voterService = new VoterService();
        CandidateService candidateService = new CandidateService();
        VoteService voteService = new VoteService();

        while (true) {
            System.out.println("\n=== Online Voting System ===");
            System.out.println("1. Register Voter");
            System.out.println("2. Voter Login and Vote");
            System.out.println("3. Add Candidate (Admin)");
            System.out.println("4. View Candidates");
            System.out.println("5. View Results");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    voterService.registerVoter();
                    break;
                case 2:
                    Voter voter = voterService.loginVoter();
                    if (voter != null) {
                        voteService.castVote(voter.getId());
                    }
                    break;
                case 3:
                    candidateService.addCandidate();
                    break;
                case 4:
                    candidateService.viewAllCandidates();
                    break;
                case 5:
                    candidateService.displayResults();
                    break;
                case 6:
                    System.out.println("Thank you for using the Voting System.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

}

