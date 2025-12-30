package com.cgal.SalesManagementService.domain.entity;

import com.cgal.SalesManagementService.domain.UserType;
import com.cgal.SalesManagementService.domain.dto.UserDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity
@Table(name = "users")
public class User {
    @Id
    private String guid;
    private String name;
    private String contact;
    private String password;
    @Enumerated(EnumType.STRING)
    private UserType userType;
    private String organization;

    @Enumerated(EnumType.STRING)
    private UserStatus status;

    private OffsetDateTime createdDate;

    private OffsetDateTime lastUpdatedDate;

    @ManyToMany(mappedBy = "users")
    private Set<Product> products;

    public User(UserDto userDto) {
        guid = userDto.getContact();
        name = userDto.getName();
        password = userDto.getPassword();
        userType = userDto.getUserType();
        status = UserStatus.NEW;
        contact = userDto.getContact();
        organization = userDto.getOrganization();
        createdDate = OffsetDateTime.now();
        lastUpdatedDate = OffsetDateTime.now();
        products = new HashSet<>();
    }

    public User updateStatus(UserStatus status) {
        this.status = status;
        return this;
    }
}
