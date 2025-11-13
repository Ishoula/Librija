package LibraryManagement;
import java.io.*;
import java.util.Scanner;

public class Person {
    String name;
    int id;

    Person(String name, int id){
        this.name=name;
        this.id=id;
    }

}

class Student extends Person{
    String department;

    Student(String name, String department,int id){
        super(name, id);
        this.department=department;
    }

    public void BorrowBook(Book b){
        if(b.checkAvailability()){
            b.toggleAvailability();
            System.out.println("Borrowed!");
        }else{
            System.out.println("can't borrow");
        }
    }

}

class Staff extends Person{
    Scanner c=new Scanner(System.in);
    Staff(String name, int id){
        super(name,id);
    }

    void manageBook(Book b, boolean add){
        if(add){

            System.out.println("Enter book's name: ");
            b.setTitle(c.nextLine());
            System.out.println("Enter book's author: ");
            b.setAuthor(c.nextLine());
        }else{
            System.out.println("I don't know what's next");
        }
        
    }
}