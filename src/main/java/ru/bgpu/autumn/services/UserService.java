package ru.bgpu.autumn.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.bgpu.autumn.models.User;
import ru.bgpu.autumn.models.Group; // Не забудьте импортировать Group!
import ru.bgpu.autumn.repositories.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import ru.bgpu.autumn.repositories.GroupRepository;

@Service
public class UserService {

    @Autowired 
    private UserRepository userRepository;
    @Autowired 
    private GroupRepository groupRepository;

    public Optional<User> getByLogin(String login) {
        return userRepository.getOneByLogin(login);
    }

    public User save(User user) {
        return userRepository.save(user);
    }

    public List<User> listUsers() {
        return new ArrayList<>(userRepository.findAll());
    }

    // --- Добавляем этот метод для выполнения Задания 2 ---
    public boolean hasRole(User user, String roleName) {
        if (user == null || user.getGroups() == null) return false;
        return user.getGroups().stream()
                   .anyMatch(group -> group.getName().equalsIgnoreCase(roleName));
    }
}