package nhom3.nguyenduytai.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.repositories.UserRepository;
import java.util.Optional;
import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(String username, String password, String email) {
        // 1. Kiểm tra username đã tồn tại chưa
        if (userRepository.findByUsername(username).isPresent()) {
            return "USERNAME_EXISTS";
        }

        // 2. Tạo đối tượng User mới và set đầy đủ thuộc tính
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        
        // Thiết lập các giá trị mặc định quan trọng
        user.setRole("ROLE_USER"); // Mặc định là khách hàng
        user.setEnabled(true);      // Tài khoản được kích hoạt ngay
        user.setProvider("LOCAL");  // Đăng ký trực tiếp qua web

        try {
            userRepository.save(user);
            return "SUCCESS";
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }

    // Thêm hàm lấy danh sách User cho trang Admin
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Thêm hàm toggle trạng thái (Khóa/Mở khóa)
    public void toggleUserStatus(Long id) {
        userRepository.findById(id).ifPresent(user -> {
            user.setEnabled(!user.isEnabled());
            userRepository.save(user);
        });
    }
    
}