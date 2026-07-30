import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static Student[] students;

    public static void main(String[] args) {

        System.out.println("===========Welcome to our Student Management System============");

        System.out.print("Enter number of students (N):");
        int n = sc.nextInt();
        students = new Student[n];

        readStudents();

        int option = 0;
        while (true) {
            System.out.println(
                    "=======================================================");
            System.out.print("""
                    1.\tDisplay Students.
                    2.\tCalculate Average Grade.
                    3.\tFind Highest Grade.
                    4.\tSearch Student by ID.
                    0.\tExit the program safely.
                    """);
            System.out.println("=======================================================");

            option = sc.nextInt();
            switch (option) {
                case 1 -> displayStudents();
                case 2 -> calculateAverageGrade();
                case 3 -> findHighestGrade();
                case 4 -> searchStudentById();
                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option, try again.");
            }
        }
    }

    static void readStudents() {
        for (int i = 0; i < students.length; i++) {
            Student s1 = new Student();

            System.out.print("ID:");
            s1.id = sc.nextInt();

            System.out.print("Name:");
            s1.name = sc.next();

            double grade;
            while (true) {
                System.out.print("Grade:");
                grade = sc.nextDouble();
                if (grade >= 0 && grade <= 100) {
                    break;
                }
                System.out.println("Invalid grade. Please enter a value between 0 and 100.");
            }
            s1.grade = grade;

            students[i] = s1;
        }
    }

    static void displayStudents() {
        for (int i = 0; i < students.length && students[i] != null; i++) {
            students[i].displayInfo();
        }
    }

    static void calculateAverageGrade() {
        double sum = 0;
        int count = 0;
        for (int i = 0; i < students.length && students[i] != null; i++) {
            sum += students[i].grade;
            count++;
        }
        double average = count == 0 ? 0 : sum / count;
        System.out.println("Average grade: " + average);
    }

    static void findHighestGrade() {
        Student top = null;
        for (int i = 0; i < students.length && students[i] != null; i++) {
            if (top == null || students[i].grade > top.grade) {
                top = students[i];
            }
        }
        if (top != null) {
            System.out.print("Highest grade -> ");
            top.displayInfo();
        }
    }

    static void searchStudentById() {
        System.out.print("ID:");
        int id = sc.nextInt();

        for (int i = 0; i < students.length && students[i] != null; i++) {
            if (students[i].id == id) {
                students[i].displayInfo();
                return;
            }
        }
        System.out.println("Student not found.");
    }

}