package ru.bgpu.autumn.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.bgpu.autumn.models.Group;
import ru.bgpu.autumn.repositories.GroupRepository;

@Service
public class GroupService {
    @Autowired
    private GroupRepository groupRepo;

    public Group save(Group group) {
        return groupRepo.save(group);
    }
}