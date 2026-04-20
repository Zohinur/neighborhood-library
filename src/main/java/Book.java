public class Book {
    public int id;
    public String isbn;
    public String title;
    public boolean isCheckedOut;
    public String checkedOutto;

    public Book(int id,String isbn, String title, boolean isCheckedOut, String checkedOutto ){
        this.id = id;
        this.isbn = isbn;
        this.title = title;
        this.isCheckedOut = isCheckedOut;
        this.checkedOutto = checkedOutto;

    }
    public void CheckedOut(String name) {
         this.isCheckedOut = true;
         this.checkedOutto = name;
    }

}
