package model;
import java.util.ArrayList;
public class User {
private int userId;
private String name;
private String username;
private String password;
private boolean isAdmin;
private ArrayList<Integer> borrowedBooks = new ArrayList<>();
public User(int userId, String name, String username, String password, boolean
isAdmin) {
this.userId = userId;
this.name = name;
this.username = username;
this.password = password;
this.isAdmin = isAdmin;
}
public int getuserId() { return userId; }
public String getname() { return name; }
public String getUsername() { return username; }
public String getPassword() { return password; }
public boolean getisAdmin() { return isAdmin; }
public void borrowBook(int bookId) {
borrowedBooks.add(bookId);
}
public void returnBook(int bookId) {
borrowedBooks.remove(Integer.valueOf(bookId));
}
}