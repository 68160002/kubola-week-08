import java.util.Scanner;

public class Student2 {
    int[] id = new int[2];
    String[] firstName = new String[2];
    String[] lastName = new String[2];
    int[] midTerm = new int[2];
    int[] fin = new int[2];
    int[] hw = new int[2];
    int[] total = new int[2];
    String[] grade = new String[2];

    public void InputStu() {
        Scanner input = new Scanner(System.in);
        for (int i = 0; i < 2; i++) {
            System.out.println("Student " + (i + 1) + "#");
            System.out.print("Enter ID : ");
            id[i] = input.nextInt();
            input.nextLine();
            System.out.print("Enter Firstname : ");
            firstName[i] = input.nextLine();
            System.out.print("Enter Lastname : ");
            lastName[i] = input.nextLine();
            System.out.print("Enter Midterm Score : ");
            midTerm[i] = input.nextInt();
            System.out.print("Enter Final Score : ");
            fin[i] = input.nextInt();
            System.out.print("Enter Homework Score : ");
            hw[i] = input.nextInt();
            System.out.println("--------------------------------------------");

        }
    }
        public void calculate () {
            for (int i = 0; i < 2; i++) {
                total[i] = midTerm[i] + fin[i] + hw[i];
                if (total[i] >= 80) grade[i] = "A";
                else if (total[i] >= 70) grade[i] = "B";
                else if (total[i] >= 60) grade[i] = "C";
                else if (total[i] >= 50) grade[i] = "D";
                else grade[i] = "F";
            }

        }
        public void display () {
            System.out.println("----------------Grade Report ----------------");
            for (int i = 0; i < 2; i++) {
                System.out.println("Student " + (i + 1) + "#");
                System.out.println("Student ID : " + id[i]);
                System.out.println("Student Name : " + firstName[i] + " " + lastName[i]);
                System.out.println("MidTerm Score : " + midTerm[i]);
                System.out.println("Final Score : " + fin[i]);
                System.out.println("Homework Score : " + hw[i]);
                System.out.println("--------------------------------------------");
                System.out.println("Total Score : " + total[i]);
                System.out.println("Grade : " + grade[i]);
                System.out.println("--------------------------------------------");
            }
        }
    }

