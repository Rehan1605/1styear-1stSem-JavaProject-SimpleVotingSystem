package services;

import models.Candidate;
import data.*;
import java.util.*;

public class CandidateService {

    public List<Candidate> getCandidates() throws Exception {
        List<String> lines = FileUtil.readAllLines(FilePaths.CANDIDATES_FILE);
        List<Candidate> list = new ArrayList<>();

        for (String l : lines) {
            if (l.trim().isEmpty()) continue;

            String[] p = l.split("\\|");
            list.add(new Candidate(p[0], p[1], p[2]));
        }

        return list;
    }

    public void printCandidates(List<Candidate> list) {
        System.out.println("\n--- Candidates ---");
        int i = 1;

        for (Candidate c : list) {
            System.out.println(i + ") ID:" + c.getId() + " | Name:" + c.getName() + " | Party:" + c.getParty());
            i++;
        }
    }
}
