package com.example.starterkit.health;

import com.example.starterkit.common.exception.BusinessException;
import com.example.starterkit.common.exception.ErrorCode;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class HealthService {

  private final HealthRepository healthRepository;

  public HealthService(HealthRepository healthRepository) {
    this.healthRepository = healthRepository;
  }

  @Transactional(readOnly = true)
  public HealthResponse checkHealth() {
    Integer ping = healthRepository.ping();
    if (ping == null || ping != 1) {
      throw new BusinessException(ErrorCode.INTERNAL_ERROR);
    }
    return new HealthResponse("UP", "UP", healthRepository.findDatabaseTime().toString());
  }
}
