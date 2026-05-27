# Runbook

## Maven

```bash
mvn clean package -DskipTests
```

## Docker Compose

```bash
docker compose up -d --build postgres redis zookeeper kafka eureka-server api-gateway
docker compose ps
docker compose logs -f api-gateway
```

## Kubernetes Debug

Podları gör:

```bash
kubectl get pods -n order-payment-system
```

Pod detayına bak:

```bash
kubectl describe pod <pod-name> -n order-payment-system
```

Log oku:

```bash
kubectl logs -f deployment/api-gateway -n order-payment-system
```

Service kontrol et:

```bash
kubectl get svc -n order-payment-system
```

Port forward ile test et:

```bash
kubectl port-forward svc/api-gateway 8080:8080 -n order-payment-system
curl http://localhost:8080/actuator/health
```
