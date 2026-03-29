package poly.sec.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LoginController {

    @RequestMapping("/login/form")
    public String loginForm() {
        return "login";
    }

    @RequestMapping("/login/success")
    public String loginSuccess(Model model) {
        model.addAttribute("message", "Đăng nhập thành công!");
        return "page";
    }

    @RequestMapping("/login/failure")
    public String loginFailure(Model model) {
        model.addAttribute("message", "Đăng nhập thất bại! Sai tên đăng nhập hoặc mật khẩu.");
        return "login";
    }
    @RequestMapping("/login/exit")
    public String loginExit(Model model) {
        model.addAttribute("message", "Đăng xuất thành công!");
        return "login";
    }
    @RequestMapping("/access/denied")
    public String accessDenied(Model model) {
        model.addAttribute("message", "Truy cập bị từ chối! Bạn không có quyền truy cập trang này.");
        return "accessdenied";
    }
}

