package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.CartItem;
import nhom3.nguyenduytai.entities.User;    
import nhom3.nguyenduytai.services.CartService;
import nhom3.nguyenduytai.services.UserService;
import nhom3.nguyenduytai.repositories.CartRepository; // Thêm import này
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;
    
    @Autowired
    private UserService userService;

    @Autowired
    private CartRepository cartRepository; // Tiêm vào để dùng cho hàm xóa nhanh

    // 1. Hiển thị giỏ hàng
    @GetMapping
    public String showCart(Model model, @AuthenticationPrincipal UserDetails currentUser) {
        if (currentUser == null) {
            return "redirect:/login";
        }
        
        User user = userService.findByUsername(currentUser.getUsername())
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
        
        List<CartItem> items = cartService.getCartByUser(user);
        
        double totalPrice = items.stream()
                .filter(i -> i.getBook() != null) 
                .mapToDouble(i -> i.getBook().getPrice() * i.getQuantity())
                .sum();

        model.addAttribute("cartItems", items);
        model.addAttribute("totalPrice", totalPrice);
        return "shop/cart"; 
    }

    // 2. Thêm sản phẩm vào giỏ
    @PostMapping("/add")
    public String addToCart(@RequestParam("bookId") Long bookId, 
                            @RequestParam(value = "qty", defaultValue = "1") int qty,
                            @AuthenticationPrincipal UserDetails currentUser) {
        if (currentUser == null) return "redirect:/login";

        User user = userService.findByUsername(currentUser.getUsername()).orElseThrow();
        cartService.addBookToCart(bookId, qty, user);
        return "redirect:/cart";
    }

    // 3. Cập nhật số lượng (Tăng/Giảm)
    @PostMapping("/update")
    public String updateQuantity(@RequestParam("id") Long id, 
                                 @RequestParam("delta") int delta) {
        cartService.updateQuantity(id, delta); 
        return "redirect:/cart";
    }

    // 4. Xóa sản phẩm khỏi giỏ
    @GetMapping("/remove/{id}")
    public String removeItem(@PathVariable("id") Long id) {
        cartRepository.deleteById(id); 
        return "redirect:/cart";
    }
    
}