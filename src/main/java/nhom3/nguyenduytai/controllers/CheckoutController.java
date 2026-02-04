package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.repositories.UserRepository;
import nhom3.nguyenduytai.services.CartService;
import nhom3.nguyenduytai.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;

@Controller
@RequestMapping("/checkout")
public class CheckoutController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String showCheckout(Model model, Principal principal) {
        // 1. Kiểm tra đăng nhập
        if (principal == null) return "redirect:/login";

        // 2. Lấy đối tượng User hiện tại
        User currentUser = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 3. Truyền currentUser vào getCartItems() - FIX LỖI 1
        var cartItems = cartService.getCartItems(currentUser);
        
        if (cartItems.isEmpty()) {
            return "redirect:/cart";
        }
        
        model.addAttribute("cartItems", cartItems);
        // Tương tự, nếu getTotalPrice cũng cần User, hãy truyền vào:
        model.addAttribute("totalPrice", cartService.getTotalPrice(currentUser));
        
        return "shop/checkout";
    }

    @PostMapping("/place-order")
    public String placeOrder(@RequestParam String address, Principal principal) {
        if (principal == null) return "redirect:/login";

        // Lấy User từ database (Dùng orElseThrow vì findByUsername trả về Optional)
        User currentUser = userRepository.findByUsername(principal.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Gọi Service với đầy đủ 2 tham số - FIX LỖI 2
        orderService.createOrder(address, currentUser); 
        
        return "redirect:/checkout/success";
    }
    
    @GetMapping("/success")
    public String success() {
        return "shop/success"; 
    }
}