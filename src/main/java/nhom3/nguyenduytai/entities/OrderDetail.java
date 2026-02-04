package nhom3.nguyenduytai.entities;

import jakarta.persistence.*;

@Entity
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;
    private Double price;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order; // Trường này quan trọng nhất

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    // --- Getter và Setter cho 'order' (Đây là thứ bạn đang thiếu) ---
    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    // Các Getter/Setter khác cho id, quantity, price, book...
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
}