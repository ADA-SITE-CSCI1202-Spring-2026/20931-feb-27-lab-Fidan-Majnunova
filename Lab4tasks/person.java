package Lab4tasks;

public class person {

    private String firstName;
    private String lastName;
    private String gender;

    // constructor
    public person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    // getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getGender() {
        return gender;
    }

    // setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    // toString
    @Override
    public String toString() {
        return "Person[firstName=" + firstName +
                ", lastName=" + lastName +
                ", gender=" + gender + "]";
    }

    // equals(Person p)
    public boolean equals(person p) {
        if (p == null)
            return false;

        return firstName.equals(p.firstName) &&
               lastName.equals(p.lastName) &&
               gender.equals(p.gender);
    }
}
