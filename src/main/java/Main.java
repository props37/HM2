import dao.UserDao;
import dao.UserDaoImpl;
import model.User;
import util.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        try {
            UserDao userDao = new UserDaoImpl(HibernateUtil.getSessionFactory());
            User user = new User("Александр", "alex@example.com", 24);
            userDao.create(user);
            System.out.println(user);
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
