package com.library.management.config;

import com.library.management.entity.Book;
import com.library.management.entity.User;
import com.library.management.enums.Role;
import com.library.management.repository.BookRepository;
import com.library.management.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataSeeder {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    @Bean
    public CommandLineRunner seedData() {
        return args -> {

            // Insert users only if database is empty
            if (userRepository.count() == 0) {

                User member1 = new User();
                member1.setName("Praveen");
                member1.setEmail("praveen@gmail.com");
                member1.setRole(Role.MEMBER);

                User member2 = new User();
                member2.setName("Rahul");
                member2.setEmail("rahul@gmail.com");
                member2.setRole(Role.MEMBER);

                User librarian = new User();
                librarian.setName("Admin");
                librarian.setEmail("admin@library.com");
                librarian.setRole(Role.LIBRARIAN);

                userRepository.save(member1);
                userRepository.save(member2);
                userRepository.save(librarian);
            }

            // Insert books only if database is empty
            if (bookRepository.count() == 0) {

                saveBook("Clean Code", "Robert C. Martin", "ISBN001", 3);
                saveBook("Effective Java", "Joshua Bloch", "ISBN002", 2);
                saveBook("Head First Java", "Kathy Sierra", "ISBN003", 4);
                saveBook("Java: The Complete Reference", "Herbert Schildt", "ISBN004", 2);
                saveBook("Design Patterns", "Erich Gamma", "ISBN005", 1);
                saveBook("The Pragmatic Programmer", "Andrew Hunt", "ISBN006", 3);
                saveBook("Spring in Action", "Craig Walls", "ISBN007", 2);
                saveBook("Database System Concepts", "Abraham Silberschatz", "ISBN008", 1);
                saveBook("Introduction to Algorithms", "Thomas H. Cormen", "ISBN009", 2);
                saveBook("Refactoring", "Martin Fowler", "ISBN010", 1);
            }
        };
    }

    private void saveBook(
            String title,
            String author,
            String isbn,
            int copies) {

        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setIsbn(isbn);
        book.setTotalCopies(copies);
        book.setAvailableCopies(copies);

        bookRepository.save(book);
    }
}