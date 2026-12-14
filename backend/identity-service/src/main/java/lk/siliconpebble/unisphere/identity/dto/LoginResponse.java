package lk.siliconpebble.unisphere.identity.dto;

import java.util.UUID;

public class LoginResponse {

    private UUID userId;
    private String firstName;
    private String lastName;
    private String email;
    private String role;
    private String accessToken;
    private String tokenType;
    private long expiresIn;

    public LoginResponse(UUID userId, String firstName, String lastName, String email, String role, String accessToken, long expiresIn) {
        this.userId = userId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.role = role;
        this.accessToken = accessToken;
        this.tokenType = "Bearer";
        this.expiresIn = expiresIn;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public long getExpiresIn() {
        return expiresIn;
    }
}
