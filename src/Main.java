import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args)
    {

        // student details program module 2

        Scanner sc = new Scanner(System.in);

        // Creating Object
        Student student = new Student();

        /*System.out.print("Enter Customername: ");
        String name = sc.nextLine();
        System.out.print("Enter Customerage: ");
        int age = sc.nextInt();

        // Consume leftover Enter key
        sc.nextLine();

        System.out.print("Enter CustomerAddress: ");
        String address = sc.nextLine();

        System.out.println("--- Student Details ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Address: " + address); */


        // Assigning Values
        /* student.studentName = "Rahul";
        student.studentAge = 22;
        student.studentEmail = "rahul@gmail.com";
        student.studentCity = "Mumbai"; */

        // Taking User Input
        System.out.print("Enter Your Name: ");
        student.studentName = sc.nextLine();

        System.out.print("Enter Your Age: ");
        student.studentAge = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Your Email: ");
        student.studentEmail = sc.nextLine();

        System.out.print("Enter Your City: ");
        student.studentCity = sc.nextLine();


        // Calling Method
        student.displayUserDetails();


    }
}
