package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;

import java.util.List;
import java.util.Optional;

public interface BorrowService {

    Borrow addBorrow(Borrow borrow);

    List<Borrow> getAllBorrows();

    Optional<Borrow> getBorrowById(Long id);

    Borrow updateBorrow(Long id, Borrow borrow);
}
