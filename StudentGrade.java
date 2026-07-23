package com.example;

import java.util.Scanner;

public class StudentGrade{
    static final int NUM_STUDENTS = 5;
    static final int NUM_SUBJECTS = 3;

    static String[] names = new String[NUM_STUDENTS];
    static int[][] grades = new int[NUM_STUDENTS][NUM_SUBJECTS];

    public static void main(String[] args) {
        System.out.println("============Student Grade System==============");
        Scanner sc = new Scanner(System.in);

        collectStudentData(sc);

        int options;
        while (true) {
            System.err.println("1. Show All Students names.");
            System.err.println("2. Show all Students grades in each subject.");
            System.err.println("3. Search Student by name.");
            System.err.println("4. Count Passed Students");
            System.err.println("0. Exit");
            System.err.print("=>");
            options = sc.nextInt();

            switch (options) {
                case 1 -> showAllStudentNames();
                case 2 -> showAllStudentGrades();
                case 3 -> searchStudentByName(sc);
                case 4 -> countPassedStudents();
                case 0 -> {
                    System.err.println("Thanks for using our APP!");
                    return;
                }
                default -> System.err.println("Invalid choice. Please select a valid menu option.");
            }
        }
    }

    // ---------- Data collection ----------

    static void collectStudentData(Scanner sc) {
        sc.nextLine(); // clear leftover newline
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.println("Enter name of student " + (i + 1) + ":");
            names[i] = sc.nextLine();

            for (int j = 0; j < NUM_SUBJECTS; j++) {
                grades[i][j] = readValidGrade(sc, names[i], j + 1);
            }
        }
        System.out.println("All student data collected successfully!");
    }

    static int readValidGrade(Scanner sc, String studentName, int subjectNumber) {
        int grade;
        while (true) {
            System.out.println("Enter grade for " + studentName + " - Subject " + subjectNumber + ":");
            grade = sc.nextInt();

            if (grade < 0 || grade > 100) {
                System.out.println("Invalid grade.");
                continue;
            }
            return grade;
        }
    }

    // ---------- Menu option 1 ----------

    static void showAllStudentNames() {
        System.out.println("--- Student Names ---");
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.println((i + 1) + ". " + names[i]);
        }
    }

    // ---------- Menu option 2 (+ bonus features) ----------

    static void showAllStudentGrades() {
        System.out.println("--- Student Grades ---");
        System.out.printf("%-15s", "Name");
        for (int j = 0; j < NUM_SUBJECTS; j++) {
            System.out.printf("Subject%-4d", (j + 1));
        }
        System.out.println();

        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.printf("%-15s", names[i]);
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                System.out.printf("%-11d", grades[i][j]);
            }
            System.out.println();
        }

        showSubjectAverages();
        showHighestGradesPerSubject();
        showLetterGrades();
    }

    static void showSubjectAverages() {
        System.out.println("--- Average Grade per Subject ---");
        for (int j = 0; j < NUM_SUBJECTS; j++) {
            int sum = 0;
            for (int i = 0; i < NUM_STUDENTS; i++) {
                sum += grades[i][j];
            }
            double average = (double) sum / NUM_STUDENTS;
            System.out.printf("Subject %d average: %.2f%n", (j + 1), average);
        }
    }

    static void showHighestGradesPerSubject() {
        System.out.println("--- Highest Grade per Subject ---");
        for (int j = 0; j < NUM_SUBJECTS; j++) {
            int highest = grades[0][j];
            String topStudent = names[0];
            for (int i = 1; i < NUM_STUDENTS; i++) {
                if (grades[i][j] > highest) {
                    highest = grades[i][j];
                    topStudent = names[i];
                }
            }
            System.out.println("Subject " + (j + 1) + ": " + highest + " (" + topStudent + ")");
        }
    }

    static void showLetterGrades() {
        System.out.println("--- Letter Grades ---");
        System.out.printf("%-15s", "Name");
        for (int j = 0; j < NUM_SUBJECTS; j++) {
            System.out.printf("Subject%-4d", (j + 1));
        }
        System.out.println();

        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.printf("%-15s", names[i]);
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                System.out.printf("%-11c", toLetterGrade(grades[i][j]));
            }
            System.out.println();
        }
    }

    static char toLetterGrade(int grade) {
        if (grade >= 85) return 'A';
        if (grade >= 75) return 'B';
        if (grade >= 65) return 'C';
        if (grade >= 50) return 'D';
        return 'F';
    }

    // ---------- Menu option 3 ----------

    static void searchStudentByName(Scanner sc) {
        sc.nextLine(); // clear leftover newline
        System.out.println("Enter student name to search:");
        String query = sc.nextLine();

        boolean found = false;
        for (int i = 0; i < NUM_STUDENTS; i++) {
            if (names[i].equalsIgnoreCase(query)) {
                found = true;
                System.out.println("Student found: " + names[i]);
                for (int j = 0; j < NUM_SUBJECTS; j++) {
                    System.out.println("  Subject " + (j + 1) + ": " + grades[i][j]
                            + " (" + toLetterGrade(grades[i][j]) + ")");
                }
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }

    // ---------- Menu option 4 ----------

    static void countPassedStudents() {
        int passedCount = 0;

        for (int i = 0; i < NUM_STUDENTS; i++) {
            int sum = 0;
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                sum += grades[i][j];
            }
            double average = (double) sum / NUM_SUBJECTS;
            if (average >= 50) {
                passedCount++;
            }
        }

        System.out.println("Number of students who passed (average >= 50): " + passedCount);
    }
}