package com.cgal.SalesManagementService.domain.dto;

import com.cgal.SalesManagementService.domain.UserType;
import com.cgal.SalesManagementService.domain.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@Getter
public class UserDto {
    private String name;
    private String contact;

    private String password;
    private UserType userType;
    private String organization;

    public UserDto(User user) {
        this.name = user.getName();
        this.contact = user.getContact();
        this.organization = user.getOrganization();
        this.userType = user.getUserType();
    }
}
