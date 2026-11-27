package cntt.dev.backend.identity;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record UserCreateRequest(
        @NotBlank @Email String email,
        @NotBlank @Size(min = 8, max = 50) String password,
        @NotBlank @Size(min = 8, max = 120) String username,
        @NotBlank @Size(min = 8, max = 120)String fullName,
        @NotBlank @Size(min = 10, max = 20)String phone,
        @Size(max = 500) String avatarUrl,
        @NotBlank String gender,
        @NotNull LocalDate dateOfBirth
) {
}
