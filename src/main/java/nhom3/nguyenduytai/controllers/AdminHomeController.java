package nhom3.nguyenduytai.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.beans.factory.annotation.Autowired;
import nhom3.nguyenduytai.repositories.BookRepository;
import nhom3.nguyenduytai.repositories.UserRepository;
import nhom3.nguyenduytai.repositories.CategoryRepository;
import nhom3.nguyenduytai.repositories.OrderRepository;

@Controller
@RequestMapping("/admin")
public class AdminHomeController {

    @Autowired private BookRepository bookRepository;
    @Autowired private UserRepository userRepository;
    @Autowired private CategoryRepository categoryRepository; // Bạn cần tạo thêm Repos này
    @Autowired private OrderRepository orderRepository;       // Bạn cần tạo thêm Repos này

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalBooks", bookRepository.count());
        model.addAttribute("totalUsers", userRepository.count());
        model.addAttribute("totalCategories", categoryRepository.count());
        
        // Đếm riêng các hóa đơn đang chờ xử lý (PENDING) để Admin biết mà duyệt
        model.addAttribute("totalOrders", orderRepository.countByStatus("PENDING"));
        
        return "admin/index"; 
    }
    
}