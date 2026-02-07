import java.util.Scanner;

public class Lab08_011 {
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);

        System.out.print("Enter ID : ");
        int id = input.nextInt();
        input.nextLine();
        System.out.print("Enter Firstname : ");
        String firstName = input.nextLine();
        System.out.print("Enter Lastname : ");
        String lastName = input.nextLine();
        System.out.print("Enter Midterm Score : ");
        int midTerm = input.nextInt();
        System.out.print("Enter Final Score : ");
        int fin =  input.nextInt();
        System.out.print("Enter Homework Score : ");
        int hw = input.nextInt();


        int total = midTerm+fin+hw;
        String grade="";
        if(total >= 80) grade = "A";
        else if(total >= 70) grade ="B";
        else if(total >= 60) grade ="C";
        else if(total >= 50) grade ="D";
        else grade ="F";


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
