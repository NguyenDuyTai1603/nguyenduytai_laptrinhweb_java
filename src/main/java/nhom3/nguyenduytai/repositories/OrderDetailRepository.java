package nhom3.nguyenduytai.repositories;

import nhom3.nguyenduytai.entities.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    // Lấy chi tiết đơn hàng theo ID hóa đơn
    List<OrderDetail> findByOrderId(Long orderId);
}