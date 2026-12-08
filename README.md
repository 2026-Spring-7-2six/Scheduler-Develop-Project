# Scheduler Project

사용자, 일정 및 댓글을 관리하는 Spring Boot 기반 일정 관리 REST API 프로젝트.

일정과 사용자에 대한 CRUD 기능을 구현하고, 회원가입 및 로그인 기능을 통해 사용자 인증과 권한 관리를 적용하였음.

이후 예외 처리, 비밀번호 암호화, 댓글 관리 및 페이징 기능을 추가하여 확장함.

## 개발 환경

- **Language:** Java 17
- **Framework:** Spring Boot 4.2.0
- **Build Tool:** Gradle 9.9.2
- **Database:** MySQL
- **ORM:** Spring Data JPA
- **Authentication:** HttpSession
- **Password Encryption:** BCrypt

## 프로젝트 기능

### Lv1. 일정 관리

일정 생성, 조회, 수정 및 삭제 기능 구현

- 일정 생성 및 데이터베이스 저장
- 전체 일정 조회 및 수정일 기준 내림차순 정렬
- 일정 ID를 이용한 단건 조회
- 일정 정보 수정 및 삭제
- 로그인 사용자와 일정 작성자를 비교하여 수정 및 삭제 권한 확인

### Lv2. 유저 관리

유저 정보에 대한 CRUD 기능 구현

- 유저 생성 및 조회
- 유저 ID를 이용한 단건 조회
- 유저 정보 수정 및 삭제
- 이메일 중복 방지
- 유저와 일정 간 연관관계 설정

### Lv3. 회원가입

회원가입 기능 구현

- 유저 이름, 이메일, 비밀번호를 이용한 회원가입
- 이메일 중복 검사
- 비밀번호 암호화 적용을 고려한 회원가입 구조 구현

### Lv4. 로그인 및 인증

HttpSession을 활용한 로그인 및 사용자 인증 기능 구현

- 이메일과 비밀번호를 이용한 로그인
- 로그인 성공 시 세션에 사용자 ID 저장
- 로그아웃 시 세션 무효화
- SessionUtil을 활용한 로그인 사용자 정보 확인
- 로그인 사용자와 요청 대상의 소유자를 비교하여 권한 검증

### Lv5. 예외 처리

예외 상황에 따른 HTTP 상태코드 및 응답 처리

- 공통 예외 처리를 위한 GlobalExceptionHandler 구현
- 입력값 검증 실패 처리
- 로그인 실패 및 인증되지 않은 요청 처리
- 권한이 없는 사용자의 요청 처리
- 존재하지 않는 일정 및 유저에 대한 예외 처리
- 이메일 중복 등 데이터 제약조건 위반 처리

### Lv6. 비밀번호 암호화

BCrypt를 활용한 비밀번호 암호화 적용

- 회원가입 시 비밀번호 암호화
- 로그인 시 암호화된 비밀번호와 입력값 비교
- PasswordEncoder를 통한 비밀번호 암호화 및 검증 기능 분리

### Lv7. 댓글 관리

일정에 댓글을 작성하고 조회하는 기능 구현

- 로그인 사용자만 댓글 작성 가능
- 댓글 작성 시 작성자 및 대상 일정 정보 저장
- 일정별 댓글 목록 조회
- User 및 Schedule과 Comment 간 연관관계 설정
- 일정당 댓글 작성 개수 제한 적용

### Lv8. 일정 페이지네이션

Spring Data JPA의 Pageable을 활용한 일정 페이지 조회 기능 구현

- 페이지 번호 및 페이지당 조회 개수 지정
- 기본 페이지 번호 0, 기본 조회 개수 10 설정
- 수정일 기준 내림차순 정렬
- Page 객체를 활용한 페이지 정보 및 조회 결과 반환
- 일정별 댓글 개수를 포함한 페이지 조회 응답 구성

## ERD

```mermaid
erDiagram
    users ||--o{ schedules : has
    users ||--o{ comments : writes
    schedules ||--o{ comments : has

    users {
        int id PK
        varchar name
        varchar email UK
        varchar password
        datetime created_at
        datetime updated_at
    }

    schedules {
        int id PK
        int user_id FK
        varchar title
        text content
        datetime created_at
        datetime updated_at
    }

    comments {
        int id PK
        int user_id FK
        int schedule_id FK
        text content
        datetime created_at
        datetime updated_at
    }
```

## API 명세 요약표

### Schedule

| 기능 | Method | Path |
|---|---|---|
| 일정 생성 | POST | `/schedules` |
| 일정 전체 조회 | GET | `/schedules` |
| 일정 단건 조회 | GET | `/schedules/{scheduleId}` |
| 일정 페이지 조회 | GET | `/schedules/page` |
| 일정 수정 | PATCH | `/schedules/{scheduleId}` |
| 일정 삭제 | DELETE | `/schedules/{scheduleId}` |

### User

| 기능 | Method | Path |
|---|---|---|
| 유저 생성 | POST | `/users` |
| 유저 전체 조회 | GET | `/users` |
| 유저 단건 조회 | GET | `/users/{userId}` |
| 유저 수정 | PATCH | `/users/{userId}` |
| 유저 삭제 | DELETE | `/users/{userId}` |

### Authentication

| 기능 | Method | Path |
|---|---|---|
| 로그인 | POST | `/login` |
| 로그아웃 | POST | `/logout` |

### Comment

| 기능 | Method | Path |
|---|---|---|
| 댓글 생성 | POST | `/schedules/{scheduleId}/comments` |
| 댓글 전체 조회 | GET | `/schedules/{scheduleId}/comments` |

- 일정 생성, 수정, 삭제 및 댓글 생성은 로그인 필요
- 유저 수정 및 삭제는 로그인한 사용자 본인만 가능
- 일정 수정 및 삭제는 해당 일정의 작성자만 가능
- 로그인 상태는 세션을 통해 유지
- [API 명세서 바로가기](docs/API_Specification.md)

## 프로젝트 구조
- `common`: 공통 기능 및 예외 처리
  - `entity`: 공통 엔티티 및 BaseEntity
  - `exception`: 사용자 정의 예외 및 전역 예외 처리
  - `SessionUtil`: 세션 기반 로그인 사용자 정보 관리
- `user`: 유저 및 인증 관련 기능
  - `controller`: 유저 및 로그인 API
  - `service`: 유저 및 인증 비즈니스 로직
  - `repository`: 유저 데이터 접근
  - `entity`: User 엔티티
  - `dto`: 유저 및 로그인 요청·응답 DTO
- `schedule`: 일정 관련 기능
  - `controller`: 일정 API
  - `service`: 일정 비즈니스 로직
  - `repository`: 일정 데이터 접근
  - `entity`: Schedule 엔티티
  - `dto`: 일정 요청·응답 DTO
- `comment`: 댓글 관련 기능
  - `controller`: 댓글 API
  - `service`: 댓글 비즈니스 로직
  - `repository`: 댓글 데이터 접근
  - `entity`: Comment 엔티티
  - `dto`: 댓글 요청·응답 DTO