package com.library.config;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.entity.Member;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {

        if (memberRepository.findByEmail("admin@library.com").isEmpty()) {
            Member admin = new Member();
            admin.setName("Admin User");
            admin.setEmail("admin@library.com");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            memberRepository.save(admin);
        }

        if (memberRepository.findByEmail("john@library.com").isEmpty()) {
            Member member = new Member();
            member.setName("John Doe");
            member.setEmail("john@library.com");
            member.setPassword(passwordEncoder.encode("john123"));
            member.setRole("ROLE_MEMBER");
            memberRepository.save(member);
        }

        if (authorRepository.count() == 0) {
            Author author1 = new Author();
            author1.setName("Robert Martin");
            author1.setEmail("robert@example.com");

            Author author2 = new Author();
            author2.setName("George Bloch");
            author2.setEmail("george@example.com");

            authorRepository.save(author1);
            authorRepository.save(author2);

            Book book1 = new Book();
            book1.setTitle("Clean Code");
            book1.setIsbn("978-0132350884");
            book1.setQuantity(5);
            book1.setAuthor(author1);

            Book book2 = new Book();
            book2.setTitle("The Clean Coder");
            book2.setIsbn("978-0137081073");
            book2.setQuantity(3);
            book2.setAuthor(author1);

            Book book3 = new Book();
            book3.setTitle("Effective Java");
            book3.setIsbn("978-0134685991");
            book3.setQuantity(4);
            book3.setAuthor(author2);

            bookRepository.save(book1);
            bookRepository.save(book2);
            bookRepository.save(book3);
        }

        System.out.println("====================================");
        System.out.println("  Sample data loaded (if not exists)");
        System.out.println("  ADMIN  → admin@library.com / admin123");
        System.out.println("  MEMBER → john@library.com  / john123");
        System.out.println("====================================");
    }
}