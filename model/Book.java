package model;
public class Book {
private int bookId;
private String title;
private String author;
private String publisher;
private int year;
private int copies;
public Book(int bookId, String title, String author, String publisher, int year, int
copies) {
this.bookId = bookId;
this.title = title;
this.author = author;
this.publisher = publisher;
this.year = year;
this.copies = copies;
}
public int getBookId() { return bookId; }
public String getTitle() { return title; }
public String getAuthor() { return author; }
public String getPublisher() { return publisher; }
public int getYear() { return year; }
public int getCopies() { return copies; }
public void decreaseCopies() {
if (copies > 0) copies--;
}
public void increaseCopies() {
copies++;
}
@Override
public String toString() {
return bookId + " - " + title + " by " + author + " (" + year + ") | Copies: " +
copies;
}
}