package com.examly.springapp.controller;

import com.examly.springapp.model.Borrow;
import com.examly.springapp.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping
    public ResponseEntity<Borrow> addBorrow(@RequestBody Borrow borrow) {
        return new ResponseEntity<>(borrowService.addBorrow(borrow), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Borrow>> getAllBorrows() {
        return new ResponseEntity<>(borrowService.getAllBorrows(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Borrow> getBorrowById(@PathVariable Long id) {
        Optional<Borrow> borrow = borrowService.getBorrowById(id);
        return new ResponseEntity<>(borrow.get(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Borrow> updateBorrow(
            @PathVariable Long id,
            @RequestBody Borrow borrow) {
        return new ResponseEntity<>(borrowService.updateBorrow(id, borrow), HttpStatus.OK);
    }
}
