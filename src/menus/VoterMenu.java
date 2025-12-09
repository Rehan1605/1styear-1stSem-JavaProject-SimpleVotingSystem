package menus;

import models.*;
import services.*;
import data.*;
import java.util.*;

public class VoterMenu {

    private Scanner sc;
    private CandidateService candidateService;
    private VoteService voteService;

    public VoterMenu(Scanner sc) {
        this.sc = sc;
        this.candidateService = new CandidateService();
        this.voteService = new VoteService();
    }

    public void open(Voter voter) throws Exception {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n--- Voter Menu ---");
            System.out.println("1. View Candidates");
            System.out.println("2. Cast Vote");
            System.out.println("3. Logout");
            System.out.print("Choose any option: ");

            int ch = readInt();

            switch (ch) {
                case 1:
                    viewCandidates();
                    break;
                case 2:
                    castVote(voter);
                    break;
                case 3:
                    loggedIn = false;
                    System.out.println("Logged out.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void viewCandidates() throws Exception {
        List<Candidate> list = candidateService.getCandidates();
        candidateService.printCandidates(list);
    }

    private void castVote(Voter voter) throws Exception {

        if (voteService.hasAlreadyVoted(voter.getUsername())) {
            System.out.println("❌ You have already voted!");
            return;
        }

        List<Candidate> list = candidateService.getCandidates();

        if (list.isEmpty()) {
            System.out.println("No candidates available.");
            return;
        }

        System.out.println("\n--- Candidates ---");
        for (Candidate c : list) {
            System.out.println("ID: " + c.getId() + " | " + c.getName() + " (" + c.getParty() + ")");
        }

        System.out.print("Enter Candidate ID: ");
        String cid = sc.next();

        boolean exists = false;

        for (Candidate c : list) {
            if (c.getId().equals(cid)) {
                exists = true;
                break;
            }
        }

        if (!exists) {
            System.out.println("❌ Invalid candidate ID.");
            return;
        }

        voteService.castVote(voter.getUsername(), cid);

        System.out.println("✓ Vote cast successfully!");
    }

    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.next());
            } catch (Exception e) {
                System.out.print("Enter valid number: ");
            }
        }
    }
}
