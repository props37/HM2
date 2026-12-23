import dao.UserDao;
import dao.UserDaoImpl;
import menu.ConsoleMenu;
import service.UserService;
import service.UserServiceImpl;
import util.HibernateUtil;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            UserDao userDao = new UserDaoImpl(HibernateUtil.getSessionFactory());
            UserService userService = new UserServiceImpl(userDao);
            ConsoleMenu menu = new ConsoleMenu(userService, scanner);
            menu.start();
        } finally {
            HibernateUtil.shutdown();
        }
    }
}