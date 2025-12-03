package re.com.repository.imp;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import re.com.model.Book;
import re.com.repository.BookRepository;

import java.util.List;

@Repository
public class BookRepositoryImp implements BookRepository {
    @PersistenceContext
    private EntityManager em;

    @Override
    public List<Book> findAll(int pageNumber, int pageSize) {
        return em.createQuery("from Book ", Book.class)
                .setFirstResult((pageNumber - 1) * pageSize)
                .setMaxResults(pageSize)
                .getResultList();
    }

    @Override
    public long countAll() {
        return em.createQuery("select count(b) from Book b", Long.class).getSingleResult();
    }

    @Override
    public Book findById(int id) {
        return em.find(Book.class, id);
    }


    @Override
    public boolean save(Book book) {
        try {
            em.persist(book); // persist : save
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    @Transactional
    @Override
    public boolean update(Book book) {
        try {
            em.merge(book); // merge : update
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    @Transactional
    @Override
    public boolean delete(int id) {
        try {
            Book book = em.find(Book.class, id);
            em.remove(book);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
