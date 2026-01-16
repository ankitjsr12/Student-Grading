
import java.util.*;

class Student {

    private String name;
    private String rollNumber;     // can be String (like "CSE/22/101")
    private List<Subject> subjects = new ArrayList<>();
    private double total = 0;
    private double percentage;
    private String grade;

    public Student(String name, String rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    public Student(String grade, String name, double percentage, String rollNumber) {
        this.grade = grade;
        this.name = name;
        this.percentage = percentage;
        this.rollNumber = rollNumber;
    }

    public void addSubject(String subName, int marks) {
        subjects.add(new Subject(subName, marks));
        total += marks;
    }

    public void calculateResult() {
        if (subjects.isEmpty()) {
            return;
        }
        percentage = total / subjects.size();

        if (percentage >= 90) {
            grade = "A+"; 
        }else if (percentage >= 80) {
            grade = "A"; 
        }else if (percentage >= 70) {
            grade = "B+"; 
        }else if (percentage >= 60) {
            grade = "B"; 
        }else if (percentage >= 50) {
            grade = "C"; 
        }else if (percentage >= 40) {
            grade = "D"; 
        }else {
            grade = "F";
        }
    }

    // Getters + display method...
    public String getRollNumber() {
        return rollNumber;
    }

    public String getName() {
        return name;
    }

    public double getPercentage() {
        return percentage;
    }

    public void display() {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("Name: " + name + "   |   Roll: " + rollNumber);
        System.out.println("═".repeat(50));

        for (Subject s : subjects) {
            System.out.printf("%-20s : %3d   %s%n",
                    s.name, s.marks, s.marks >= 40 ? "PASS" : "FAIL");
        }

        System.out.println("─".repeat(50));
        System.out.printf("Total     : %.0f / %d%n", total, subjects.size() * 100);
        System.out.printf("Percentage: %.2f%%   Grade: %s%n", percentage, grade);
        System.out.println("═".repeat(50));
    }

    static class Subject {

        String name;
        int marks;

        Subject(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
    }
}

public class StudentGradingSystem {

    private static final List<Student> students = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = getValidInt("Choose option: ", 1, 6);

            switch (choice) {
                case 1 ->
                    addStudent();
                case 2 ->
                    viewAllStudents();
                case 3 ->
                    searchStudent();
                case 4 ->
                    sortAndShowRanking();
                case 5 ->
                    showStatistics();
                case 6 -> {
                    System.out.println("Thank you! Goodbye.");
                    return;
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n" + "═".repeat(45));
        System.out.println("      STUDENT GRADING SYSTEM");
        System.out.println("═".repeat(45));
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Show Ranking");
        System.out.println("5. Show Class Statistics");
        System.out.println("6. Exit");
        System.out.println("═".repeat(45));
    }

    private static void addStudent() {
        System.out.print("Student Name: ");
        String name = sc.nextLine().trim();

        System.out.print("Roll Number : ");
        String roll = sc.nextLine().trim();

        Student student = new Student(name, roll);

        System.out.print("How many subjects? ");
        int subCount = getValidInt("", 1, 10);

        for (int i = 1; i <= subCount; i++) {
            System.out.print("Subject " + i + " name: ");
            String subName = sc.nextLine().trim();

            int marks = getValidInt("Marks (0-100): ", 0, 100);

            student.addSubject(subName, marks);
        }

        student.calculateResult();
        students.add(student);
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students added yet!");
            return;
        }
        for (Student s : students) {
            s.display();
        }
    }

    private static void searchStudent() {
        System.out.print("Enter roll number or name to search: ");
        String query = sc.nextLine().trim().toLowerCase();

        boolean found = false;
        for (Student s : students) {
            if (s.getRollNumber().toLowerCase().contains(query)
                    || s.getName().toLowerCase().contains(query)) {
                s.display();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No student found with that name/roll number.");
        }
    }

    private static void sortAndShowRanking() {
        if (students.isEmpty()) {
            System.out.println("No students to rank!");
            return;
        }

        List<Student> sorted = new ArrayList<>(students);
        sorted.sort((a, b) -> Double.compare(b.getPercentage(), a.getPercentage()));

        System.out.println("\n" + "═".repeat(45));
        System.out.println("          CLASS RANKING");
        System.out.println("═".repeat(45));

        for (int i = 0; i < sorted.size(); i++) {
            System.out.printf("%2d. %-25s  %6.2f%%   %s%n",
                    i + 1, sorted.get(i).getName(),
                    sorted.get(i).getPercentage(),
                    sorted.get(i).getRollNumber());
        }
    }

    private static int getValidInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int val = Integer.parseInt(sc.nextLine().trim());
                if (val >= min && val <= max) {
                    return val;
                }
                System.out.println("Please enter between " + min + " and " + max);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    private static void showStatistics() {
        // You can implement average, pass percentage, highest/lowest etc.
        // Left as exercise (very good practice!)
    }
}
