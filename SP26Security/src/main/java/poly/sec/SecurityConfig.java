package poly.sec;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import poly.sec.dao.PolyUserDetailsManager;
import poly.sec.dao.UserDAO;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Autowired
    UserDAO userDAO;

    // 0. Cơ chế mã hóa mật khẩu
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    // 1. Nguồn users — chọn 1 trong 3 bài bên dưới

    // ===== BÀI 1: InMemoryUserDetailsManager =====
//    @Bean
//    public UserDetailsService userDetailsService(PasswordEncoder pe) {
//        var pass = pe.encode("123");
//        var user1 = User.withUsername("user@gmail.com").password(pass).roles("USER").build();
//        var user2 = User.withUsername("admin@gmail.com").password(pass).roles("ADMIN").build();
//        var user3 = User.withUsername("both@gmail.com").password(pass).roles("USER", "ADMIN").build();
//        return new InMemoryUserDetailsManager(user1, user2, user3);
//    }

    // ===== BÀI 2: JdbcUserDetailsManager (database J6Security) =====
//    @Bean
//    public UserDetailsService userDetailsService(DataSource dataSource) {
//        return new JdbcUserDetailsManager(dataSource);
//    }

    // ===== BÀI 3: PolyUserDetailsManager (database J6Security2) =====
    @Bean
    public UserDetailsService userDetailsService() {
        // tạo PolyUserDetailsManager thủ công, truyền userDAO vào
        return new PolyUserDetailsManager(userDAO);
    }

    // 2. Phân quyền sử dụng
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        // Tắt CSRF và CORS
        http.csrf(config -> config.disable()).cors(config -> config.disable());

        // Phân quyền URL
        http.authorizeHttpRequests(config -> {
            config.requestMatchers("/poly/url1").authenticated();
            config.requestMatchers("/poly/url2").hasRole("USER");      // fix: đổi từ hasAuthority("USER_ROLE")
            config.requestMatchers("/poly/url3").hasRole("ADMIN");
            config.requestMatchers("/poly/url4").hasAnyRole("USER", "ADMIN");
            config.anyRequest().permitAll();
        });

        // Xử lý từ chối truy xuất
        http.exceptionHandling(error -> error.accessDeniedPage("/access/denied"));

        // Cấu hình form login
        http.formLogin(login -> {
            login.loginPage("/login/form");
            login.loginProcessingUrl("/login/check");
            login.defaultSuccessUrl("/login/success");
            login.failureUrl("/login/failure");
        });

        http.logout(config -> {
            config.logoutUrl("/logout");
            config.logoutSuccessUrl("/login/exit");
        });

        return http.build();
    }
}