package services;

import models.*;
import data.*;
import java.io.*;
import java.util.*;

public class VoterService {


    public void applyForVoterID(VoteRequest req) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FilePaths.VOTER_REQUESTS_FILE, true))) {
            bw.write(req.toString());
            bw.newLine();
        }
    }


    public Voter login(String username, String password) throws Exception {

        List<String> lines = FileUtil.readAllLines(FilePaths.VOTER_FILE);

        for (String line : lines) {
            if (line.trim().isEmpty()) continue;

            String[] p = line.split("\\|");

            if (p.length >= 6) {
                String storedUname = p[4];
                String storedPwd   = p[5];

                if (storedUname.equals(username) && storedPwd.equals(password)) {
                    return new Voter(p[0], p[1], Integer.parseInt(p[2]), p[3], p[4], p[5]);
                }
            }
        }

        return null;
    }

  
    public String checkRequestStatusByUsername(String username) throws Exception {
        List<String> lines = FileUtil.readAllLines(FilePaths.VOTER_REQUESTS_FILE);

        for (String l : lines) {
            if (l.trim().isEmpty()) continue;

            String[] p = l.split("\\|");

            if (p.length >= 7 && p[4].equals(username))
                return p[6]; 
        }
        return null;
    }
}
