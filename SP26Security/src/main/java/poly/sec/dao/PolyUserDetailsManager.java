package poly.sec.dao;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

// Không có annotation — tránh Spring tự đăng ký thành bean UserDetailsService
public class PolyUserDetailsManager implements UserDetailsService {

    private final UserDAO dao;

    // Constructor để SecurityConfig inject UserDAO vào
    public PolyUserDetailsManager(UserDAO dao) {
        this.dao = dao;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        poly.sec.entity.User user = dao.findById(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng: " + username));

        String password = user.getPassword();
        String[] roles = user.getUserRoles().stream()
                .map(ur -> ur.getRole().getId().substring(5))
                .toList()
                .toArray(new String[0]);

        System.out.println("DEBUG password: " + password);
        System.out.println("DEBUG roles: " + java.util.Arrays.toString(roles));

        return org.springframework.security.core.userdetails.User
                .withUsername(username)
                .password(password)
                .roles(roles)
                .build();
    }
}