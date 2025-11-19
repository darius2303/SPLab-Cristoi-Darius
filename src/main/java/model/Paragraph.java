package model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "paragraph")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Paragraph extends BaseElement {

    @Column(columnDefinition = "TEXT")
    private String text;

    public Paragraph() {}
    public Paragraph(String text) { this.text = text; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
}
