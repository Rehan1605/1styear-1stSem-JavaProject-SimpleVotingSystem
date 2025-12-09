package services;

import data.*;
import models.Vote;
import models.Candidate;
import java.io.*;
import java.util.*;

public class VoteService {

    public boolean hasAlreadyVoted(String username) throws Exception {

        List<String> lines = FileUtil.readAllLines(FilePaths.VOTES_FILE);

        for (String l : lines) {
            if (l.trim().isEmpty()) continue;

            String[] p = l.split("\\|");

            if (p[0].equals(username)) return true;
        }

        return false;
    }

    public boolean castVote(String username, String candidateId) throws Exception {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FilePaths.VOTES_FILE, true))) {
            File f = new File(FilePaths.VOTES_FILE);

            if (f.length() != 0) bw.newLine();

            bw.write(username + "|" + candidateId);
        }

        return true;
    }
}
