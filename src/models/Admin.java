package models;

public class Admin {
    private String firstName;
    private String lastName;
    private String id;
    private String password;

    public Admin(String firstName, String lastName, String id, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
        this.password = password;
    }

    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName;  }
    public String getId()        { return id;        }
    public String getPassword()  { return password;  }

    @Override
    public String toString() {
        
        return firstName + "|" + lastName + "|" + id + "|" + password;
    }
}
