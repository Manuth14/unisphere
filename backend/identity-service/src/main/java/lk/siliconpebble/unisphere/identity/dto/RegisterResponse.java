package lk.siliconpebble.unisphere.identity.dto;

import java.util.UUID;

public class RegisterResponse {

    private UUID userId;
    private String message;
    private String email;

    public RegisterResponse(UUID userId, String message, String email) {
        this.userId = userId;
        this.message = message;
        this.email = email;
    }

    public UUID getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }

    public String getEmail() {
        return email;
    }
}
