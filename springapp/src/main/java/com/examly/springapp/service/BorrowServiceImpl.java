package com.examly.springapp.service;

import com.examly.springapp.model.Borrow;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BorrowServiceImpl implements BorrowService {

    private static final List<Borrow> borrows = new ArrayList<>();
    private static final AtomicLong counter = new AtomicLong(1);

    @Override
    public Borrow addBorrow(Borrow borrow) {
        borrow.setBorrowId(counter.getAndIncrement());
        borrows.add(borrow);
        return borrow;
    }

    @Override
    public List<Borrow> getAllBorrows() {
        return borrows;
    }

    @Override
    public Optional<Borrow> getBorrowById(Long id) {
        return borrows.stream()
                .filter(b -> b.getBorrowId().equals(id))
                .findFirst();
    }

    @Override
    public Borrow updateBorrow(Long id, Borrow borrow) {
        Borrow existing = getBorrowById(id).get();
        existing.setBook(borrow.getBook());
        existing.setMember(borrow.getMember());
        existing.setBorrowDate(borrow.getBorrowDate());
        existing.setReturnDate(borrow.getReturnDate());
        existing.setReturned(borrow.isReturned());
        return existing;
    }
}
