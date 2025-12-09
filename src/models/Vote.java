package models;

public class Vote {
    private String username;
    private String candidateId;

    public Vote(String username, String candidateId) {
        this.username = username;
        this.candidateId = candidateId;
    }

    public String getUsername() { return username; }
    public String getCandidateId(){ return candidateId; }

    @Override
    public String toString() {
        
        return username + "|" + candidateId;
    }
}
