package model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "image_element")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class ImageElement extends BaseElement {

    private String name;

    public ImageElement() {}
    public ImageElement(String name) { this.name = name; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
