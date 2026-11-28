package com.example.starterkit.health;

import java.time.LocalDateTime;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class HealthRepository {

  private final JdbcTemplate jdbcTemplate;

  public HealthRepository(JdbcTemplate jdbcTemplate) {
    this.jdbcTemplate = jdbcTemplate;
  }

  /** DB 연결 확인용 쿼리. 값이 1이면 정상 */
  public Integer ping() {
    return jdbcTemplate.queryForObject("SELECT 1", Integer.class);
  }

  /** DB 서버 시각 조회 (타임존 설정 확인용) */
  public LocalDateTime findDatabaseTime() {
    return jdbcTemplate.queryForObject("SELECT NOW()", LocalDateTime.class);
  }
}
