import java.util.*;
public class solution {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter number of books: ");
int n = sc.nextInt();
sc.nextLine();
Book[] b = new Book[n];
for (int i = 0; i < n; i++) {
System.out.println("\nEnter details for book " + (i + 1));
System.out.println("Enter book name:");
String a = sc.nextLine();
System.out.println("Enter author name:");
String c = sc.nextLine();
System.out.println("Enter book category:");
String d = sc.nextLine();
System.out.println("Enter book ID:");
int e = sc.nextInt();
System.out.println("Enter number of copies:");
int f = sc.nextInt();
sc.nextLine();
b[i] = new Book(a, c, d, e, f);
}
System.out.println("\nLibrary Book Details:");
for (int i = 0; i < n; i++) {
b[i].display();
}
}
}
class Book {
String bookName;
String author;
String category;
int bookId;
int copies;
Book(String a, String c, String d, int e, int f) {
this.bookName = a;
this.author = c;
this.category = d;
this.bookId = e;
this.copies = f;
}
void display() {
System.out.println("Book Name: " + bookName);
System.out.println("Author: " + author);
System.out.println("Category: " + category);
System.out.println("Book ID: " + bookId);
System.out.println("Available Copies: " + copies);
System.out.println("----------------------------");
}
}