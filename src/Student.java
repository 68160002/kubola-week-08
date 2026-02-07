import java.util.Scanner;

public class Student {
        int id;
        String firstName;
        String lastName;
        int midTerm;
        int fin;
        int hw;
        int total;
        String grade;
        public void InputStu(){
            Scanner input = new Scanner(System.in);

            System.out.print("Enter ID : ");
            id = input.nextInt();
            input.nextLine();
            System.out.print("Enter Firstname : ");
            firstName = input.nextLine();
            System.out.print("Enter Lastname : ");
            lastName = input.nextLine();
            System.out.print("Enter Midterm Score : ");
            midTerm = input.nextInt();
            System.out.print("Enter Final Score : ");
            fin =  input.nextInt();
            System.out.print("Enter Homework Score : ");
            hw = input.nextInt();
        }
        public void calculate(){
            total = midTerm+fin+hw;
            if(total >= 80) grade = "A";
            else if(total >= 70) grade ="B";
            else if(total >= 60) grade ="C";
            else if(total >= 50) grade ="D";
            else grade ="F";
        }
        public void display(){
            System.out.println("----------------Grade Report----------------");
            System.out.println("Student ID : "+id);
            System.out.println("Student Name : "+firstName+" "+lastName);
            System.out.println("MidTerm Score : "+midTerm);
            System.out.println("Final Score : "+fin);
            System.out.println("Homework Score : "+hw);
            System.out.println("--------------------------------------------");

            System.out.println("Total Score : "+total);
            System.out.println("Grade : "+grade);
        }
    }

