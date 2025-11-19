package model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "book")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Book extends Section {

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "book_author",
            joinColumns = @JoinColumn(name = "book_id"),
            inverseJoinColumns = @JoinColumn(name = "author_id")
    )
    private List<Author> authors = new ArrayList<>();

    public Book() { super(); }

    public Book(String title) { super(title); }

    public List<Author> getAuthors() { return authors; }

    public void addAuthor(Author author) {
        if (!authors.contains(author)) {
            authors.add(author);
            author.getBooks().add(this);
        }
    }

    public void removeAuthor(Author author) {
        if (authors.remove(author)) {
            author.getBooks().remove(this);
        }
    }
}
