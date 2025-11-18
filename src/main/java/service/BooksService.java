package service;

import model.Book;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class BooksService {
    private final Map<Long, Book> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public BooksService() {
        Book b = new Book(nextId(), "Noapte buna, copii!", "Radu Pavel Gheo", "978-1-23456-789-7");
        storage.put(b.getId(), b);
    }

    private Long nextId() { return idGen.getAndIncrement(); }

    public List<Book> getAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Book> getById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Book create(Book book) {
        long id = nextId();
        book.setId(id);

        if (book.getIsbn() == null || book.getIsbn().isEmpty()) {
            book.setIsbn("ISBN-" + id);
        }
        storage.put(id, book);
        return book;
    }

    public Optional<Book> update(Long id, Book newBook) {
        if (!storage.containsKey(id)) return Optional.empty();
        newBook.setId(id);
        storage.put(id, newBook);
        return Optional.of(newBook);
    }

    public boolean delete(Long id) {
        return storage.remove(id) != null;
    }
}
