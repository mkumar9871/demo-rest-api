package com.laconic.demo_rest_api.dto;


import com.laconic.demo_rest_api.entity.User;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private Long id;
    private String email;
    private String username;
    private String passwordHash;

    public UserDto(User entity) {
        this.id = entity.getId();
        this.email = entity.getEmail();
        this.username = entity.getUsername();
    }

    public User toEntity() {
        return User.builder()
                .id(this.id)
                .email(this.email)
                .username(this.username)
                .build();
    }
}
