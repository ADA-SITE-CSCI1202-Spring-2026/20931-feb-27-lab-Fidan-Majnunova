package Lab4tasks;

public class task8a {

    public class Person {

        private String firstName;
        private String lastName;
        private String gender;

        // constructor
        public Person(String firstName, String lastName, String gender) {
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
        public boolean equals(Person p) {
            if (p == null)
                return false;

            return firstName.equals(p.firstName) &&
                    lastName.equals(p.lastName) &&
                    gender.equals(p.gender);
        }
    }
    public static void main(String[] args) {
        task8a outer = new task8a(); // need an instance to create inner class
        Person p1 = outer.new Person("Alice", "Smith", "Female");
        Person p2 = outer.new Person("Alice", "Smith", "Female");
        Person p3 = outer.new Person("Bob", "Johnson", "Male");

        // Printing persons
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        // Testing equals
        System.out.println("p1 equals p2? " + p1.equals(p2)); // true
        System.out.println("p1 equals p3? " + p1.equals(p3)); // false

        // Testing setters
        p3.setFirstName("Robert");
        System.out.println("Updated p3: " + p3);
    }
}