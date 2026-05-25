package ru.bgpu.autumn.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.bgpu.autumn.models.Group;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {
}