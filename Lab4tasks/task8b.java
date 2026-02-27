package Lab4tasks;

import java.util.Arrays;

public class task8b {
    public static void main(String[] args) {
 
        String[] courses1 = {"Math", "Physics", "Programming"};
        String[] courses2 = {"Math", "Physics", "Programming"};
        String[] courses3 = {"English", "History", "Art"};

        teacher t1 = new teacher("John", "Doe", "Male", "Computer Science", courses1);
        teacher t2 = new teacher("John", "Doe", "Male", "Computer Science", courses2);
        teacher t3 = new teacher("Jane", "Smith", "Female", "Mathematics", courses3);
        teacher t4 = new teacher("John", "Doe", "Male", "Physics", courses1); // different department

        System.out.println("teacher 1: " + t1);
        System.out.println("teacher 2: " + t2);
        System.out.println("teacher 3: " + t3);
        System.out.println("teacher 4: " + t4);
        
        System.out.println("\n--- Testing equals method ---");
        
    
        System.out.println("t1 equals t2? " + t1.equals(t2)); // true
        
        System.out.println("t1 equals t3? " + t1.equals(t3)); // false
        
        System.out.println("t1 equals t4? " + t1.equals(t4)); // false
        
        System.out.println("\n--- Testing getters and setters ---");
        System.out.println("t1's department: " + t1.getDepartment());
        System.out.println("t1's courses: " + Arrays.toString(t1.getCourses()));

        t3.setDepartment("Science");
        t3.setFirstName("Janet");
        System.out.println("Updated t3: " + t3);
    }
}