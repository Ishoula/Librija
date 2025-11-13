package LibraryManagement;

abstract class LibraryUser {
    public String name;
    abstract void accessLibrary();
}

class StudentUser extends LibraryUser{

    void accessLibrary(){
        System.out.println("Which book u borrowing today: ");
        Book b=new Book();
        b.toggleAvailability();
    }
}

class StaffUser extends LibraryUser{
    void accessLibrary(){
        System.out.println();
    }
}