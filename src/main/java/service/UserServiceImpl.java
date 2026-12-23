package service;

import dao.UserDao;
import model.User;
import java.util.List;
import exception.UserNotFoundException;

public class UserServiceImpl implements UserService {
    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void createUser(User user) {
        validateUser(user);
        userDao.create(user);
    }

    @Override
    public User getUserById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Некорректный ID");
        }
        return userDao.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    @Override
    public void updateUser(User user) {
        validateUser(user);
        getUserById(user.getId());
        userDao.update(user);
    }

    @Override
    public void deleteUser(Long id) {
        getUserById(id);
        userDao.delete(id);
    }

    private void validateUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("Пользователь не может быть null");
        }
        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
        if (user.getName().length() > 100) {
            throw new IllegalArgumentException("Имя не должно превышать 100 символов");
        }
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email не может быть пустым");
        }
        if (!user.getEmail().contains("@") || user.getEmail().length() > 255) {
            throw new IllegalArgumentException("Некорректный email");
        }
        if (user.getAge() == null || user.getAge() < 0) {
            throw new IllegalArgumentException("Возраст должен быть неотрицательным");
        }
    }
}
