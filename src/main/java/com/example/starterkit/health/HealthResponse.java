package com.example.starterkit.health;

/**
 * 헬스 체크 응답 DTO. Entity를 직접 노출하지 않는다.
 */
public record HealthResponse(
    String status,
    String database,
    String databaseTime
) {
}
