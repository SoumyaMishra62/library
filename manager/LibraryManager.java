package manager;
import java.util.*;
import model.Book;
import model.User;
public class LibraryManager {
private ArrayList<Book> books = new ArrayList<Book>();
private ArrayList<User> users = new ArrayList<User>();
public void addBook(Book book) {
books.add(book);
}
public void addUser(User user) {
users.add(user);
}
public Book getBookById(int id) {
for (Book b : books) {
if (b.getBookId() == id) {
return b;
}
}
return null;
}
public User getUserByID(int id) {
for (User u : users) {
if (u.getuserId() == id) {
return u;
}
}
return null;
}
public void viewAllBooks() {
if (books.isEmpty()) {
System.out.println("No books available.");
} else {
for (Book b : books) {
System.out.println(b.getTitle());
}
}
}
public ArrayList<User> getAllUsers() {
return users;
}
public void searchBookBytitle(String k) {
String keyword = k.toLowerCase();
boolean found = false;
for (Book b : books){
String bTitle = b.getTitle().toLowerCase();
if(bTitle.contains(keyword)){
System.out.println(b);
found = true;
}
}
if(!found){
System.out.println("Book Not Found");
}
}
public void borrowBook(int bookID, int userID){
Book b = getBookById(bookID);
User u = getUserByID(userID);
if(u != null && b != null && b.getCopies() > 0){
b.decreaseCopies();
u.borrowBook(bookID);
System.out.println("Book Borrowed Successfully");
} else {
System.out.println("Book Not Found or User Not Found or No Copies");
}
}
public void returnBook(int bookID, int userID){
Book b = getBookById(bookID);
User u = getUserByID(userID);
if(u != null && b != null){
b.increaseCopies();
u.returnBook(bookID);
System.out.println("Book Returned Successfully");
} else {
System.out.println("Invalid Book or User ID");
}
}
}