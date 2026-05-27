# Steps 14-22: Finalization

## Kafka Event Flow
Topic isimleri:
- order.created
- stock.reserved
- stock.reservation.failed
- payment.requested
- payment.completed
- payment.failed
- order.paid
- order.cancelled
- notification.requested

## Failure Scenarios
- Stok yetersizse ödeme başlatılmaz.
- Ödeme başarısızsa sipariş iptal edilir.
- Sipariş iptal edilirse inventory rezervasyonu geri alınır.

## Redis
Product service ürün listesini ve tekil ürünleri Redis cache ile saklar.

## Swagger
Her servis `/swagger-ui.html` ve `/v3/api-docs` endpointlerine sahiptir.

## Tests
- Unit test örneği product-service içinde var.
- PostgreSQL Testcontainers örneği user-service içinde var.
- Kafka + PostgreSQL Testcontainers örneği order-service içinde var.

## Monitoring
- Prometheus: `k8s/monitoring/prometheus.yaml`
- Grafana: `k8s/monitoring/grafana.yaml`
- Spring Boot actuator Prometheus endpointi: `/actuator/prometheus`

## Kubernetes Deploy
```bash
scripts/build-images.sh
scripts/k8s-apply-all.sh
kubectl get pods -n order-payment-system
kubectl logs -f deploy/order-service -n order-payment-system
```
