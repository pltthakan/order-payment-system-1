#!/usr/bin/env bash
set -euo pipefail

kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/secret.yaml
kubectl apply -f k8s/postgres/
kubectl apply -f k8s/redis/
kubectl apply -f k8s/kafka/
kubectl apply -f k8s/eureka-server/
kubectl apply -f k8s/user-service/
kubectl apply -f k8s/api-gateway/
kubectl apply -f k8s/ingress.yaml

kubectl get pods -n order-payment-system
kubectl get svc -n order-payment-system
