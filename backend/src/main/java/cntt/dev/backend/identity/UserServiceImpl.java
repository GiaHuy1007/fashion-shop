package cntt.dev.backend.identity;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    @Override
    public UserResponse registration(UserCreateRequest request) {
        if (userRepository.existsByEmail(request.email()) || userRepository.existsByUsername(request.username())) {
            log.error("Username or Email already exists");
            throw new RuntimeException();
        }
        String hash = passwordHasher.hash(request.password());

        User user = User.registerCustomer(request.email(), hash, request.username(), request.fullName(),
                request.phone(), request.avatarUrl(), request.gender(), request.dateOfBirth());

        user = userRepository.save(user);

        return UserResponse.from(user);
    }
}
