# Backend StartKit

Spring Boot 4.1.3 + Java 21 + Spring Data JPA + MySQL 기반의 REST API 시작 템플릿입니다.
프론트엔드(React / Next.js)가 이 API를 호출하는 구조를 기본으로 합니다.

## 기술 스택

| 구분 | 사용 버전 |
|---|---|
| Spring Boot | 4.1.3 |
| Java | 21 |
| 빌드 | Gradle (Groovy DSL), Docker 빌드 시 `gradle:9-jdk21` |
| ORM | Spring Data JPA (Hibernate 7.4.x, Boot BOM 관리) |
| DB | MySQL 서버 26.10.0 (Connector/J는 Boot BOM 관리 버전) |
| 실행 | Docker / Docker Compose |

## 버전 호환성

| 항목 | 버전 | 비고 |
|---|---|---|
| Spring Boot | 4.1.3 | Spring Framework 7, Jakarta EE 11 기반 |
| Java | 21 | Boot 4 요구 최소 17 이상 충족 |
| Gradle | 9.x | Boot 4.1 플러그인 호환 (Docker 이미지 `gradle:9-jdk21`) |
| Hibernate | 7.4.x | Boot BOM이 관리 |
| MySQL Connector/J | Boot BOM 관리 버전 | 버전 직접 지정하지 않음 |
| MySQL 서버 | 26.10.0 | 로컬 환경에서 확인 (`caching_sha2_password` 인증) |
| Next.js / React | 15 / 19 | HTTP(JSON)로만 통신하므로 버전 충돌 없음 |

## 프로젝트 구조

```
src/main/java/com/example/starterkit/
├── StarterkitApplication.java
├── common/
│   ├── response/ApiResponse.java        # 공통 응답 래퍼 (success / data / error)
│   ├── exception/                       # 커스텀 예외, 에러 코드, 전역 예외 처리
│   └── config/WebConfig.java            # CORS 설정 (Next.js 연동)
└── health/                              # 헬스 체크 API (Controller → Service → Repository)
```

## 시작하기

### 1. 환경변수 설정

`.env.example`을 복사해 `.env`를 만들고 값을 채웁니다. `.env`는 git에 올라가지 않습니다.

```bash
cp .env.example .env
```

| 변수 | 설명 | 기본 예시 |
|---|---|---|
| `SERVER_PORT` | API 서버 포트 | `8088` |
| `DB_HOST` | MySQL 호스트 (로컬 실행: `127.0.0.1`) | `127.0.0.1` |
| `DB_PORT` | MySQL 포트 | `3306` |
| `DB_NAME` | 데이터베이스 이름 | `side_project` |
| `DB_USERNAME` | DB 사용자 | `root` |
| `DB_PASSWORD` | DB 비밀번호 (코드에 하드코딩하지 않음) | - |
| `CORS_ALLOWED_ORIGINS` | 허용할 프론트엔드 주소 (쉼표 구분) | `http://localhost:3000` |
| `TZ` | 타임존 | `Asia/Seoul` |

### 2. 로컬 MySQL 준비

```sql
CREATE DATABASE IF NOT EXISTS side_project CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. Docker로 실행

```bash
docker compose up --build
```

- 컨테이너 안에서는 `DB_HOST`가 `host.docker.internal`로 바뀌어 호스트의 MySQL에 접속합니다.
- 실행 로그에 Hibernate SQL이 출력됩니다 (`show-sql: true`).

### 4. 로컬에서 직접 실행 (JDK 21 필요)

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@21   # 환경에 맞게 조정
./gradlew bootRun
```

`build.gradle`이 `.env` 값을 `bootRun` / `test` 실행 환경변수로 전달합니다.

## 연결 확인

```bash
curl http://localhost:8088/api/v1/health
```

정상 응답 예시:

```json
{"success":true,"data":{"status":"UP","database":"UP","databaseTime":"2026-11-28T10:00:00"},"error":null}
```

테스트 실행 (MySQL이 떠 있어야 합니다):

```bash
./gradlew test --tests "*DatabaseConnectionTest"
```

## 운영 시 주의

- `application.yml`의 `ddl-auto: update`와 `show-sql: true`는 개발용입니다. 운영에서는 `validate` 또는 `none`과 마이그레이션 도구(Flyway 등)를 사용하세요.
- JDBC URL의 `useSSL=false`, `allowPublicKeyRetrieval=true`는 로컬 개발용입니다. 운영에서는 SSL을 켜세요.
- 운영 DB 계정은 root를 쓰지 말고, 필요한 권한만 가진 전용 계정을 만드세요.

## 프론트엔드(Next.js) 연동

- API 기본 주소: `http://localhost:8088`
- 응답 형식은 `ApiResponse<T>` (`success`, `data`, `error`)입니다.
- Next.js에서는 `NEXT_PUBLIC_API_URL=http://localhost:8088`로 주소를 관리하세요.
- 다른 주소에서 호출한다면 `CORS_ALLOWED_ORIGINS`에 추가하세요.
