### API 요약표

| 기능 | Method | Path | 상태코드 |
| --- | --- | --- | --- |
| 일정 생성 | POST | /schedules | 201, 400, 401 |
| 일정 전체 조회 | GET | /schedules/ | 200 |
| 일정 단건 조회 | GET | /schedules/{scheduleId} | 200, 404 |
| 일정 페이지 조회 | GET | /schedules/page | 200 |
| 일정 수정 | PATCH | /schedules/{scheduleId} | 200, 400, 401, 403, 404 |
| 일정 삭제 | POST | /schedules/{scheduleId} | 204, 401, 403, 404 |
| 유저 생성 | POST | /users | 201, 400, 409 |
| 유저 전체 조회 | GET | /users | 200 |
| 유저 단건 조회 | GET | /users/{id} | 200, 404 |
| 유저 수정 | PATCH | /users/{id} | 200, 400, 401, 403, 404 |
| 유저 삭제 | DELETE | /users/{id} | 204, 401, 403, 404, 409 |
| 로그인 | POST | /login | 200, 400, 401 |
| 로그아웃 | POST | /logout | 200 |
| 댓글 생성 | POST | /schedules/{scheduleId}/comments | 201, 400, 401, 404 |
| 댓글 전체 조회 | GET | /schedules/{scheduleId}/comments | 200 |

---

### 일정 API

#### 일정 생성 `POST` `/schedules`

- 설명: 새로운 일정 생성
- Path / Query: 없음
- 로그인 필요
- Request Body (application/json):
    
    
    | 필드 | 타입 | 필수 | 제약조건 |
    | --- | --- | --- | --- |
    | title | String | O | 공백 불가, 100자 이하 |
    | content | String | O | 공백 불가, 10000자 이하 |
- Response:
    - 성공(201): 생성한 일정 데이터를 반환
        - id (Integer), author (String), title (String), content (String), createdAt (String), updatedAt (String)
    - 실패:
        - 400: 입력/제한 위반
        - 401: 로그인 하지 않고 접근

#### 일정 전체 조회 `GET` `/schedules`

- 설명: 등록된 일정을 조회하며, 작성자 이름과 정렬 조건을 선택적으로 적용할 수 있음
- Path / Query:    
    | 이름 | 타입 | 필수 여부 | 기본값 | 설명 |
    | --- | --- | --- | --- | --- |
    | userName | String | 선택 | 없음 | 작성자 이름으로 일정 필터링 |
    | sortBy | String | 선택 | updatedAt | 정렬 기준 (id, user.name, createdAt, updatedAt) |
    | direction | String | 선택 | desc | 정렬 방향 (asc, desc) |
- Request Body: 없음
- Response:
    - 성공(200): 조회한 일정 목록을 반환
        - sortBy와 direction에 따라 정렬
        - 기본 정렬은 수정일 기준 내림차순
        - userName이 전달되면 해당 작성자의 일정만 조회
        - 조회 결과가 없으면 빈 배열 반환
        - id (int), author(String), title(String), content(String), createdAt(String), updatedAt(String)

#### 일정 단건 조회 `GET` `/schedules/{scheduleId}`

- 설명: 일정 ID를 이용하여 선택한 일정 정보만 조회
- Path / Query: scheduleId (Integer, 필수) - 일정 ID
- Request Body: 없음
- Response:
    - 성공(200): 조회한 일정을 반환
        - id (int), author(String), title(String), content(String), createdAt(String), updatedAt(String)
    - 실패:
        - 404: 일정ID가 일치하는 일정이 존재하지 않음

#### **일정 페이지 조회** `GET` ****`/schedules/page`

- 설명: 일정 목록을 페이지 단위로 조회
- Path / Query:
    - page (int, 선택): 페이지 번호, 기본값 0
    - size (int, 선택): 페이지당 조회 개수, 기본값 10
- Request Body: 없음
- Response:
    - 성공(200): 페이지 단위 일정 목록 반환
        - id (Integer), title (String), content (String), commentCount (int), userName (String), createdAt (String), updatedAt (String)

#### **일정 수정** `PATCH` ****`/schedules/{scheduleId}`

- 설명: 일정 ID를 이용하여 일정 정보 수정
- Path / Query: scheduleId (Integer, 필수) - 일정 ID
- 로그인 필요
- Request Body (application/json):
    
    
    | 필드 | 타입 | 필수 | 제약조건 |
    | --- | --- | --- | --- |
    | title | String | X | 공백 불가, 100자 이하 |
    | content | String | X | 공백 불가, 10000자 이하 |
- Response:
    - 성공(200): 수정한 일정 데이터 반환
        - id (Integer), author (String), title (String), content (String), createdAt (String), updatedAt (String)
    - 실패:
        - 400: 입력값 검증 실패 또는 JSON 형식 오류
        - 401: 로그인하지 않은 사용자
        - 403: 일정 수정 권한 없음
        - 404: 해당 일정이 존재하지 않음

#### **일정 삭제** `DELETE` ****`/schedules/{scheduleId}`

