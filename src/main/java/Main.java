import dao.UserDao;
import dao.UserDaoImpl;
import exception.DataAccessException;
import menu.ConsoleMenu;
import org.hibernate.SessionFactory;
import service.UserService;
import service.UserServiceImpl;
import util.HibernateUtil;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Запуск приложения");

        try (Scanner scanner = new Scanner(System.in);
             SessionFactory sessionFactory = HibernateUtil.getSessionFactory()) {
            UserDao userDao = new UserDaoImpl(sessionFactory);
            UserService userService = new UserServiceImpl(userDao);
            ConsoleMenu menu = new ConsoleMenu(userService, scanner);
            logger.info("Приложение успешно инициализировано");
            menu.start();
        } catch (ExceptionInInitializerError e) {
            logger.error("Ошибка инициализации приложения", e);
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
        logger.info("Приложение завершило работу");
    }
}