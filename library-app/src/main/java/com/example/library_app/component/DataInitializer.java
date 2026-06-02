package com.example.library_app.component;

import com.example.library_app.model.Book;
import com.example.library_app.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);
    private final BookRepository bookRepository;

    public DataInitializer(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public void run(String... args) {
        logger.info("Actuator endpoints available at: /actuator/health, /actuator/info, /actuator/metrics");

        logger.info("Initializing test data for library...");

        bookRepository.save(new Book(null, "1984", "Джордж Орвелл", "978-0451524935", 1949));
        bookRepository.save(new Book(null, "Кобзар", "Тарас Шевченко", "978-9660383470", 1840));
        bookRepository.save(new Book(null, "Тіні забутих предків", "Михайло Коцюбинський", "978-9660362673", 1911));

        logger.info("Test data initialized successfully. Added {} books", bookRepository.findAll().size());
    }
}
