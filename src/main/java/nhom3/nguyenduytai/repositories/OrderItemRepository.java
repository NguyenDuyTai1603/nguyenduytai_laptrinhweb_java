package nhom3.nguyenduytai.repositories;
import nhom3.nguyenduytai.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    // Tìm tất cả chi tiết món hàng thuộc về một đơn hàng cụ thể
    List<OrderItem> findByOrderId(Long orderId);
}