package dao;

import entity.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class LibraryDao {

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("DevPU");

    //student crud
    public void addStudent(Student student) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(student);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public Student getStudent(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Student.class, id);
        } finally {
            em.close();
        }
    }

    public List<Student> getAllStudents() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void updateStudent(Student student) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(student);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void deleteStudent(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            Student student = em.find(Student.class, id);
            if (student != null) {
                em.getTransaction().begin();
                em.remove(student);
                em.getTransaction().commit();
            }
        } finally {
            em.close();
        }
    }

    //book crud
    public void addBook(Book book) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(book);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public Book getBook(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Book.class, id);
        } finally {
            em.close();
        }
    }

    public List<Book> getAllBooks() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void updateBook(Book book) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(book);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void deleteBook(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            Book book = em.find(Book.class, id);
            if (book != null) {
                em.getTransaction().begin();
                em.remove(book);
                em.getTransaction().commit();
            }
        } finally {
            em.close();
        }
    }

    //bb crud
    public void addBorrowedBook(BorrowedBook borrowedBook) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(borrowedBook);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public BorrowedBook getBorrowedBook(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(BorrowedBook.class, id);
        } finally {
            em.close();
        }
    }

    public List<BorrowedBook> getAllBorrowedBooks() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT bb FROM BorrowedBook bb", BorrowedBook.class).getResultList();
        } finally {
            em.close();
        }
    }

    public void updateBorrowedBook(BorrowedBook borrowedBook) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(borrowedBook);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void deleteBorrowedBook(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            BorrowedBook borrowedBook = em.find(BorrowedBook.class, id);
            if (borrowedBook != null) {
                em.getTransaction().begin();
                em.remove(borrowedBook);
                em.getTransaction().commit();
            }
        } finally {
            em.close();
        }
    }

    //author + bio crud
    public void addAuthor(Author author) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(author);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public void addBio(Biography biography) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(biography);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    //close emf
    public void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}
