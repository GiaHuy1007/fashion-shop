package cntt.dev.backend.identity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Locale;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(
        name = "users",
        uniqueConstraints = {
                @UniqueConstraint(name = "uq_users_email", columnNames = "email")
        },
        indexes = {
                @Index(name = "idx_users_username", columnList = "username"),
                @Index(name = "idx_users_role_status", columnList = "role, status")
        }
)
public class User {

    @Id
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    @Column(name = "id", length = 36, nullable = false, updatable = false)
    private String id;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Column(name = "username", length = 120, nullable = false)
    private String username;

    @Column(name = "full_name", length = 120, nullable = false)
    private String fullName;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "avatar_url", length = 500)
    private String avatarUrl;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender", length = 20)
    private Gender gender;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "role", length = 20, nullable = false)
    private Role role = Role.CUSTOMER;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private Status status = Status.ACTIVE;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public boolean isActive() {
        return status == Status.ACTIVE;
    }

    public enum Gender {
        MALE,
        FEMALE,
        OTHER;

        public static Gender from(String value) {
            if (value == null || value.isBlank()) {
                return null;
            }
            return switch (value.trim().toUpperCase(Locale.ROOT)) {
                case "MALE" -> MALE;
                case "FEMALE" -> FEMALE;
                default -> OTHER;
            };
        }
    }

    public enum Role {
        CUSTOMER,
        STAFF,
        ADMIN
    }

    public enum Status {
        ACTIVE,
        LOCKED
    }

    public static User registerCustomer(String email, String passwordHash, String username, String fullName,
                                        String phone, String avatarUrl, String gender, LocalDate dateOfBirth) {
        return User.builder()
                .email(email)
                .passwordHash(passwordHash)
                .username(username)
                .fullName(fullName)
                .phone(phone)
                .avatarUrl(avatarUrl)
                .gender(Gender.from(gender))
                .dateOfBirth(dateOfBirth)
                .role(Role.CUSTOMER)
                .status(Status.ACTIVE)
                .build();
    }
}
