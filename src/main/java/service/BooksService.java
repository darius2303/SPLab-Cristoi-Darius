package service;

import model.ApiBook;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BooksService {
    private final Map<Long, ApiBook> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(1);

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

    public Optional<ApiBook> update(Long id, ApiBook newBook) {
        if (!storage.containsKey(id)) return Optional.empty();
        newBook.setId(id);
        storage.put(id, newBook);
        return Optional.of(newBook);
    }

    public boolean delete(Long id) {
        return storage.remove(id) != null;
    }
}
