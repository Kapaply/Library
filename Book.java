package lib;

public class Book {

    private String title;
    private String author;
    private long ISBN;
    private double price;

    public int bookamount = 0;

    public Book() {

        title = "N/A";
        author = "N/A";
        ISBN = 0;
        price = 0;

        }
    public Book(String title,String author,long ISBN,double price) {

        this.title = title;

        this.author = author;

        this.ISBN = ISBN;

        this.price = price;

        bookamount++;
        }

    public Book(Book other) {

        title = other.title;

        author = other.author;

        ISBN = other.ISBN;

        price = other.price;
    }

    public String getTitle() {

        return title;
    }

    public void setTitle(String title) {

        this.title = title;
    }

    public String getAuthor() {

        return author;
    }

    public void setAuthor(String author) {

        this.author = author;
    }

    public long getISBN() {

        return ISBN;
    }

    public void setISBN(long ISBN) {

        if(ISBN<0)

        this.ISBN = 0;

        else

        this.ISBN = ISBN;
    }

    public double getPrice() {

        return price;
    }

    public void setPrice(double price) {

        if(price<0)

        this.price = 0;

        else

        this.price = price;
    }

    public int findNumberOfCreatedBooks() {
        return bookamount;
    }

    public boolean equals(Book other) {
        if ((this.ISBN==other.ISBN)&&(this.price==other.price))
            return true;
        else 
            return false;
    }

    public String toString() {

        return "Title: " + title + "\n" + "Author: " + author + "\n" + "ISBN: " 
        + ISBN + "\n" + "Price: " + price +"$";
    }



}