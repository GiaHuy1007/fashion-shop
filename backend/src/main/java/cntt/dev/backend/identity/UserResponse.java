package cntt.dev.backend.identity;

import java.time.Instant;
import java.time.LocalDate;

public record UserResponse(
        String id,
        String email,
        String username,
        String fullName,
        String phone,
        String avatarUrl,
        String gender,
        LocalDate dateOfBirth,
        String role,
        String status,
        Instant createdAt,
        Instant updatedAt
) {

    public static UserResponse from(User user) {
        if (user == null) {
            return null;
        }
        return new UserResponse(
                user.getId(),
                user.getEmail(),
                user.getUsername(),
                user.getFullName(),
                user.getPhone(),
                user.getAvatarUrl(),
                user.getGender() != null ? user.getGender().name() : null,
                user.getDateOfBirth(),
                user.getRole() != null ? user.getRole().name() : null,
                user.getStatus() != null ? user.getStatus().name() : null,
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}
