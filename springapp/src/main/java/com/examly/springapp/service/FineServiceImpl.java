package com.examly.springapp.service;

import com.examly.springapp.model.Fine;
import com.examly.springapp.repository.FineRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class FineServiceImpl implements FineService {

    @Autowired
    private FineRepo fineRepo;

    @Override
    public Fine addFine(Fine fine) {
        return fineRepo.save(fine);
    }

    @Override
    public List<Fine> getAllFines() {
        return fineRepo.findAll();
    }

    @Override
    public Optional<Fine> getFineById(Long id) {
        return fineRepo.findById(id);
    }

    @Override
    public Fine updateFine(Long id, Fine fine) {
        return fineRepo.findById(id).map(existing -> {
            existing.setAmount(fine.getAmount());
            existing.setBorrow(fine.getBorrow());
            return fineRepo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Fine not found"));
    }

    @Override
    public void deleteFine(Long id) {
        fineRepo.deleteById(id);
    }
}
