import dao.UserDao;
import dao.UserDaoImpl;
import model.User;
import service.UserService;
import service.UserServiceImpl;
import util.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        try {
            UserDao userDao = new UserDaoImpl(HibernateUtil.getSessionFactory());
            UserService userService = new UserServiceImpl(userDao);

            User user = new User("Иван", "ivan@example.com", 25);
            userService.createUser(user);

            User foundUser = userService.getUserById(user.getId());
            System.out.println(foundUser);

            foundUser.setAge(30);
            userService.updateUser(foundUser);

            userService.getAllUsers().forEach(System.out::println);

            userService.deleteUser(foundUser.getId());
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
