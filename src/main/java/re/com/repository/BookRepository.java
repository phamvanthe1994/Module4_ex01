package re.com.repository;

import re.com.model.Book;

import java.util.List;

public interface BookRepository {
    List<Book> findAll(int pageNumber, int pageSize);

    long countAll();

    Book findById(int id);

    boolean save(Book book);

    boolean update(Book book);

    boolean delete(int id);
}
