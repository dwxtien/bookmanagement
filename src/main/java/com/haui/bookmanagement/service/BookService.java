package com.haui.bookmanagement.service;


import com.haui.bookmanagement.entity.Book;
import com.haui.bookmanagement.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
@Autowired
    private BookRepository bookRepository;

public Page<Book> getBooks(int page, int pageSize){
    return bookRepository.findAll(PageRequest.of(page,pageSize));
}
}
