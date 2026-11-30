package kz.iitu.springlab.catalog;

import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
@CacheConfig(cacheNames = "catalogueSearch")
public class BookService {
    private final BookRepository repository;
    public BookService(BookRepository repository) { this.repository = repository; }

    @Cacheable(key = "#author == null ? 'ALL' : #author.toLowerCase()")
    public List<Book> findAll(String author) {
        return repository.findAll().stream()
                .filter(b -> author == null || b.author().toLowerCase().contains(author.toLowerCase()))
                .sorted(Comparator.comparing(Book::id)).toList();
    }
    public Optional<Book> findById(long id) { return repository.findById(id); }

    @CacheEvict(allEntries = true)
    public Book create(Book b) { return repository.save(new Book(null, b.title(), b.author(), b.year())); }

    // Variant 5: only the owner or an administrator may edit a book
    @PreAuthorize("hasRole('ADMIN') or @bookOwnership.isOwner(#id, authentication.name)")
    @CacheEvict(allEntries = true)
    public Optional<Book> update(long id, Book b) {
        return repository.findById(id).map(e -> repository.save(new Book(id, b.title(), b.author(), b.year())));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @CacheEvict(allEntries = true)
    public boolean delete(long id) { return repository.deleteById(id); }

    public BookStats stats() {
        List<Book> all = repository.findAll();
        Integer min = all.stream().map(Book::year).min(Integer::compare).orElse(null);
        Integer max = all.stream().map(Book::year).max(Integer::compare).orElse(null);
        return new BookStats(all.size(), min, max);
    }
}