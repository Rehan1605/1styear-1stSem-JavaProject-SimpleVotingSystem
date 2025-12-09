package menus;

import services.*;
import models.*;
import data.*;
import java.util.*;

public class AdminMenu {

    private Scanner sc;
    private AdminService adminService;
    private CandidateService candidateService;

    public AdminMenu(Scanner sc) {
        this.sc = sc;
        this.adminService = new AdminService();
        this.candidateService = new CandidateService();
    }


    public void openDashboard() throws Exception {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Admin Dashboard ---");
            System.out.println("1. View Voter Requests");
            System.out.println("2. Approve / Reject Requests");
            System.out.println("3. Manage Candidates");
            System.out.println("4. View Candidates");
            System.out.println("5. Announce Winner");
            System.out.println("6. Reset System");
            System.out.println("7. Logout");
            System.out.print("Choose any option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    viewVoterRequests();
                    break;
                case 2:
                    processVoterRequests();
                    break;
                case 3:
                    manageCandidatesMenu();
                    break;
                case 4:
                    viewCandidates();
                    break;
                case 5:
                    adminService.announceWinner();
                    break;
                case 6:
                    adminService.resetSystem();
                    break;
                case 7:
                    running = false;
                    System.out.println("Admin logged out.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

  
    private void viewVoterRequests() throws Exception {
        List<String> lines = adminService.getAllVoterRequests();

        System.out.println("\n--- Voter Requests ---");

        if (lines.isEmpty()) {
            System.out.println("No requests found.");
            return;
        }

        int index = 1;
        for (String line : lines) {
            if (line.trim().isEmpty()) continue;

            String[] p = line.split("\\|");

            System.out.println(index + ") " + p[0] + " " + p[1] +
                               " | Age: " + p[2] +
                               " | ReqID: " + p[3] +
                               " | Username: " + p[4] +
                               " | Status: " + p[6]);
            index++;
        }
    }


    private void processVoterRequests() throws Exception {
        List<String> lines = adminService.getAllVoterRequests();

        List<Integer> pendingIndexes = new ArrayList<>();

        System.out.println("\n--- Pending Requests ---");

        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);

            if (line.trim().isEmpty()) continue;

            String[] p = line.split("\\|");
            String status = p[6];

            if (status.equalsIgnoreCase("PENDING")) {
                pendingIndexes.add(i);

                System.out.println(pendingIndexes.size() + ") " +
                        p[0] + " " + p[1] +
                        " | ReqID: " + p[3] +
                        " | Username: " + p[4]);
            }
        }

        if (pendingIndexes.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        System.out.print("\nEnter request number to process (0 to cancel): ");
        int choice = readInt();

        if (choice <= 0 || choice > pendingIndexes.size()) {
            System.out.println("Cancelled.");
            return;
        }

        int actualIndex = pendingIndexes.get(choice - 1);

        String[] parts = lines.get(actualIndex).split("\\|");

        System.out.println("Selected: " + parts[0] + " " + parts[1]);
        System.out.println("1. Approve");
        System.out.println("2. Reject");
        System.out.println("3. Cancel");
        int action = readInt();

        if (action == 1) {
            adminService.approveRequest(parts, actualIndex, lines);
            System.out.println("✓ Request approved.");
        } else if (action == 2) {
            adminService.rejectRequest(parts, actualIndex, lines);
            System.out.println("✗ Request rejected.");
        } else {
            System.out.println("Cancelled.");
        }
    }


    private void manageCandidatesMenu() throws Exception {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Candidate Management ---");
            System.out.println("1. Add Candidate");
            System.out.println("2. Remove Candidate");
            System.out.println("3. List Candidates");
            System.out.println("4. Back");
            System.out.print("Choose: ");

            int ch = readInt();

            switch (ch) {
                case 1:
                    addCandidate();
                    break;
                case 2:
                    removeCandidate();
                    break;
                case 3:
                    viewCandidates();
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid.");
            }
        }
    }

    private void addCandidate() throws Exception {
        System.out.print("Enter Candidate ID: ");
        String cid = sc.next();

        if (adminService.candidateExists(cid)) {
            System.out.println("ID already exists.");
            return;
        }

        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter Party: ");
        String party = sc.nextLine().trim();

        Candidate c = new Candidate(cid, name, party);
        adminService.addCandidate(c);

        System.out.println("✓ Candidate added.");
    }

    private void removeCandidate() throws Exception {
        List<String> lines = adminService.loadCandidates();

        if (lines.isEmpty()) {
            System.out.println("No candidates found.");
            return;
        }

        for (int i = 0; i < lines.size(); i++) {
            String[] p = lines.get(i).split("\\|");
            System.out.println((i + 1) + ") " + p[0] + " | " + p[1] + " | " + p[2]);
        }

        System.out.print("Enter number to remove (0 cancel): ");
        int sel = readInt();

        if (sel <= 0 || sel > lines.size()) {
            System.out.println("Cancelled.");
            return;
        }

        adminService.removeCandidate(sel - 1, lines);

        System.out.println("✓ Candidate removed.");
    }

    private void viewCandidates() throws Exception {
        List<Candidate> list = candidateService.getCandidates();
        candidateService.printCandidates(list);
    }


    private int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.next());
            } catch (Exception e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }
}


