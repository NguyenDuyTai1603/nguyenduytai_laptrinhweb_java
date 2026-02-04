package nhom3.nguyenduytai.services;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import nhom3.nguyenduytai.entities.User;
import nhom3.nguyenduytai.repositories.UserRepository;

import java.util.Collections;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final UserRepository userRepository;

    public CustomOAuth2UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest request) throws OAuth2AuthenticationException {
        // 1. Lấy thông tin cơ bản từ Google
        OAuth2User oauth2User = super.loadUser(request);
        
        String email = oauth2User.getAttribute("email"); 
        String provider = request.getClientRegistration().getRegistrationId();
        String providerId = oauth2User.getAttribute("sub"); // Google dùng 'sub' làm ID duy nhất

        // 2. Kiểm tra/Lưu user vào Database
        User user = userRepository.findByUsername(email) 
            .orElseGet(() -> {
                User newUser = new User();
                newUser.setUsername(email); 
                newUser.setEmail(email);
                newUser.setProvider(provider.toUpperCase());
                newUser.setProviderId(providerId);
                newUser.setEnabled(true);
                newUser.setRole("ROLE_USER"); // Mặc định là USER
                return userRepository.save(newUser);
            });

        // 3. QUAN TRỌNG: Trả về đối tượng có chứa Quyền (Role) để hết lỗi 403
        return new DefaultOAuth2User(
            Collections.singleton(new SimpleGrantedAuthority(user.getRole())), // Gán Role từ DB vào đây
            oauth2User.getAttributes(),
            "name" // Hoặc "email" tùy theo thuộc tính định danh bạn muốn dùng
        );
    }
}