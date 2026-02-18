public class Main {
    public static void main(String[] args) {

        // Creating student objects
        Student student1 = new Student(101, "Martin", "Computer Science", 78.5);
        Student student2 = new Student(102, "Alice", "Information Technology", 85.0);

        // Display student details
        student1.displayDetails();
        student2.displayDetails();
    }
}
