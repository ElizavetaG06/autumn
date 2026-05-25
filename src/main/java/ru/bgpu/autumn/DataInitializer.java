package ru.bgpu.autumn;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import ru.bgpu.autumn.models.*;
import ru.bgpu.autumn.repositories.*;
import ru.bgpu.autumn.services.GroupService;
import ru.bgpu.autumn.services.UserService;

import java.time.LocalDateTime;
import java.util.Random;

@Configuration
@Profile("dev")
public class DataInitializer {
    @Autowired
    private UserService userService;
    @Autowired
    private GroupService groupService;
    private LocalDateTime getRandomDate() {
        Random rand = new Random();
        // Генерируем случайное число дней (от 0 до 30) и вычитаем их из текущей даты
        return LocalDateTime.now()
                .minusDays(rand.nextInt(30))
                .minusHours(rand.nextInt(24));
    }

    @Bean
    public CommandLineRunner initData(UserRepository userRepo,
                                      GroupRepository groupRepo,
                                      ProductRepository productRepo,
                                      MovementRepository moveRepo) {
        return args -> {
            Random rand = new Random();

            // 1. Создаем группы
            Group admin = groupRepo.save(new Group("ADMIN"));
            Group user = groupRepo.save(new Group("USER"));
            Group storekeeper = groupRepo.save(new Group("STOREKEEPER"));

            // 2. Создаем разнообразных пользователей
            String[] names = {"Александр", "Елена", "Дмитрий", "Ольга", "Сергей"};
            String[] logins = {"alex", "elena", "dima", "olga", "serg"};

            for (int i = 0; i < names.length; i++) {
                User u = new User();
                u.setName(names[i]);
                u.setLogin(logins[i]);
                u.setPassword("pass" + rand.nextInt(1000));

                // РАСПРЕДЕЛЯЕМ РОЛИ:
                if (i == 0) {
                    u.getGroups().add(admin);      // 1-й: Администратор
                } else if (i == 1 || i == 2) {
                    u.getGroups().add(storekeeper);// 2-й и 3-й: Кладовщики
                } else {
                    u.getGroups().add(user);       // Остальные: Пользователи
                }

                userRepo.save(u);
            }

            // 3. Создаем товары
            String[] products = {"Ноутбук", "Мышь", "Клавиатура", "Монитор", "Принтер"};
            String[] categories = {"Техника", "Аксессуары", "Аксессуары", "Техника", "Офис"};

            for (int i = 0; i < products.length; i++) {
                Product p = new Product();
                p.setName(products[i]);
                p.setCategory(categories[i]);
                p.setPrice(1000.0 + rand.nextInt(50000));
                productRepo.save(p);

                // 4. Генерируем журнал перемещений для каждого товара
                // ... внутри вашего цикла создания товаров
                MovementRecord rec = new MovementRecord();
                rec.setProduct(p);
                rec.setQuantity(rand.nextInt(100) + 1);
                rec.setType(rand.nextBoolean() ? "ПОСТУПЛЕНИЕ" : "ВЫДАЧА");
                rec.setTimestamp(getRandomDate()); // <-- Устанавливаем случайную дату
                moveRepo.save(rec);
            }

            System.out.println("--- База данных заполнена реалистичными данными! ---");
        };
    }


}