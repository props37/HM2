import dao.UserDao;
import dao.UserDaoImpl;
import exception.DataAccessException;
import menu.ConsoleMenu;
import org.hibernate.SessionFactory;
import service.UserService;
import service.UserServiceImpl;
import util.HibernateUtil;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in);
             SessionFactory sessionFactory = HibernateUtil.getSessionFactory()) {
            UserDao userDao = new UserDaoImpl(sessionFactory);
            UserService userService = new UserServiceImpl(userDao);
            ConsoleMenu menu = new ConsoleMenu(userService, scanner);
            menu.start();
        } catch (ExceptionInInitializerError e) {
            if (e.getCause() instanceof DataAccessException cause) {
                System.err.println(cause.getMessage());
                if (cause.getCause() instanceof IllegalStateException reason) {
                    System.err.println(reason.getMessage());
                }
                System.exit(1);
            } else {
                throw e;
            }
        }
    }
}