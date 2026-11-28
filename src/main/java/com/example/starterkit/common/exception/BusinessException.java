package com.example.starterkit.common.exception;

/**
 * 비즈니스 규칙 위반을 표현하는 커스텀 예외.
 * GlobalExceptionHandler에서 ErrorCode 기준으로 HTTP 응답으로 변환된다.
 */
public class BusinessException extends RuntimeException {

  private final ErrorCode errorCode;

  public BusinessException(ErrorCode errorCode) {
    super(errorCode.getMessage());
    this.errorCode = errorCode;
  }

  public ErrorCode getErrorCode() {
    return errorCode;
  }
}
