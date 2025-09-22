package M02prac02;

public class Main {
    public static void main(String[] args) {
        UserManager manager = new UserManager();

        manager.addUser(new User("Айжан", "aijan@example.com", "Admin"));
        manager.addUser(new User("Бек",   "bek@example.com",   "User"));

        System.out.println("После добавления:");
        manager.listUsers();

        boolean updated = manager.updateUser("bek@example.com", "Бекзат", "bekzat@example.com", "Admin");
        System.out.println("\nПосле обновления (успех: " + updated + "):");
        manager.listUsers();

        boolean removed = manager.removeUser("aijan@example.com");
        System.out.println("\nПосле удаления (успех: " + removed + "):");
        manager.listUsers();
    }
}
