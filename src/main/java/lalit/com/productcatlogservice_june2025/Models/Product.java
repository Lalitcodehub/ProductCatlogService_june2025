package lalit.com.productcatlogservice_june2025.Models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


//
//@Setter
//@Getter
@Entity
public class Product extends BaseModel{
    private String title;
    private double price;
    private int quantity;
    private String image;
    private String description;
    @ManyToOne(cascade = CascadeType.ALL)
    @JsonManagedReference
    private Category category;
    private Boolean isPrimeSellSpecific;
    @Enumerated(EnumType.STRING)
    private Status status;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public Status getStatus() {
        return status;
    }

    @Override
    public void setStatus(Status status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Boolean getPrimeSellSpecific() {
        return isPrimeSellSpecific;
    }

    public void setPrimeSellSpecific(Boolean primeSellSpecific) {
        isPrimeSellSpecific = primeSellSpecific;
    }
}
