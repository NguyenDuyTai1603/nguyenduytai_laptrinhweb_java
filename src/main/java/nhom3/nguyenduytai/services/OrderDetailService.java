package nhom3.nguyenduytai.services;

import nhom3.nguyenduytai.entities.OrderDetail;
import nhom3.nguyenduytai.repositories.OrderDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderDetailService {

    @Autowired
    private OrderDetailRepository orderDetailRepository;

    /**
     * Lấy danh sách tất cả sản phẩm thuộc về một mã đơn hàng
     * @param orderId ID của đơn hàng (Order)
     * @return Danh sách các OrderDetail
     */
    public List<OrderDetail> getDetailsByOrderId(Long orderId) {
        return orderDetailRepository.findByOrderId(orderId);
    }

    /**
     * Lưu chi tiết đơn hàng (Dùng khi khách hàng bấm đặt hàng)
     */
    public OrderDetail saveOrderDetail(OrderDetail orderDetail) {
        return orderDetailRepository.save(orderDetail);
    }

    /**
     * Xóa tất cả chi tiết của một đơn hàng (Dùng khi xóa đơn hàng)
     */
    public void deleteDetailsByOrderId(Long orderId) {
        List<OrderDetail> details = orderDetailRepository.findByOrderId(orderId);
        orderDetailRepository.deleteAll(details);
    }
}