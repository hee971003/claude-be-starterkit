package com.example.starterkit.user;

import com.example.starterkit.common.response.ApiResponse;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

  private final UserService userService;

  public UserController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping
  public ApiResponse<List<UserResponse>> findAll() {
    return ApiResponse.ok(userService.findAll());
  }

  @GetMapping("/{id}")
  public ApiResponse<UserResponse> findById(@PathVariable Long id) {
    return ApiResponse.ok(userService.findById(id));
  }
}
