# Step 8 Changes

Bu paket, Step 1-7 üzerine Step 8 eklenmiş halidir.

## Değişen Dosyalar

- `user-service/pom.xml`
- `user-service/Dockerfile`
- `user-service/src/main/resources/application.yml`
- `docker-compose.yml`
- `k8s/configmap.yaml`
- `k8s/secret.yaml`
- `README.md`

## Yeni Dosyalar

- `user-service/src/main/java/com/hakan/orderpayment/userservice/domain/AppUser.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/domain/Role.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/repository/UserRepository.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/dto/RegisterRequest.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/dto/LoginRequest.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/dto/AuthResponse.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/dto/UserResponse.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/service/AuthService.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/service/UserService.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/service/CustomUserDetailsService.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/security/JwtService.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/security/JwtAuthenticationFilter.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/config/SecurityConfig.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/config/AdminUserInitializer.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/web/AuthController.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/web/UserController.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/exception/EmailAlreadyExistsException.java`
- `user-service/src/main/java/com/hakan/orderpayment/userservice/exception/GlobalExceptionHandler.java`
- `k8s/user-service/deployment.yaml`
- `k8s/user-service/service.yaml`
- `docs/08-user-service-jwt.md`
- `scripts/k8s-apply-step8.sh`

## Test Komutları

```bash
docker compose up -d --build postgres redis zookeeper kafka eureka-server user-service api-gateway
```

```bash
curl http://localhost:8080/actuator/health
curl http://localhost:8081/actuator/health
```
