package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService bookCategoryService;

    @PostMapping
    public ResponseEntity<BookCategory> addBookCategory(
            @RequestBody(required = false) BookCategory bookCategory) {

        if (bookCategory == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(
                bookCategoryService.addBookCategory(bookCategory),
                HttpStatus.CREATED
        );
    }
      @GetMapping
    public ResponseEntity<List<BookCategory>> getAllBookCategories() {

        List<BookCategory> categories = bookCategoryService.getAllBookCategories();

        if (categories.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBookCategoryById(@PathVariable Long id) {

        Optional<BookCategory> category = bookCategoryService.getBookCategoryById(id);

        if (category.isEmpty()) {
            return new ResponseEntity<>("Book category not found", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(category.get(), HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updateBookCategory(
            @PathVariable Long id,
            @RequestBody BookCategory bookCategory) {

        return new ResponseEntity<>(
                bookCategoryService.updateBookCategory(id, bookCategory),
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookCategory(@PathVariable Long id) {

        bookCategoryService.deleteBookCategory(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<?> getPaginatedBookCategories(
            @PathVariable int pageNumber,
            @PathVariable int pageSize) {

        return new ResponseEntity<>(
                bookCategoryService.getPaginatedBookCategories(pageNumber, pageSize),
                HttpStatus.OK
        );
    }
}
