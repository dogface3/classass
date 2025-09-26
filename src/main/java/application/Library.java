package application;

import dao.LibraryDao;
import entity.*;

import java.time.LocalDate;

public class Library {
    public static void main(String[] args){
        LibraryDao dao = new LibraryDao();

        // authors + bios
        Author author1 = new Author();
        author1.setName("a1");

        Biography bio1 = new Biography();
        bio1.setText("text1");
        bio1.setAuthor(author1);

        author1.setBiography(bio1);

        dao.addAuthor(author1);
        dao.addBio(bio1);
        System.out.println("author and bio inserted succesfully");


        //books
        EBook ebook = new EBook();
        ebook.setTitle("title1");

        PrintedBook pbook = new PrintedBook();
        pbook.setTitle("title2");

        dao.addBook(ebook);
        dao.addBook(pbook);
        System.out.println("books inserted succesfully");


        //students
        Student student1 = new Student();
        student1.setName("st1");

        Student student2 = new Student();
        student2.setName("st2");

        dao.addStudent(student1);
        dao.addStudent(student2);
        System.out.println("students inserted successfully");


        //bb
        BorrowedBook bb1 = new BorrowedBook();
        bb1.setStudent(student1);
        bb1.setBook(ebook);
        bb1.setBorrowDate(LocalDate.now());

        BorrowedBook bb2 = new BorrowedBook();
        bb2.setStudent(student2);
        bb2.setBook(pbook);
        bb2.setBorrowDate(LocalDate.now());

        dao.addBorrowedBook(bb1);
        dao.addBorrowedBook(bb2);
        System.out.println("borrowed books inserted successfully");


    }
}
