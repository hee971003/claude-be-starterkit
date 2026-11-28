package com.example.starterkit.health;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.Connection;
import javax.sql.DataSource;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * 로컬 MySQL(.env 설정) 연결을 검증한다.
 * 실행 전 MySQL 기동 및 side_project DB 존재가 필요하다.
 */
@SpringBootTest
class DatabaseConnectionTest {

  @Autowired
  private DataSource dataSource;

  @Autowired
  private JdbcTemplate jdbcTemplate;

  @Test
  void 데이터소스로_커넥션을_얻을_수_있다() throws Exception {
    try (Connection connection = dataSource.getConnection()) {
      assertThat(connection.isValid(3)).isTrue();
      assertThat(connection.getCatalog()).isEqualTo("side_project");
    }
  }

  @Test
  void SELECT_1_쿼리가_성공한다() {
    Integer result = jdbcTemplate.queryForObject("SELECT 1", Integer.class);
    assertThat(result).isEqualTo(1);
  }

  @Test
  void 커넥션_문자셋이_utf8mb4이다() {
    String charset = jdbcTemplate.queryForObject(
        "SELECT @@character_set_connection", String.class);
    assertThat(charset).isEqualTo("utf8mb4");
  }
}
