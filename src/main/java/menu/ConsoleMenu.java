package menu;

import java.util.NoSuchElementException;
import exception.DataAccessException;
import exception.UserNotFoundException;
import service.UserService;
import model.User;
import java.util.List;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ConsoleMenu {
    private static final Logger logger = LoggerFactory.getLogger(ConsoleMenu.class);

    private final UserService userService;
    private final Scanner scanner;

    public ConsoleMenu(UserService userService, Scanner scanner) {
        this.userService = userService;
        this.scanner = scanner;
    }

    public void start() {
        while (true) {
            printMenu();
            if (!scanner.hasNextLine()) {
                return;
            }
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> createUser();
                    case "2" -> findUserById();
                    case "3" -> showAllUsers();
                    case "4" -> updateUser();
                    case "5" -> deleteUser();
                    case "0" -> {
                        System.out.println("Завершение программы");
                        return;
                    }
                    default -> System.out.println("Некорректный выбор. Попробуйте снова");
                }
            } catch (IllegalArgumentException | UserNotFoundException e) {
                logger.warn("Ошибка пользовательского ввода: {}", e.getMessage());
                System.out.println("Ошибка: " + e.getMessage());
            } catch (DataAccessException e) {
                logger.error("Ошибка при работе с базой данных", e);
                System.out.println("Ошибка базы данных: " + e.getMessage());
            } catch (NoSuchElementException e) {
                logger.info("Ввод завершён");
                System.out.println("Ввод завершён.");
                return;
            }
        }
    }

    private void printMenu() {
        System.out.println("""
            
            --- Управление пользователями ---
            1. Создать пользователя
            2. Найти пользователя по ID
            3. Показать всех пользователей
            4. Обновить пользователя
            5. Удалить пользователя
            0. Выход
            ---------------------------------
            """);
        System.out.print("Выберите действие: ");
    }

    private void createUser() {
        System.out.print("Введите имя: ");
        String name = scanner.nextLine().trim();
        System.out.print("Введите email: ");
        String email = scanner.nextLine().trim();
        Integer age = readAge();
        User user = new User(name, email, age);
        userService.createUser(user);
        System.out.println("Пользователь успешно создан!");
        System.out.println(user);
    }

    private void findUserById() {
        Long id = readId();
        User user = userService.getUserById(id);
        System.out.println(user);
    }

    private void showAllUsers() {
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("Список пользователей пуст");
            return;
        }
        System.out.printf(
                "| %-5s | %-15s | %-25s | %-7s | %-19s |%n",
                "ID", "Имя", "Email", "Возраст", "Дата создания"
        );
        users.forEach(System.out::println);
    }

    private void updateUser() {
        Long id = readId();
        User user = userService.getUserById(id);
        System.out.println("Текущие данные пользователя:");
        System.out.println(user);
        System.out.print("Введите новое имя: ");
        String name = scanner.nextLine().trim();
        System.out.print("Введите новый email: ");
        String email = scanner.nextLine().trim();
        Integer age = readAge();
        user.setName(name);
        user.setEmail(email);
        user.setAge(age);
        userService.updateUser(user);
        System.out.println("Пользователь успешно обновлён!");
    }

    private void deleteUser() {
        Long id = readId();
        User user = userService.getUserById(id);
        System.out.println("Вы собираетесь удалить пользователя:");
        System.out.println(user);
        System.out.print("Подтвердите удаление (да/нет): ");
        String answer = scanner.nextLine().trim();
        if (answer.equalsIgnoreCase("да")) {
            userService.deleteUser(id);
            System.out.println("Пользователь успешно удалён!");
        } else {
            System.out.println("Удаление отменено");
        }
    }

    private Long readId() {
        while (true) {
            System.out.print("Введите ID пользователя: ");
            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число");
            }
        }
    }

    private Integer readAge() {
        while (true) {
            System.out.print("Введите возраст: ");
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число");
            }
        }
    }
}
