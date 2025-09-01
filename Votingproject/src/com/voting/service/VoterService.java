package com.voting.service;

import java.util.Scanner;

import com.voting.dao.VoterDAO;
import com.voting.model.Voter;

public class VoterService {
	VoterDAO voterDAO = new VoterDAO();
    Scanner sc = new Scanner(System.in);

    public void registerVoter() {
        System.out.print("Enter Voter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        Voter voter = new Voter();
        voter.setName(name);
        voter.setPassword(password);

        boolean success = voterDAO.registerVoter(voter);
        if (success)
            System.out.println("Voter registered successfully!");
        else
            System.out.println("Registration failed.");
    }

    public Voter loginVoter() {
        try {
            System.out.print("Enter Voter ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter Password: ");
            String password = sc.nextLine();

            Voter voter = voterDAO.login(id, password);
            if (voter != null) {
                System.out.println("Login successful.\nWelcome, " + voter.getName() + "!");
            } else {
                System.out.println("Invalid ID or password.");
            }
            return voter;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. ID should be a number.");
            return null;
        }
    }
}