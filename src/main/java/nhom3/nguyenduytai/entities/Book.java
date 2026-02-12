package nhom3.nguyenduytai.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "author")
    private String author;

    @Column(name = "price")
    private double price;
    
    @Column(name = "image_url") // Khớp với cột image_url trong DB của bạn
    private String imageUrl;

    @ManyToOne
    @JoinColumn(name = "category_id") // Khớp với cột category_id
    @JsonManagedReference
    private Category category;

    public Book() {}

    // Constructor đầy đủ để dùng khi thêm mới sách
    public Book(String title, String author, double price, Category category, String imageUrl) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.category = category;
        this.imageUrl = imageUrl;
    }

    // GETTERS & SETTERS
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}