import java.util.*;
class Main{
public static void main(String[] args){
Scanner s = new Scanner(System.in);
int n = s.nextInt();
s.nextLine();
for(int i=1;i<=n;i++){
Student s1 = new Student();
System.out.println("Enter Student " + i + " Name:");
s1.name = s.nextLine();
System.out.println("Enter Age:");
s1.age = s.nextInt();
System.out.println("Enter Rank:");
s1.rank = s.nextInt();
s.nextLine();
System.out.println("Student Details:");
s1.displayStudent();
}
}
}
class Student{
String name;
int age;
int rank;
void displayStudent(){
System.out.println("Student Name: " + name);
System.out.println("Student Age: " + age);
System.out.println("Student Rank: " + rank);
}
}
