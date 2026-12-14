package lk.siliconpebble.unisphere.identity.service;

import lk.siliconpebble.unisphere.identity.dto.LoginRequest;
import lk.siliconpebble.unisphere.identity.dto.LoginResponse;
import lk.siliconpebble.unisphere.identity.dto.RegisterRequest;
import lk.siliconpebble.unisphere.identity.dto.RegisterResponse;
import lk.siliconpebble.unisphere.identity.entity.User;
import lk.siliconpebble.unisphere.identity.entity.UserRole;
import lk.siliconpebble.unisphere.identity.exception.EmailAlreadyExistsException;
import lk.siliconpebble.unisphere.identity.repository.UserRepository;
import lk.siliconpebble.unisphere.identity.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        String normalizedEmail = request.getEmail().trim().toLowerCase(Locale.ROOT);

        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new EmailAlreadyExistsException(
                    "An account with this email already exists."
            );
        }

        User user = new User();
        user.setFirstName(request.getFirstName().trim());
        user.setLastName(request.getLastName().trim());
        user.setEmail(normalizedEmail);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(UserRole.STUDENT);
        user.setEnabled(true);

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                "User registered successfully.",
                savedUser.getEmail()
        );
    }

    @Transactional
    public LoginResponse login(LoginRequest request) {

        String normalizedEmail = request.getEmail().trim().toLowerCase(Locale.ROOT);

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(normalizedEmail, request.getPassword())
        );

        User user = userRepository.findByEmailIgnoreCase(normalizedEmail).orElseThrow(()->
                new IllegalStateException(
                        "Authenticated user not found"
                )
        );

        String accessToken = jwtService.generateAccessToken(user);

        return new LoginResponse(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getRole().name(),
                accessToken,
                jwtService.getExpiration()
        );
    }
}
