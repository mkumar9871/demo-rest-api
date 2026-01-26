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
    private Boolean active;

    public UserDto(User entity) {
        this.id = entity.getId();
        this.email = entity.getEmail();
        this.username = entity.getUsername();
        this.active = entity.getActive();
    }

    public User toEntity() {
        return User.builder()
                .id(this.id)
                .email(this.email)
                .username(this.username)
                .active(this.active)
                .build();
    }
}