- 설명: 일정 ID를 이용하여 일정 삭제
- Path / Query: scheduleId (Integer, 필수) - 일정 ID
- 로그인 필요
- Request Body: 없음
- Response:
    - 성공(204): 삭제 성공, 응답 본문 없음
    - 실패:
        - 401: 로그인하지 않은 사용자
        - 403: 일정 삭제 권한 없음
        - 404: 해당 일정이 존재하지 않음

---

### 유저 API

#### **유저 생성** `POST` ****`/users`

- 설명: 새로운 유저 생성
- Path / Query: 없음
- Request Body (application/json):
    
    
    | 필드 | 타입 | 필수 | 제약조건 |
    | --- | --- | --- | --- |
    | name | String | O | 공백 불가, 50자 이하 |
    | email | String | O | 공백 불가, 이메일 형식, 100자 이하 |
    | password | String | O | 비밀번호 8자 이상 |
- Response:
    - 성공(201): 생성한 유저 데이터 반환
        - id (Integer), name (String), email (String), createdAt (String), updatedAt (String)
    - 실패:
        - 400: 입력값 검증 실패
        - 409: 데이터 제약조건 위반 (이메일 중복 등)

#### **유저 전체 조회** `GET` ****`/users`

- 설명: 등록된 모든 유저 조회
- Path / Query: 없음
- Request Body: 없음
- Response:
    - 성공(200): 조회한 유저 목록 반환, 조회 결과가 없으면 빈 배열 반환
        - id (Integer), name (String), email (String), createdAt (String), updatedAt (String)

#### **유저 단건 조회** `GET` ****`/users/{userId}`

- 설명: 유저 ID를 이용하여 선택한 유저 정보 조회
- Path / Query: userId (Integer, 필수) - 유저 ID
- Request Body: 없음
- Response:
    - 성공(200): 조회한 유저 데이터 반환
        - id (Integer), name (String), email (String), createdAt (String), updatedAt (String)
    - 실패:
        - 404: 해당 유저가 존재하지 않음

#### **유저 수정** `PATCH` ****`/users/{userId}`

- 설명: 유저 ID를 이용하여 유저 정보 수정
- Path / Query: userId (Integer, 필수) - 유저 ID
- 로그인 필요
- Request Body (application/json):
    
    
    | 필드 | 타입 | 필수 | 제약조건 |
    | --- | --- | --- | --- |
    | name | String | X | 공백 불가, 50자 이하 |
    | email | String | X | 공백 불가, 이메일 형식, 100자 이하 |
- Response:
    - 성공(200): 수정한 유저 데이터 반환
        - id (Integer), name (String), email (String), createdAt (String), updatedAt (String)
    - 실패:
        - 400: 입력값 검증 실패
        - 401: 로그인하지 않은 사용자
        - 403: 유저 수정 권한 없음
        - 404: 해당 유저가 존재하지 않음

#### **유저 삭제** `DELETE` ****`/users/{userId}`

- 설명: 유저 ID를 이용하여 유저 삭제
- Path / Query: userId (Integer, 필수) - 유저 ID
- 로그인 필요
- Request Body: 없음
- Response:
    - 성공(204): 삭제 성공, 응답 본문 없음
    - 실패:
        - 401: 로그인하지 않은 사용자
        - 403: 유저 삭제 권한 없음
        - 404: 해당 유저가 존재하지 않음
        - 409: 일정이 존재하여 유저 삭제 불가

---

### 로그인 API

#### **로그인** `POST` ****`/login`

- 설명: 이메일과 비밀번호를 이용하여 로그인
- Path / Query: 없음
- Request Body (application/json):
    
    
    | 필드 | 타입 | 필수 | 제약조건 |
    | --- | --- | --- | --- |
    | email | String | O | 로그인 이메일 |
    | password | String | O | 비밀번호 |
- Response:
    - 성공(200): 로그인 성공, 세션에 사용자 ID 저장
    - 실패:
        - 400: 입력값 검증 실패
        - 401: 로그인 실패

#### **로그아웃** `POST` ****`/logout`

- 설명: 현재 로그인한 사용자의 세션 종료
- Path / Query: 없음
- Request Body: 없음
- Response:
    - 성공(200): 로그아웃 성공, 세션 무효화

---

### 댓글 API

#### **댓글 생성** `POST` ****`/schedules/{scheduleId}/comments`

- 설명: 일정에 댓글 생성
- Path / Query: scheduleId (Integer, 필수) - 댓글을 작성할 일정 ID
- 로그인 필요
- Request Body:
    
    
    | 필드 | 타입 | 필수 | 제약조건 |
    | --- | --- | --- | --- |
    | content | String | O | 공백 불가, 10000자 이하 |
- Response:
    - 성공(201): 생성한 댓글 데이터 반환
    - 실패:
        - 400: 입력값 검증 실패 또는 댓글 생성 조건 위반
        - 401: 로그인하지 않은 사용자
        - 404: 해당 일정이 존재하지 않음

#### **댓글 전체 조회** `GET` ****`/schedules/{scheduleId}/comments`

- 설명: 특정 일정에 등록된 댓글 전체 조회
- Path / Query: scheduleId (Integer, 필수) - 일정 ID
- Request Body: 없음
- Response:
    - 성공(200): 해당 일정의 댓글 목록 반환, 조회 결과가 없으면 빈 배열 반환
    - 실패:
        - 404: 해당 일정이 존재하지 않음 
