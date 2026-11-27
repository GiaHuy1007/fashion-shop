package cntt.dev.backend.identity;

public interface UserService {
    UserResponse registration(UserCreateRequest request);
}
