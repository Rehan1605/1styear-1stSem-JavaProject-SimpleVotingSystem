package services;

import models.*;
import data.*;
import java.io.*;
import java.util.*;

public class AdminService {


    public boolean login(String id, String password) throws Exception {
        List<String> lines = FileUtil.readAllLines(FilePaths.ADMIN_FILE);

        for (String line : lines) {
            if (line.trim().isEmpty()) continue;

            String[] p = line.split("\\|");
            if (p.length >= 4 && p[2].equals(id) && p[3].equals(password)) {
                System.out.println("✅ Admin Login Successful! Welcome " + p[0] + " " + p[1]);
                return true;
            }
        }
        return false;
    }

    
    public boolean isValidAdminCode(String code) throws Exception {
        try (BufferedReader br = new BufferedReader(new FileReader(FilePaths.ADMIN_CODES_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().equals(code)) return true;
            }
        }
        return false;
    }

    public boolean adminIDExists(String id) throws Exception {
        List<String> lines = FileUtil.readAllLines(FilePaths.ADMIN_FILE);
        for (String line : lines) {
            if (line.trim().isEmpty()) continue;
            String[] p = line.split("\\|");
            if (p.length >= 3 && p[2].equals(id)) return true;
        }
        return false;
    }

    public void createAdmin(Admin admin) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FilePaths.ADMIN_FILE, true))) {
            bw.write(admin.toString());
            bw.newLine();
        }
    }


    public List<String> getAllVoterRequests() throws Exception {
        return FileUtil.readAllLines(FilePaths.VOTER_REQUESTS_FILE);
    }


    public void approveRequest(String[] parts, int index, List<String> allLines) throws Exception {

        parts[6] = "APPROVED";
        allLines.set(index, String.join("|", parts));

        String voterRecord = parts[0] + "|" + parts[1] + "|" + parts[2] + "|" + parts[3] + "|" + parts[4] + "|" + parts[5];

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FilePaths.VOTER_FILE, true))) {
            bw.write(voterRecord);
            bw.newLine();
        }

        FileUtil.writeAllLines(FilePaths.VOTER_REQUESTS_FILE, allLines);
    }

    public void rejectRequest(String[] parts, int index, List<String> allLines) throws Exception {
        parts[6] = "REJECTED";
        allLines.set(index, String.join("|", parts));
        FileUtil.writeAllLines(FilePaths.VOTER_REQUESTS_FILE, allLines);
    }


    public List<String> loadCandidates() throws Exception {
        return FileUtil.readAllLines(FilePaths.CANDIDATES_FILE);
    }

    public boolean candidateExists(String id) throws Exception {
        List<String> lines = FileUtil.readAllLines(FilePaths.CANDIDATES_FILE);

        for (String line : lines) {
            if (line.trim().isEmpty()) continue;
            String[] p = line.split("\\|");
            if (p[0].equals(id)) return true;
        }
        return false;
    }

    public void addCandidate(Candidate c) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FilePaths.CANDIDATES_FILE, true))) {
            bw.write(c.toString());
            bw.newLine();
        }
    }

    public void removeCandidate(int index, List<String> lines) throws Exception {
        lines.remove(index);
        FileUtil.writeAllLines(FilePaths.CANDIDATES_FILE, lines);
    }


    public void announceWinner() throws Exception {

        List<String> candidateLines = FileUtil.readAllLines(FilePaths.CANDIDATES_FILE);
        List<String> voteLines = FileUtil.readAllLines(FilePaths.VOTES_FILE);

        if (candidateLines.isEmpty()) {
            System.out.println("No candidates found.");
            return;
        }

        Map<String, String[]> candidateInfo = new HashMap<>();
        for (String c : candidateLines) {
            if (c.trim().isEmpty()) continue;

            String[] p = c.split("\\|");
            candidateInfo.put(p[0], new String[]{p[1], p[2]});
        }

        if (voteLines.isEmpty()) {
            System.out.println("No votes have been cast yet.");
            return;
        }

        Map<String, Integer> voteCount = new HashMap<>();
        for (String v : voteLines) {
            if (v.trim().isEmpty()) continue;

            String[] p = v.split("\\|");
            String cid = p[1];
            voteCount.put(cid, voteCount.getOrDefault(cid, 0) + 1);
        }

        String winnerId = null;
        int maxVotes = -1;
        boolean tie = false;

        for (String cid : voteCount.keySet()) {
            int count = voteCount.get(cid);
            if (count > maxVotes) {
                maxVotes = count;
                winnerId = cid;
                tie = false;
            } else if (count == maxVotes) {
                tie = true;
            }
        }

        if (tie || winnerId == null) {
            System.out.println("⚠️ Tie detected — no clear winner!");
            return;
        }

        String[] info = candidateInfo.get(winnerId);

        System.out.println("\n🏆 WINNER ANNOUNCED 🏆");
        System.out.println("Name : " + info[0]);
        System.out.println("Party: " + info[1]);
        System.out.println("Votes: " + maxVotes);
    }

    public void resetSystem() throws Exception {
        FileUtil.clearFile(FilePaths.VOTER_FILE);
        FileUtil.clearFile(FilePaths.VOTER_REQUESTS_FILE);
        FileUtil.clearFile(FilePaths.CANDIDATES_FILE);
        FileUtil.clearFile(FilePaths.VOTES_FILE);
    }
}
