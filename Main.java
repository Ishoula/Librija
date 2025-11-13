package LibraryManagement;

public class Main {
   public static void main(String[] args){
        Book b=new Book();
        b.setAuthor("Shoula");
        b.setTitle("Logic of Life");
        System.out.printf("Name:  %s written by %s",b.getTitle(),b.getAuthor());
        if(b.checkAvailability()){
            System.out.println("Is available");
        }else{
            System.out.println("Not available");
        }


        Student s=new Student("Shoula","Data analytics",27 );
        s.BorrowBook(b);
        s.BorrowBook(b);

       
   }

}

