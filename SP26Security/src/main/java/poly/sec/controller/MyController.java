package poly.sec.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import poly.sec.service.AuthService;

@Controller
public class MyController {
	@Autowired
	AuthService authService;
	
	@RequestMapping("/")
	public String home(Model model) {
		model.addAttribute("message", "@/ => home()");
		System.out.println(authService.getUsername());
		return "page";
	}
	
	@RequestMapping("/poly/url0")
	public String method0(Model model) {
		model.addAttribute("message", "@/poly/url0 => method0()");
		return "page";
	}
	@PreAuthorize("isAuthenticated()")
	@RequestMapping("/poly/url1")
	public String method1(Model model) {
		var auth = SecurityContextHolder.getContext().getAuthentication();
		System.out.println(auth.getName());
		System.out.println(auth.getAuthorities());
		
		model.addAttribute("message", "@/poly/url1 => method1()");
		return "page";
	}
	@PreAuthorize("hasAuthority('ROLE_USER')")
	@RequestMapping("/poly/url2")
	public String method2(Model model) {
		model.addAttribute("message", "@/poly/url2 => method2()");
		return "page";
	}
	
	@RequestMapping("/poly/url3")
	public String method3(Model model) {
		model.addAttribute("message", "@/poly/url3 => method3()");
		return "page";
	}
	
	@RequestMapping("/poly/url4")
	public String method4(Model model) {
		model.addAttribute("message", "@/poly/url4 => method4()");
		return "page";
	}
}
