package service;

import model.ApiBook;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class BooksService {
    private final Map<Long, ApiBook> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

    public BooksService() {
        ApiBook b = new ApiBook(nextId(), "Noapte buna, copii!", "Radu Pavel Gheo", "978-1-23456-789-7");
        storage.put(b.getId(), b);
    }

    private Long nextId() { return idGen.getAndIncrement(); }

    public List<ApiBook> getAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<ApiBook> getById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public ApiBook create(ApiBook apiBook) {
        long id = nextId();
        apiBook.setId(id);

        if (apiBook.getIsbn() == null || apiBook.getIsbn().isEmpty()) {
            apiBook.setIsbn("ISBN-" + id);
        }
        storage.put(id, apiBook);
        return apiBook;
    }

    public Optional<ApiBook> update(Long id, ApiBook newApiBook) {
        if (!storage.containsKey(id)) return Optional.empty();
        newApiBook.setId(id);
        storage.put(id, newApiBook);
        return Optional.of(newApiBook);
    }

    public boolean delete(Long id) {
        return storage.remove(id) != null;
    }
}
