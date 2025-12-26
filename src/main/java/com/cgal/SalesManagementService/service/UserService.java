package com.cgal.SalesManagementService.service;

import com.cgal.SalesManagementService.domain.UserType;
import com.cgal.SalesManagementService.domain.dto.LoginRequest;
import com.cgal.SalesManagementService.domain.dto.LoginResponse;
import com.cgal.SalesManagementService.domain.dto.UserDto;
import com.cgal.SalesManagementService.domain.entity.User;
import com.cgal.SalesManagementService.domain.entity.UserStatus;
import com.cgal.SalesManagementService.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
@Slf4j
public class UserService {

    private UserRepository userRepository;

    public User save(UserDto userDto) {
        try {
            return userRepository.save(new User(userDto));
        } catch (Exception e) {
            log.error(e.getMessage());
            throw new RuntimeException("Error while persisting User");
        }
    }

    public User updateStatus(String userId, String status) {
        try {
            var userStatus = UserStatus.valueOf(status);
            var existingUser = userRepository.findById(UUID.fromString(userId))
                    .orElseThrow(() -> new RuntimeException("User is not present in the system" + userId));
            existingUser.updateStatus(userStatus);
            return userRepository.save(existingUser);
        } catch (Exception e) {
            log.error("Error while updating status of a user={}", userId);
            throw new RuntimeException("Error while updating status user=" + userId);
        }
    }

    public User getUser(String userId, String status) {
        try {
            var userStatus = UserStatus.valueOf(status);
            var existingUser = userRepository.findByGuidAndStatus(UUID.fromString(userId), userStatus)
                    .orElseThrow(() -> new RuntimeException("User is not present in the system" + userId));
            existingUser.updateStatus(userStatus);
            return userRepository.save(existingUser);
        } catch (Exception e) {
            log.error("Error while updating status of a user={}", userId);
            throw new RuntimeException("Error while updating status user=" + userId);
        }
    }

    public LoginResponse processLoginRequest(LoginRequest loginRequest) {
        try {
            var user = userRepository.findByContactAndPasswordAndUserType(loginRequest.getEmail(),
                    loginRequest.getPassword(),
                    UserType.valueOf(loginRequest.getUserType()));
            if (user.isEmpty()) {
                throw new RuntimeException("User Not found");
            } else {
                return new LoginResponse(user.get().getGuid().toString(),user.get().getContact());
            }
        } catch (Exception e) {
            throw new RuntimeException("Exception while processing Login Request");
        }
    }

    public List<UserDto> findAllUsers(UserStatus status) {
        return userRepository.findAll()
                .stream()
                .filter(it->it.getStatus().equals(status))
                .map(UserDto::new)
                .toList();
    }
}
