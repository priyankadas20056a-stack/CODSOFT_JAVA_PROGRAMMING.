import java.util.Scanner;

class Grade {
    int[] marks;
    String[] subjects;        
    int subjects_no, rollNo; 
    double average, sum;
    String name, studentClass;

    // Constructor
    Grade(int[] sub, int subjectsCount, String na, String cl, String[] subNames, int number) {
        subjects_no = subjectsCount;
        marks = sub;
        subjects = subNames;
        rollNo = number;
        name = na.toUpperCase();
        studentClass = cl.toUpperCase();
    }

    // Method to calculate average
    void AverageCalculate() {
        sum = 0;
        for (int i = 0; i < subjects_no; i++) {
            sum += marks[i];
        }
        average = sum / subjects_no;
        DisplayResult();
    }

    // Method to display result
    void DisplayResult() {
        String grade;

        if (average >= 90) grade = "A+";
        else if (average >= 80) grade = "A";
        else if (average >= 70) grade = "B";
        else if (average >= 60) grade = "C";
        else if (average >= 50) grade = "D";
        else if (average >= 40) grade = "E";
        else grade = "F";

        System.out.println("\n--------------------------------------------------------------- OUTPUT ---------------------------------------------------------------");
        System.out.println("\nStudent Name:        " + name);
        System.out.println("Student Class:        " + studentClass);
        System.out.println("Student Roll No.:        " + rollNo);

        // Display subjects with marks
        System.out.println("\n--------------------------------------------------------------- Subjects & Marks ---------------------------------------------------------------");
        for (int i = 0; i < subjects.length; i++) {
            System.out.println((i + 1) + ". " + subjects[i] + " :        " + marks[i]);
        }

        int total = subjects_no * 100;
        System.out.println("\nTotal Marks (Maximum):        " + total);
        System.out.println("Total Marks (Obtained):        " + sum);
        System.out.printf("Average Percentage:        %.2f%%\n", average);
        System.out.println("Grade:                                  " + grade);
    }
}

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n================================================= STUDENT GRADE CALCULATOR =================================================");

        // Input: Student details
        System.out.print("\nEnter Student Name: ");
        String n = sc.nextLine();

        System.out.print("Enter Student Class: ");
        String c = sc.nextLine();

        System.out.print("Enter Student Roll Number: ");
        int roll = sc.nextInt();

        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();
        sc.nextLine(); // clear buffer

        int[] marks = new int[subjects];
        String[] subjectNames = new String[subjects];

        // Input: subject names and marks
        for (int i = 0; i < subjects; i++) {
            System.out.print("\nEnter subject name " + (i + 1) + ": ");
            subjectNames[i] = sc.nextLine();

    while (true) {
        System.out.print("Enter marks obtained in " + subjectNames[i] + " (out of 100): ");
        marks[i] = sc.nextInt();
        sc.nextLine(); // clear buffer

        if (marks[i] >= 0 && marks[i] <= 100) {
            break; // valid marks → exit loop
        } else {
            System.out.println("Invalid marks! Please enter  marks between 0 and 100.");
        }
    }
}


        // Create Grade object and calculate
        Grade g = new Grade(marks, subjects, n, c, subjectNames, roll);
        g.AverageCalculate();

        sc.close();
    }
}
