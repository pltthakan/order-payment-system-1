#!/usr/bin/env bash
set -euo pipefail

VERSION=${1:-0.0.1}
IMAGE_PREFIX=${2:-order-payment-system}

services=(
  eureka-server
  api-gateway
  user-service
  product-service
  order-service
  inventory-service
  payment-service
  notification-service
)

for service in "${services[@]}"; do
  echo "Building ${IMAGE_PREFIX}/${service}:${VERSION}"
  docker build         -f "${service}/Dockerfile"         --build-arg MODULE_NAME="${service}"         -t "${IMAGE_PREFIX}/${service}:${VERSION}"         .
done
