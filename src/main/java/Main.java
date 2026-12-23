import model.User;
import org.hibernate.Session;
import util.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            User user = session.find(User.class, 10L);

            System.out.println(user);
        } finally {
            HibernateUtil.shutdown();
        }
    }
}
