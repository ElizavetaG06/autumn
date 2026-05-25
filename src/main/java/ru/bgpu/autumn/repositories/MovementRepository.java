package ru.bgpu.autumn.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.bgpu.autumn.models.MovementRecord;

@Repository
public interface MovementRepository extends JpaRepository<MovementRecord, Long> {
}