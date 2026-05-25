package ru.bgpu.autumn.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.bgpu.autumn.models.MovementRecord;
import ru.bgpu.autumn.repositories.MovementRepository;

@Service
public class MovementService {
    @Autowired
    private MovementRepository moveRepo;

    public MovementRecord save(MovementRecord record) {
        return moveRepo.save(record);
    }
}