package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    private static final List<BookCategory> categories = new ArrayList<>();
    private static final AtomicLong counter = new AtomicLong(1);

    @Override
    public BookCategory addBookCategory(BookCategory bookCategory) {
        bookCategory.setCategoryId(counter.getAndIncrement());
        categories.add(bookCategory);
        return bookCategory;
    }

    @Override
    public List<BookCategory> getAllBookCategories() {
        return categories;
    }

    @Override
    public Optional<BookCategory> getBookCategoryById(Long id) {
        return categories.stream()
                .filter(c -> c.getCategoryId().equals(id))
                .findFirst();
    }

    @Override
    public BookCategory updateBookCategory(Long id, BookCategory bookCategory) {
        BookCategory existing = getBookCategoryById(id).get();
        existing.setCategoryName(bookCategory.getCategoryName());
        return existing;
    }

    @Override
    public void deleteBookCategory(Long id) {
        categories.removeIf(c -> c.getCategoryId().equals(id));
    }

    @Override
    public Page<BookCategory> getPaginatedBookCategories(int pageNumber, int pageSize) {
        int start = pageNumber * pageSize;
        int end = Math.min(start + pageSize, categories.size());
        List<BookCategory> content =
                start >= categories.size() ? new ArrayList<>() : categories.subList(start, end);
        return new PageImpl<>(content, PageRequest.of(pageNumber, pageSize), categories.size());
    }
}
