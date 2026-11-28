package com.example.starterkit.common.response;

/**
 * 공통 API 응답 래퍼. 프론트엔드 ApiResponse<T> 타입과 동일한 구조를 유지한다.
 */
public record ApiResponse<T>(
    boolean success,
    T data,
    ErrorBody error
) {

  public static <T> ApiResponse<T> ok(T data) {
    return new ApiResponse<>(true, data, null);
  }

  public static ApiResponse<Void> fail(String code, String message) {
    return new ApiResponse<>(false, null, new ErrorBody(code, message));
  }

  public record ErrorBody(String code, String message) {
  }
}
