package jm.task.core.jdbc;


import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

public class Main {

    public static void main(String[] args) {
        // реализуйте алгоритм здесь

        UserService service = new UserServiceImpl();
        service.createUsersTable();
        service.saveUser("Максим", "Бублик", (byte) 25);
        service.saveUser("Фирдус", "Ильгамович", (byte) 17);
        service.saveUser("Херсон", "Пердосович", (byte) 45);
        service.saveUser("Ильхам", "Иссы", (byte) 19);
//        service.getAllUsers();
        for (User user : service.getAllUsers()) {
            System.out.println(user);
        }
        service.cleanUsersTable();
        service.dropUsersTable();
    }
}
