package model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "section")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Section extends BaseElement {

    private String title;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "child_order") // keeps order of children
    private List<BaseElement> children = new ArrayList<>();

    public Section() {}

    public Section(String title) {
        this.title = title;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public List<BaseElement> getChildren() { return children; }

    public void add(BaseElement element) {
        element.setParent(this);
        children.add(element);
    }

    public void remove(BaseElement element) {
        children.remove(element);
        element.setParent(null);
    }
}
