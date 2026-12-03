class Book {
    private boolean status;
    private String title;
    String author;
    String isbn;
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.status=true;
    }
    
    public boolean borrow() {
        if(isAvailable()){
            status = false;
            return true;
        }
        return false;
    }
    
    public boolean returnBook() {
        if(isAvailable()){
            return false;
        }
        status = true;
        return true;
    }
    
    public boolean isAvailable() {
        return status == true;
    }
    
    public String getInfo() {
        return this.title+" by "+this.author+" ("+this.isbn+") -"+(status==true?"Available":"Borrowed");
    }
    public static void main(String[] args){
      Book obj = new Book("The Pragmatic Programmer", "David Thomas", "978-0135957059");
      System.out.println(obj.getInfo());
      System.out.println(obj.isAvailable());
      System.out.println(obj.borrow());
      System.out.println(obj.isAvailable());
      System.out.println(obj.getInfo());
    }
}