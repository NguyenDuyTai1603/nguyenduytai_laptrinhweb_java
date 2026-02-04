package nhom3.nguyenduytai.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = true)
    private String password;

    private String email;
    private String provider;   // LOCAL, GOOGLE
    private String providerId; 
    private String role = "ROLE_USER"; 
    private boolean enabled = true;

    public User() {}

    // Getter & Setter cho id
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    // Getter & Setter cho username (Lỗi setUsername sẽ hết)
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    // Getter & Setter cho password
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // Getter & Setter cho email
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Getter & Setter cho role (Lỗi getRole sẽ hết)
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    // Getter & Setter cho provider
    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }

    public String getProviderId() { return providerId; }
    public void setProviderId(String providerId) { this.providerId = providerId; }

    // Getter & Setter cho enabled
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}