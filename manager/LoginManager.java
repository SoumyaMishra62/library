package manager;
import java.util.*;
import model.User;
public class LoginManager {
public User login(String username, String password, ArrayList<User> users) {
for (User u : users) {
if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
return u;
}
}
return null;
}
}