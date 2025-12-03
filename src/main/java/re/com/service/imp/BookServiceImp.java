package re.com.service.imp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import re.com.model.Book;
import re.com.repository.BookRepository;
import re.com.service.BookService;

import java.util.List;

@Service
public class BookServiceImp implements BookService {
    @Autowired
    private BookRepository bookRepository;

    @Override
    public long countAll() {
        return bookRepository.countAll();
    }

    @Override
    public List<Book> findAll(int pageNumber, int pageSize) {
        return bookRepository.findAll(pageNumber, pageSize);
    }

    @Override
    public boolean save(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public Book finById(int id) {
        return bookRepository.findById(id);
    }

    @Override
    public boolean update(Book book) {
        return bookRepository.save(book);
    }

    @Override
    public boolean delete(int id) {
        return bookRepository.delete(id);
    }
}
