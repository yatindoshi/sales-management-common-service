package com.cgal.SalesManagementService.repository;

import com.cgal.SalesManagementService.domain.UserType;
import com.cgal.SalesManagementService.domain.entity.User;
import com.cgal.SalesManagementService.domain.entity.UserStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByGuidAndStatus(String id, UserStatus status);

    Optional<User> findByContactAndPasswordAndUserType(String contact, String password, UserType userType);
}
