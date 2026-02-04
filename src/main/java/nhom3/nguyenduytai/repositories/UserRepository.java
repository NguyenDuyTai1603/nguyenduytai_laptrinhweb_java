package nhom3.nguyenduytai.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import nhom3.nguyenduytai.entities.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // 1. Tìm bằng Username (Dùng Optional để tránh lỗi NullPointerException)
    Optional<User> findByUsername(String username);

    // 2. Tìm bằng Email 
    Optional<User> findByEmail(String email);

    // 3. Kiểm tra tồn tại (Dùng khi Đăng ký tài khoản)
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);

    // 4. Tìm User dựa trên Provider (GOOGLE/LOCAL) và ID của Google
    Optional<User> findByProviderAndProviderId(String provider, String providerId);
}