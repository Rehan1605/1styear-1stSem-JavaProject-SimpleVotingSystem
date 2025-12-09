package main;

import data.*;
import menus.*;
import models.*;
import services.*;
import java.util.*;

public class ProjectMain {

    public static void main(String[] args) throws Exception {

     
        FileInitializer.initialize();

        Scanner sc = new Scanner(System.in);
        VoterService voterService = new VoterService();
        AdminService adminService = new AdminService();

        AdminMenu adminMenu = new AdminMenu(sc);
        VoterMenu voterMenu = new VoterMenu(sc);

        boolean running = true;

        while (running) {

            System.out.println("\n-------> Voting System <-------");
            System.out.println("1. Apply for Voter ID");
            System.out.println("2. Voter Login");
            System.out.println("3. Admin Signup");
            System.out.println("4. Admin Login");
            System.out.println("5. Exit");
            System.out.print("Choose any option: ");

            int choice;

            
            try {
                choice = Integer.parseInt(sc.next());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, try again.");
                continue;
            }

            switch (choice) {

            
                case 1:
                    System.out.println("\n------ Apply for Voter ID ------");

                    System.out.print("Enter First Name: ");
                    String fname = sc.next();

                    System.out.print("Enter Last Name: ");
                    String lname = sc.next();

                    System.out.print("Enter Age: ");
                    int age = readInt(sc);

                    System.out.print("Enter requested Voter ID: ");
                    String reqVoterId = sc.next();

                    System.out.print("Enter desired username: ");
                    String uname = sc.next();

                    System.out.print("Enter password: ");
                    String pwd = sc.next();

                    VoteRequest req = new VoteRequest(fname, lname, age, reqVoterId, uname, pwd, "PENDING");

                    voterService.applyForVoterID(req);

                    System.out.println("✓ Request submitted. Status: PENDING.");
                    break;

                
                case 2:
                    System.out.println("\n------ Voter Login ------");

                    System.out.print("Username: ");
                    String vUser = sc.next();

                    System.out.print("Password: ");
                    String vPass = sc.next();

                    Voter v = voterService.login(vUser, vPass);

                    if (v != null) {
                        System.out.println("✓ Login successful! Welcome " + v.getFirstName() + " " + v.getLastName());
                        voterMenu.open(v);
                    } else {
                        String status = voterService.checkRequestStatusByUsername(vUser);

                        if (status == null)
                            System.out.println("❌ No approved account. Please apply first.");
                        else
                            System.out.println("❌ Login failed. Your request status: " + status);
                    }
                    break;


                case 3:
                    System.out.println("\n------ Admin Signup ------");

                    System.out.print("Enter verification code: ");
                    String code = sc.next();

                    if (!adminService.isValidAdminCode(code)) {
                        System.out.println("❌ Invalid admin code. Signup denied.");
                        break;
                    }

                    System.out.print("Enter First Name: ");
                    String aF = sc.next();

                    System.out.print("Enter Last Name: ");
                    String aL = sc.next();

                    System.out.print("Enter Admin Username (ID): ");
                    String adminID = sc.next();

                    if (adminService.adminIDExists(adminID)) {
                        System.out.println("❌ Admin ID already exists.");
                        break;
                    }

                    System.out.print("Enter Password: ");
                    String aP = sc.next();

                    System.out.print("Confirm Password: ");
                    String aC = sc.next();

                    if (!aP.equals(aC)) {
                        System.out.println("❌ Passwords do not match.");
                        break;
                    }

                    Admin admin = new Admin(aF, aL, adminID, aP);
                    adminService.createAdmin(admin);

                    System.out.println("✓ Admin account created successfully!");
                    break;


                case 4:
                    System.out.println("\n------ Admin Login ------");

                    System.out.print("Enter Admin ID: ");
                    String logID = sc.next();

                    System.out.print("Enter Password: ");
                    String logP = sc.next();

                    if (adminService.login(logID, logP)) {
                        adminMenu.openDashboard();
                    } else {
                        System.out.println("❌ Login failed.");
                    }
                    break;


                case 5:
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        System.out.println("Goodbye!");
        sc.close();
    }

    private static int readInt(Scanner sc) {
        while (true) {
            try {
                return Integer.parseInt(sc.next());
            } catch (Exception e) {
                System.out.print("Enter valid number: ");
            }
        }
    }
}
