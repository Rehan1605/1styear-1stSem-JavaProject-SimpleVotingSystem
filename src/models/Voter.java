package models;

public class Voter {
    private String firstName;
    private String lastName;
    private int age;
    private String voterId;   
    private String username;
    private String password;

    public Voter(String firstName, String lastName, int age, String voterId, String username, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.voterId = voterId;
        this.username = username;
        this.password = password;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public int    getAge()       { return age;       }
    public String getVoterId()   { return voterId;   }
    public String getUsername()  { return username;  }
    public String getPassword()  { return password;  }

    @Override
    public String toString() {
        
        return firstName + "|" + lastName + "|" + age + "|" + voterId + "|" + username + "|" + password;
    }
}
