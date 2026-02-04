package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.Order;
import nhom3.nguyenduytai.entities.OrderDetail;
import nhom3.nguyenduytai.services.OrderService;
import nhom3.nguyenduytai.services.OrderDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderDetailService orderDetailService;

    // 1. Hiển thị danh sách tất cả hóa đơn
    @GetMapping
    public String listOrders(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        List<Order> orders;
        if (keyword != null) {
            orders = orderService.searchOrders(keyword);
        } else {
            orders = orderService.getAllOrders();
        }
        model.addAttribute("orders", orders);
        model.addAttribute("keyword", keyword);
        return "admin/orders/index"; // Đường dẫn tới file HTML
    }

    // 2. Xem chi tiết một hóa đơn
    @GetMapping("/view/{id}")
    public String viewOrder(@PathVariable("id") Long id, Model model) {
        Order order = orderService.getOrderById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy hóa đơn ID: " + id));
        
        List<OrderDetail> details = orderDetailService.getDetailsByOrderId(id);
        
        model.addAttribute("order", order);
        model.addAttribute("details", details);
        return "admin/orders/detail";
    }

    // 3. Cập nhật trạng thái hóa đơn (Duyệt/Hủy)
    @PostMapping("/update-status")
    public String updateStatus(@RequestParam("id") Long id, @RequestParam("status") String status) {
        orderService.updateOrderStatus(id, status);
        return "redirect:/admin/orders?success";
    }

    // 4. Xóa hóa đơn
    @GetMapping("/delete/{id}")
    public String deleteOrder(@PathVariable("id") Long id) {
        orderService.deleteOrder(id);
        return "redirect:/admin/orders";
    }
}