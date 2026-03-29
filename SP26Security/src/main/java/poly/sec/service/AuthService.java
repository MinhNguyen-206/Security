package poly.sec.service;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service("auth")
public class AuthService {
	public String getUsername() {
		var auth = SecurityContextHolder.getContext().getAuthentication();
		return auth.getName();
	}
	public List<String> getRoles(){
		var auth = SecurityContextHolder.getContext().getAuthentication();
		return auth.getAuthorities().stream()
				.map(a -> a.getAuthority())
				.filter(r -> r.startsWith("ROLE_"))
				.map(r -> r.substring(5)).toList();
	}
	public boolean isAuthenticated() {
		return !this.getUsername().equals("anonymousUser");
	}
	public boolean hasAnyRole(String...rolesToCkeck) {
		var rolesA = this.getRoles();
		var rolesB = List.of(rolesToCkeck);
		return rolesA.stream().anyMatch(role -> rolesB.contains(role));
	}
	public boolean isAdmin() {
		return this.hasAnyRole("ADMIN");
	}
}
