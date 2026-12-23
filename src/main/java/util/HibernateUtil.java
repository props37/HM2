package util;

import exception.DataAccessException;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class HibernateUtil {
    private static final SessionFactory sessionFactory;

    private HibernateUtil() {}

    static {
        try {
            Configuration configuration = new Configuration().configure();
            String password = System.getenv("DB_PASSWORD");
            if (password == null || password.isBlank()) {
                throw new IllegalStateException(
                        "Не задана переменная окружения DB_PASSWORD"
                );
            }
            configuration.setProperty("hibernate.connection.password", password);
            sessionFactory = configuration.buildSessionFactory();
        } catch (RuntimeException e) {
            throw new DataAccessException(
                    "Не удалось инициализировать Hibernate", e
            );
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}
