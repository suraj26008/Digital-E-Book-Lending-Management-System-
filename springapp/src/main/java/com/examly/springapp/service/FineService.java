package com.examly.springapp.service;

import com.examly.springapp.model.Fine;
import java.util.List;
import java.util.Optional;

public interface FineService {
    Fine addFine(Fine fine);
    List<Fine> getAllFines();
    Optional<Fine> getFineById(Long id);
    Fine updateFine(Long id, Fine fine);
    void deleteFine(Long id);
}
