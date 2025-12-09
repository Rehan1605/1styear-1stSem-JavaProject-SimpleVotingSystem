package models;

public class VoteRequest {
    private String firstName;
    private String lastName;
    private int age;
    private String requestedVoterId;
    private String username;
    private String password;
    private String status; 

    public VoteRequest(String firstName, String lastName, int age, String requestedVoterId, String username, String password, String status) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.requestedVoterId = requestedVoterId;
        this.username = username;
        this.password = password;
        this.status = status;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public int    getAge()       { return age;       }
    public String getRequestedVoterId() { return requestedVoterId; }
    public String getUsername()  { return username;  }
    public String getPassword()  { return password;  }
    public String getStatus()    { return status;    }
    public void   setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        
        return firstName + "|" + lastName + "|" + age + "|" + requestedVoterId + "|" + username + "|" + password + "|" + status;
    }
}
