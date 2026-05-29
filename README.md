# Production-Ready Order & Payment System

Java Backend Developer CV'si için hazırlanmış Kubernetes-first, event-driven microservice backend projesidir.

## Tech Stack

- Java 17
- Spring Boot 3.5
- Spring Cloud 2025
- Spring Security + JWT
- Spring Cloud Gateway
- Eureka Server
- PostgreSQL
- Redis Cache
- Kafka
- Docker / Docker Compose
- Kubernetes YAML manifests
- JUnit 5
- Testcontainers örnekleri
- Swagger/OpenAPI
- Prometheus + Grafana

## Architecture
<img width="1086" height="1448" alt="order-payment" src="https://github.com/user-attachments/assets/eb906a82-b48a-49fe-bb33-dcd0122fab66" />


## Servisler

| Service | Port | Görev |
|---|---:|---|
| eureka-server | 8761 | Service discovery |
| api-gateway | 8080 | Tek dış giriş noktası + JWT doğrulama |
| user-service | 8081 | Register/Login/JWT/User |
| product-service | 8082 | Ürün yönetimi + Redis cache |
| inventory-service | 8083 | Stok ve rezervasyon |
| order-service | 8084 | Sipariş orkestrasyonu |
| payment-service | 8085 | Ödeme simülasyonu |
| notification-service | 8086 | Bildirim kayıtları |

## Event Flow

```text
OrderCreated
   -> Inventory Service
      -> StockReserved
         -> Order Service
            -> PaymentRequested
               -> Payment Service
                  -> PaymentCompleted / PaymentFailed
                     -> OrderPaid / OrderCancelled
                        -> NotificationRequested
```

## Docker Compose ile Çalıştırma

```bash
mvn clean package -DskipTests
docker compose up -d --build
```

Kontrol:

```bash
docker ps
curl http://localhost:8761/actuator/health
curl http://localhost:8080/actuator/health
```

## Register / Login

```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"firstName\":\"Hakan\",\"lastName\":\"Polat\",\"email\":\"hakan@example.com\",\"password\":\"123456\"}"
```

```bash
curl -X POST http://localhost:8080/api/auth/login ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"hakan@example.com\",\"password\":\"123456\"}"
```

Token aldıktan sonra:

```bash
set TOKEN=BURAYA_TOKEN
```

## Ürün ve Stok Kontrolü

```bash
curl http://localhost:8080/api/products -H "Authorization: Bearer %TOKEN%"
curl http://localhost:8080/api/inventory -H "Authorization: Bearer %TOKEN%"
```

## Sipariş Oluşturma

```bash
curl -X POST http://localhost:8080/api/orders ^
  -H "Content-Type: application/json" ^
  -H "Authorization: Bearer %TOKEN%" ^
  -d "{\"userEmail\":\"hakan@example.com\",\"items\":[{\"productId\":1,\"quantity\":2,\"unitPrice\":2499.90}]}"
```

Order oluşunca sistem Kafka üzerinden inventory, payment ve notification akışını otomatik ilerletir.

## Swagger

Her servisin kendi Swagger UI adresi vardır:

```text
http://localhost:8081/swagger-ui.html
http://localhost:8082/swagger-ui.html
http://localhost:8083/swagger-ui.html
http://localhost:8084/swagger-ui.html
http://localhost:8085/swagger-ui.html
http://localhost:8086/swagger-ui.html
```

## Kubernetes Deploy

Önce image build:

```bash
scripts/build-images.sh
```

Sonra Kubernetes deploy:

```bash
scripts/k8s-apply-all.sh
```

Kontrol:

```bash
kubectl get pods -n order-payment-system
kubectl get svc -n order-payment-system
kubectl logs -f deploy/order-service -n order-payment-system
```

Port-forward örnekleri:

```bash
kubectl port-forward svc/api-gateway 8080:8080 -n order-payment-system
kubectl port-forward svc/grafana 3000:3000 -n order-payment-system
kubectl port-forward svc/prometheus 9090:9090 -n order-payment-system
```

## Testler

```bash
mvn test
```

Testcontainers örnekleri manuel çalıştırma için `@Disabled` durumunda bırakıldı. Docker hazırsa ilgili sınıflardaki `@Disabled` kaldırılarak çalıştırılabilir.

## CV Maddeleri

- Java 17 ve Spring Boot 3 ile event-driven microservice mimarisinde sipariş, ödeme, stok ve bildirim servisleri geliştirdim.
- Spring Security ve JWT kullanarak register/login, token üretimi ve API Gateway üzerinde Bearer token doğrulama akışı oluşturdum.
- Kafka topicleri üzerinden OrderCreated, StockReserved, PaymentCompleted, OrderCancelled ve NotificationRequested event akışlarını tasarladım.
- PostgreSQL ile kalıcı veri yönetimi, Redis ile product-service cache mekanizması geliştirdim.
- Docker Compose ile lokal geliştirme ortamı, Kubernetes YAML manifestleriyle Deployment, Service, Ingress, ConfigMap, Secret, readiness/liveness probe ve resource limit yapılarını hazırladım.
- Prometheus/Grafana monitoring altyapısı ve Swagger/OpenAPI dokümantasyonu ekledim.
