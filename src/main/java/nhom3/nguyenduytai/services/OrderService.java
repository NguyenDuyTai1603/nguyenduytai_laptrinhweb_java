package nhom3.nguyenduytai.services;

import nhom3.nguyenduytai.entities.CartItem;
import nhom3.nguyenduytai.entities.Order;
import nhom3.nguyenduytai.entities.OrderDetail;
import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.repositories.OrderRepository;
import nhom3.nguyenduytai.repositories.OrderDetailRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional; // QUAN TRỌNG: Phải có import này

@Service
public class OrderService {

    @Autowired 
    private OrderRepository orderRepo;

    @Autowired 
    private OrderDetailRepository orderDetailRepo;

    @Autowired 
    private CartService cartService;

    // 1. Tạo đơn hàng mới từ giỏ hàng
    @Transactional
    public void createOrder(String address, User user) {
        // Lấy danh sách sản phẩm trong giỏ của User
        List<CartItem> cartItems = cartService.getCartItems(user); 
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Giỏ hàng trống!");
        }

        // Tạo Entity Order
        Order order = new Order();
        order.setUser(user); 
        order.setAddress(address);
        order.setTotalAmount(cartService.getTotalPrice(user));
        order.setStatus("PENDING");
        Order savedOrder = orderRepo.save(order);

        // Lưu từng chi tiết đơn hàng
        for (CartItem item : cartItems) {
            OrderDetail detail = new OrderDetail();
            detail.setOrder(savedOrder);
            detail.setBook(item.getBook());
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getBook().getPrice());
            orderDetailRepo.save(detail);
        }

        // Xóa giỏ hàng sau khi đặt thành công
        cartService.clearCart(user); 
    }

    // 2. Lấy tất cả hóa đơn (Cho Admin)
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // 3. Tìm kiếm hóa đơn theo từ khóa
    public List<Order> searchOrders(String keyword) {
        // Đảm bảo trong OrderRepository đã định nghĩa hàm search(keyword)
        return orderRepo.search(keyword);
    }

    // 4. Lấy hóa đơn theo ID
    public Optional<Order> getOrderById(Long id) {
        return orderRepo.findById(id);
    }

    // 5. Cập nhật trạng thái (Duyệt/Hủy đơn)
    public void updateOrderStatus(Long id, String status) {
        Order order = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng ID: " + id));
        order.setStatus(status);
        orderRepo.save(order);
    }

    // 6. Xóa hóa đơn
    public void deleteOrder(Long id) {
        orderRepo.deleteById(id);
    }
}