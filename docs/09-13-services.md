# Steps 9-13: Business Services

Bu aşamada product-service, inventory-service, order-service, payment-service ve notification-service gerçek servis hâline getirildi.

## Product Service
- Ürün CRUD endpointleri
- PostgreSQL `products` tablosu
- Redis cache: `products` ve `product::{id}` cache alanları

## Inventory Service
- Stok kayıt/güncelleme endpointleri
- `order.created` eventini dinler
- Stok uygunsa `stock.reserved` üretir
- Stok yetersizse `stock.reservation.failed` üretir
- `order.cancelled` gelirse rezervasyonu geri bırakır
- `order.paid` gelirse rezervasyonu kesinleştirir

## Order Service
- Sipariş oluşturur
- `order.created` üretir
- `stock.reserved`, `stock.reservation.failed`, `payment.completed`, `payment.failed` eventlerini dinler
- Sipariş status yönetimini yapar

## Payment Service
- `payment.requested` eventini dinler
- Ödemeyi deterministic simüle eder
- `payment.completed` veya `payment.failed` üretir

## Notification Service
- `notification.requested` eventini dinler
- Bildirimi DB'ye SENT olarak kaydeder
