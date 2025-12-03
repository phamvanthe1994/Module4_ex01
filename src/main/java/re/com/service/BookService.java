package re.com.service;

import re.com.model.Book;

import java.util.List;

public interface BookService {
    List<Book> findAll(int pageNumber, int pageSize);

    long countAll();

    boolean save(Book book);

    Book finById(int id);

    boolean update(Book book);

    boolean delete(int id);
}
