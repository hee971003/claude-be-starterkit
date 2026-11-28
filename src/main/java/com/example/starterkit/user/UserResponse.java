package com.example.starterkit.user;

import java.time.LocalDateTime;

/**
 * 사용자 응답 DTO. Entity를 직접 노출하지 않는다.
 */
public record UserResponse(
    Long id,
    String email,
    String name,
    LocalDateTime createdAt
) {

  public static UserResponse from(User user) {
    return new UserResponse(user.getId(), user.getEmail(), user.getName(), user.getCreatedAt());
  }
}
