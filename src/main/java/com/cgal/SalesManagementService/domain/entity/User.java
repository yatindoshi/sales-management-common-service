package com.cgal.SalesManagementService.domain.entity;

import com.cgal.SalesManagementService.domain.UserType;
import com.cgal.SalesManagementService.domain.dto.UserDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity
@Table(name = "users")
public class User {
    @Id
    private UUID guid;
    private String fullName;
    private String contact;
    private String password;
    @Enumerated(EnumType.STRING)
    private UserType userType;
    private String organization;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    private OffsetDateTime createdDate;

    private OffsetDateTime lastUpdatedDate;

    public User(UserDto userDto) {
        guid = UUID.randomUUID();
        fullName = userDto.getName();
        password = userDto.getPassword();
        userType = userDto.getUserType();
        status = UserStatus.NEW;
        contact = userDto.getEmail();
        organization = userDto.getOrganization();
        createdDate = OffsetDateTime.now();
        lastUpdatedDate = OffsetDateTime.now();
    }

    public User updateStatus(UserStatus status) {
        this.status = status;
        return this;
    }
}
