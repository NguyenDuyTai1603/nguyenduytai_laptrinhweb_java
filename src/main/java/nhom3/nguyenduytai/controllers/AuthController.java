package nhom3.nguyenduytai.controllers;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.repositories.UserRepository;

@Controller
@RequestMapping("/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/register")
    public String registerForm() {
        return "auth/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String confirmPassword,
                           @RequestParam String role, // Nhận role từ form chọn
                           Model model) {

        // 1. Kiểm tra khớp mật khẩu
        if (!password.equals(confirmPassword)) {
            model.addAttribute("error", "Mật khẩu xác nhận không khớp!");
            return "auth/register";
        }

        // 2. Kiểm tra trùng username
        if (userRepository.findByUsername(username).isPresent()) {
            model.addAttribute("error", "Tên đăng nhập đã tồn tại!");
            return "auth/register";
        }

        // 3. Tạo User mới
        User user = new User();
        user.setUsername(username);
        
        // QUAN TRỌNG: Mã hóa mật khẩu để khớp với log "Bad credentials" lúc nãy
        user.setPassword(passwordEncoder.encode(password)); 
        
        user.setProvider("LOCAL");
        user.setRole(role); // Gán role người dùng đã chọn (ROLE_ADMIN hoặc ROLE_USER)

        userRepository.save(user);

        return "redirect:/auth/login?success";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "auth/login"; 
    }
}