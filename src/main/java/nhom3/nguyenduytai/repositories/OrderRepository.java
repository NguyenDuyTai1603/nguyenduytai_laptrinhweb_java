package nhom3.nguyenduytai.repositories;

import nhom3.nguyenduytai.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    // Hàm này dùng để tìm kiếm đơn hàng (đã fix ở bước trước)
    @Query("SELECT o FROM Order o WHERE o.address LIKE %:kw% OR o.user.username LIKE %:kw%")
    List<Order> search(@Param("kw") String keyword);

    // THÊM DÒNG NÀY: Để AdminHomeController gọi được countByStatus
    long countByStatus(String status);
}