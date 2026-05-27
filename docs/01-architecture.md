# Genel Mimari

Sistem event-driven microservice mimarisiyle tasarlanır.

- REST sadece dış dünyadan gelen senkron istekler için kullanılır.
- Servisler arası ana iş akışı Kafka eventleriyle ilerler.
- API Gateway dış dünyaya açılan tek giriş noktasıdır.
- Eureka servis keşfi için kullanılır.
- PostgreSQL kalıcı veri için kullanılır.
- Redis cache için kullanılır.
- Kubernetes production-like çalışma ortamı için kullanılır.

## İlk 7 Adımın Amacı

Bu aşamada business kodlarından önce altyapı hazırlanır. Çünkü gerçek şirket projelerinde önce servislerin nasıl paketleneceği, nasıl deploy edileceği ve nasıl keşfedileceği netleştirilir.
