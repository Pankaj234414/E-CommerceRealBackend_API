package in.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import in.ecommerce.dto.UserResponseDTO;
import in.ecommerce.entity.User;
import in.ecommerce.repository.UserRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody User user) {
        User savedUser = userRepository.save(user);
        UserResponseDTO dto = new UserResponseDTO(
            savedUser.getId(), savedUser.getName(), savedUser.getEmail(), savedUser.getAccountNumber()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }
}

