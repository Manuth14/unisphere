package lk.siliconpebble.unisphere.identity.controller;

import jakarta.validation.Valid;
import lk.siliconpebble.unisphere.identity.dto.LoginRequest;
import lk.siliconpebble.unisphere.identity.dto.LoginResponse;
import lk.siliconpebble.unisphere.identity.dto.RegisterRequest;
import lk.siliconpebble.unisphere.identity.dto.RegisterResponse;
import lk.siliconpebble.unisphere.identity.service.AuthService;
import org.apache.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        RegisterResponse response = authService.register(request);

        return ResponseEntity
                .status(HttpStatus.SC_CREATED)
                .body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request
    ) {
        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getCurrentUser(
            @AuthenticationPrincipal Jwt jwt) {

        Map<String,Object> user = Map.of(
                "userid", jwt.getClaimAsString("uid"),
                "email", jwt.getClaimAsString("email"),
                "role", jwt.getClaimAsString("role")
        );

        return ResponseEntity.ok(user);
    }
}
