package nhom3.nguyenduytai.services;
import nhom3.nguyenduytai.entities.Book;
import nhom3.nguyenduytai.entities.CartItem;
import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.repositories.CartRepository;
import nhom3.nguyenduytai.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CartService {
    @Autowired
    private CartRepository cartRepository;

    // BẠN THIẾU DÒNG NÀY:
    @Autowired
    private BookRepository bookRepository;

    public void addBookToCart(Long bookId, int quantity, User user) {
        CartItem item = cartRepository.findByUserAndBookId(user, bookId);
        
        if (item != null) {
            item.setQuantity(item.getQuantity() + quantity);
        } else {
            item = new CartItem();
            item.setUser(user);
            
            // Bây giờ biến bookRepository đã tồn tại để bạn gọi
            Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));
            item.setBook(book); 
            
            item.setQuantity(quantity);
        }
        cartRepository.save(item);
    }

    public List<CartItem> getCartByUser(User user) {
        return cartRepository.findByUser(user);
    }
    public void updateQuantity(Long cartItemId, int delta) {
        CartItem item = cartRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy món hàng"));
        int newQty = item.getQuantity() + delta;
        if (newQty > 0) {
            item.setQuantity(newQty);
            cartRepository.save(item);
        } else {
            cartRepository.delete(item); // Giảm về 0 thì xóa luôn
        }
    }
    // 1. Lấy danh sách item theo User (để phục vụ OrderService)
    public List<CartItem> getCartItems(User user) {
        return cartRepository.findByUser(user);
    }

    // 2. Tính tổng tiền của User đó
    public double getTotalPrice(User user) {
        List<CartItem> items = cartRepository.findByUser(user);
        return items.stream()
                    .mapToDouble(item -> item.getBook().getPrice() * item.getQuantity())
                    .sum();
    }

    // 3. Xóa sạch giỏ hàng của User sau khi đặt hàng xong
    public void clearCart(User user) {
        List<CartItem> items = cartRepository.findByUser(user);
        cartRepository.deleteAll(items);
    }
}
    