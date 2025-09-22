package M02prac02;

import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private final List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }

    public boolean removeUser(String email) {
        User found = findByEmail(email);
        if (found != null) {
            users.remove(found);
            return true;
        }
        return false;
    }

    public boolean updateUser(String currentEmail, String newName, String newEmail, String newRole) {
        User found = findByEmail(currentEmail);
        if (found == null) return false;

        // KISS: простое обновление переданных полей
        if (newName  != null) found.setName(newName);
        if (newEmail != null) found.setEmail(newEmail);
        if (newRole  != null) found.setRole(newRole);
        return true;
    }

    public void listUsers() {
        if (users.isEmpty()) {
            System.out.println("(список пуст)");
            return;
        }
        for (User u : users) {
            System.out.println(u);
        }
    }

    private User findByEmail(String email) {
        for (User u : users) {
            if (u.getEmail().equals(email)) return u;
        }
        return null;
    }
}
