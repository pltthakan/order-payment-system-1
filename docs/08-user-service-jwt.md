# 8. Adım: user-service ve JWT

Bu adımda `user-service` placeholder olmaktan çıkarıldı ve gerçek authentication servisine dönüştürüldü.

## Neden Bu Adımı Yaptık?

Mikroservis sistemlerinde dış dünyadan gelen kullanıcı istekleri önce kimlik doğrulama sürecinden geçer. Bu projede kullanıcı register/login olur, sistem JWT üretir ve sonraki isteklerde bu JWT ile korumalı endpointlere erişilir.

## Oluşturulan Dosyalar

- `user-service/src/main/java/.../domain/AppUser.java`
- `user-service/src/main/java/.../domain/Role.java`
- `user-service/src/main/java/.../repository/UserRepository.java`
- `user-service/src/main/java/.../dto/RegisterRequest.java`
- `user-service/src/main/java/.../dto/LoginRequest.java`
- `user-service/src/main/java/.../dto/AuthResponse.java`
- `user-service/src/main/java/.../dto/UserResponse.java`
- `user-service/src/main/java/.../service/AuthService.java`
- `user-service/src/main/java/.../service/UserService.java`
- `user-service/src/main/java/.../service/CustomUserDetailsService.java`
- `user-service/src/main/java/.../security/JwtService.java`
- `user-service/src/main/java/.../security/JwtAuthenticationFilter.java`
- `user-service/src/main/java/.../config/SecurityConfig.java`
- `user-service/src/main/java/.../config/AdminUserInitializer.java`
- `user-service/src/main/java/.../web/AuthController.java`
- `user-service/src/main/java/.../web/UserController.java`
- `user-service/src/main/java/.../exception/GlobalExceptionHandler.java`
- `k8s/user-service/deployment.yaml`
- `k8s/user-service/service.yaml`

## Database Tablosu

Hibernate başlangıçta şu tabloyu oluşturur:

```text
app_users
```

Başlıca kolonlar:

```text
id
first_name
last_name
email
password
role
enabled
created_at
```

## Endpointler

```text
POST /api/auth/register
POST /api/auth/login
GET  /api/users/me
GET  /api/users/admin/check
```

## Docker Compose Test

```bash
docker compose up -d --build postgres redis zookeeper kafka eureka-server user-service api-gateway
```

## Kubernetes Test

```bash
kubectl apply -f k8s/user-service/
kubectl logs -f deployment/user-service -n order-payment-system
```

## Olası Hatalar

### 1. User-service PostgreSQL'e bağlanamıyor

Kontrol:

```bash
docker logs ops-postgres
docker logs ops-user-service
```

Docker Compose içinde `SPRING_DATASOURCE_URL` şu olmalı:

```text
jdbc:postgresql://postgres:5432/order_payment_db
```

### 2. JWT secret hatası

JJWT tarafında secret çok kısa olursa uygulama token üretirken hata verir. Bu projede dev için uzun bir secret kullanıldı.

### 3. Gateway üzerinden user-service'e gidilemiyor

Önce Eureka UI'da `USER-SERVICE` register olmuş mu kontrol et:

```text
http://localhost:8761
```

Sonra gateway health:

```bash
curl http://localhost:8080/actuator/health
```
