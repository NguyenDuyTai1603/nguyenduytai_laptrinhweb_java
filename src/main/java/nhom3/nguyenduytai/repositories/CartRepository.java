package nhom3.nguyenduytai.repositories;

import nhom3.nguyenduytai.entities.CartItem;
import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<CartItem, Long> {
    
    // Tìm tất cả các sách trong giỏ của một User cụ thể
    List<CartItem> findByUser(User user);

    // Tìm một dòng cụ thể (cuốn sách cụ thể) trong giỏ của User đó
    // Dùng để kiểm tra xem sách đã có trong giỏ chưa để cộng dồn số lượng
    CartItem findByUserAndBookId(User user, Long bookId);

    // Xóa sạch giỏ hàng của một User (thường dùng sau khi thanh toán thành công)
    void deleteByUser(User user);
}