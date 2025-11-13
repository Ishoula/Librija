package LibraryManagement;
public class Book{
    private String title;
    private String author;
    private boolean isAvailable=true;

    public void setTitle(String title){
        this.title=title;
    }

    public void setAuthor(String author){
        this.author=author;
    }

    public void toggleAvailability(){
        this.isAvailable=!this.isAvailable;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public boolean checkAvailability(){
        return isAvailable;
    }


}

