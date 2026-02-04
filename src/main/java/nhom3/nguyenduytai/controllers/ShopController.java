package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.CartItem;
import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.services.BookService;
import nhom3.nguyenduytai.services.CartService;
import nhom3.nguyenduytai.services.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/shop")
public class ShopController {

    private final BookService bookService;
    private final CartService cartService;
    private final UserService userService;

    // Inject các Service vào Constructor
    public ShopController(BookService bookService, CartService cartService, UserService userService) {
        this.bookService = bookService;
        this.cartService = cartService;
        this.userService = userService;
    }

    @GetMapping
    public String index(Model model, @AuthenticationPrincipal UserDetails currentUser) {
        // 1. Lấy danh sách tất cả sách để hiển thị ở grid
        model.addAttribute("books", bookService.getAllBooks());
        
        // 2. Xử lý giỏ hàng ở Sidebar nếu người dùng đã đăng nhập
        if (currentUser != null) {
            User user = userService.findByUsername(currentUser.getUsername()).orElse(null);
            
            if (user != null) {
                List<CartItem> cartItems = cartService.getCartByUser(user);
                
                // Tính tổng tiền
                double totalPrice = cartItems.stream()
                        .filter(item -> item.getBook() != null)
                        .mapToDouble(item -> item.getBook().getPrice() * item.getQuantity())
                        .sum();
                
                // Đẩy dữ liệu ra Model để HTML (Thymeleaf) đọc được
                model.addAttribute("cartItems", cartItems);
                model.addAttribute("totalPrice", totalPrice);
            }
        } else {
            // Nếu chưa đăng nhập, đảm bảo các biến không bị null để tránh lỗi Thymeleaf
            model.addAttribute("cartItems", List.of());
            model.addAttribute("totalPrice", 0);
        }

        return "shop/index"; // Đường dẫn đến file HTML của bạn (templates/shop/index.html)
    }
}