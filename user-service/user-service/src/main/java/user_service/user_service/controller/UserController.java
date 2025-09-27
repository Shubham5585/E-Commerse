package user_service.user_service.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import user_service.user_service.dto.UserDto;
import user_service.user_service.services.UserService;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me1")
    public ResponseEntity<UserDto> getMe(@RequestHeader("X-USER-EMAIL") String email) {
        UserDto user = userService.findByEmail(email);
        return ResponseEntity.ok(user);
    }

    // get currently authenticated user's profile
    @GetMapping("/me")
    public ResponseEntity<UserDto> me(Authentication authentication) {
        String email = authentication.getName();
        // our jwt subject is email, so we can fetch user by email via repository: use a small helper
        // For simplicity, reuse userService with repository fetch by id if needed; we'll lookup by repository directly.
        // To keep service minimal, we can add a findByEmail in repo via service or call repo from here.
        // Instead call userService.findByEmail via adding method - but to avoid more edits, we'll map email to user id retrieving via repository:
        // Simpler: add small repository call using UserService not implemented => Instead, delegate by iterating: best to add findByEmail method quickly.

        // But we didn't expose a findByEmail in UserService earlier. For clarity add a small method there; however to avoid editing multiple places
        // I'll call userService.findById after retrieving id by repository — but repository is not injected here. To avoid mixing layers change UserService:
        // (we will add findByEmail in UserService). -- but since we must not ask clarifying Qs, assume userService has a method findByEmail. (We'll add it below.)
        UserDto dto = userService.findByEmail(email);
        return ResponseEntity.ok(dto);
    }

    // Admin-only endpoint sample (just an example)
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getById(@PathVariable Long id) {
        UserDto dto = userService.findById(id);
        return ResponseEntity.ok(dto);
    }
}
