package com.splitfare.backend.user.dto;
import java.time.Instant;

public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private String passwordHash;
    private Instant createdAt;
    private Instant updatedAt;
}
