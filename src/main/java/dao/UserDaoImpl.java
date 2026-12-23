package dao;

import model.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import exception.DataAccessException;
import jakarta.persistence.PersistenceException;
import org.hibernate.exception.ConstraintViolationException;
import org.hibernate.exception.JDBCConnectionException;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class UserDaoImpl implements UserDao {
    private static final Logger logger = LoggerFactory.getLogger(UserDaoImpl.class);

    private final SessionFactory sessionFactory;

    public UserDaoImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void create(User user) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            try  {
                session.persist(user);
                transaction.commit();

                logger.info("Создан пользователь с ID {}", user.getId());
            } catch (RuntimeException e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        } catch (ConstraintViolationException e) {
            throw new DataAccessException(
                    "Нарушение ограничения базы данных", e
            );
        } catch (JDBCConnectionException e) {
            throw new DataAccessException(
                    "Не удалось подключиться к базе данных", e
            );
        } catch (PersistenceException e) {
            throw new DataAccessException(
                    "Ошибка при создании пользователя", e
            );
        }
    }

    @Override
    public Optional<User> findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                User user = session.find(User.class, id);
                transaction.commit();
                logger.debug("Выполнен поиск пользователя с ID {}", id);
                return Optional.ofNullable(user);
            } catch (RuntimeException e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        } catch (JDBCConnectionException e) {
            throw new DataAccessException(
                    "Не удалось подключиться к базе данных", e
            );
        } catch (PersistenceException e) {
            throw new DataAccessException(
                    "Ошибка при поиске пользователя", e
            );
        }
    }

    @Override
    public List<User> findAll() {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                List<User> users = session.createQuery("FROM User ORDER BY id", User.class).getResultList();
                transaction.commit();
                logger.debug("Получено пользователей: {}", users.size());
                return users;
            } catch (RuntimeException e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        } catch (JDBCConnectionException e) {
            throw new DataAccessException(
                    "Не удалось подключиться к базе данных", e
            );
        } catch (PersistenceException e) {
            throw new DataAccessException(
                    "Ошибка при получении списка пользователей", e
            );
        }
    }

    @Override
    public void update(User user) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                session.merge(user);
                transaction.commit();

                logger.info("Обновлён пользователь с ID {}", user.getId());
            } catch (RuntimeException e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        } catch (ConstraintViolationException e) {
            throw new DataAccessException(
                    "Нарушение ограничения базы данных", e
            );
        } catch (JDBCConnectionException e) {
            throw new DataAccessException(
                    "Не удалось подключиться к базе данных", e
            );
        } catch (PersistenceException e) {
            throw new DataAccessException(
                    "Ошибка при обновлении пользователя", e
            );
        }
    }

    @Override
    public void delete(Long id) {
        try (Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                User user = session.find(User.class, id);
                if (user != null) {
                    session.remove(user);
                }

                transaction.commit();

                if (user != null) {
                    logger.info("Удалён пользователь с ID {}", id);
                }
            } catch (RuntimeException e) {
                if (transaction.isActive()) {
                    transaction.rollback();
                }
                throw e;
            }
        } catch (ConstraintViolationException e) {
            throw new DataAccessException(
                    "Нарушение ограничения базы данных", e
            );
        } catch (JDBCConnectionException e) {
            throw new DataAccessException(
                    "Не удалось подключиться к базе данных", e
            );
        } catch (PersistenceException e) {
            throw new DataAccessException(
                    "Ошибка при удалении пользователя", e
            );
        }
    }
}
