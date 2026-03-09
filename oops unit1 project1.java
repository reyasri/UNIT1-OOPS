import java.util.*;

class Student {
    String name;
    String email;
    String gender;
    String dept;
    int year;
    int age;
    long phone;

    Student(String a, String b, String c, String d, int e, int f, long g) {
        this.name = a;
        this.email = b;
        this.gender = c;
        this.dept = d;
        this.year = e;
        this.age = f;
        this.phone = g;
    }

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Email id: " + email);
        System.out.println("Blood Group: " + gender);
        System.out.println("Department: " + dept);
        System.out.println("Year of studying: " + year);
        System.out.println("Age: " + age);
        System.out.println("Phone Number: " + phone);
        System.out.println("----------------------------");
    }
}
public class solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        Student[] s = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for student " + (i + 1));
            
            System.out.println("Enter student's name:");
            String a = sc.nextLine(); 
            System.out.println("enter student's email id:");
            String b = sc.nextLine();
            System.out.println("Enter student's gender:");
            String c = sc.nextLine();
            System.out.println("Enter Student’s  department:");
            String d = sc.nextLine();
            System.out.println("Enter Student’s  age:");
            int e = sc.nextInt();
            System.out.println("Enter the year:");
            int f = sc.nextInt();  
            System.out.println("enter  phone number:");
            int g = sc.nextInt(); 
            sc.nextLine();
            System.out.println();

            s[i] = new Student(a, b, c, d, e, f, g);
        }

        System.out.println("Student Details:");
        for (int i = 0; i < n; i++) {
            s[i].display();
        }
    }
}
