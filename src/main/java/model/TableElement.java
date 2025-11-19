package model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "table_element")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class TableElement extends BaseElement {

    private String title;

    public TableElement() {}
    public TableElement(String title) { this.title = title; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
