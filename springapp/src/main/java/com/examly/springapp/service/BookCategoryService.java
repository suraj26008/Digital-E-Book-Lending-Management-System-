package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface BookCategoryService {

    BookCategory addBookCategory(BookCategory bookCategory);

    List<BookCategory> getAllBookCategories();

    Optional<BookCategory> getBookCategoryById(Long id);

    BookCategory updateBookCategory(Long id, BookCategory bookCategory);

    void deleteBookCategory(Long id);

    Page<BookCategory> getPaginatedBookCategories(int pageNumber, int pageSize);
}
