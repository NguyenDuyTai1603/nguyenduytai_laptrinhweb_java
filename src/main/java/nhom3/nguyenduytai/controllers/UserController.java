package nhom3.nguyenduytai.controllers;

import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.services.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin/users") // Tất cả link trong này đều bắt đầu bằng /admin/users
public class UserController {

    private final UserService userService;

    // Inject UserService vào để sử dụng
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 1. Hiển thị danh sách người dùng
    @GetMapping
    public String listUsers(Model model) {
        List<User> users = userService.getAllUsers();
        model.addAttribute("users", users);
        return "admin/users/index"; // Trả về file HTML tại: templates/admin/user-list.html
    }

    // 2. Thay đổi trạng thái Enabled (Khóa/Mở khóa)
    @PostMapping("/toggle/{id}")
    public String toggleUserStatus(@PathVariable Long id) {
        userService.toggleUserStatus(id);
        return "redirect:/admin/users"; // Cập nhật xong quay lại trang danh sách
    }

    // 3. Xóa người dùng
    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        // Bạn cần thêm hàm delete trong UserService nếu muốn dùng tính năng này
        // userService.deleteUser(id); 
        return "redirect:/admin/users";
    }
}