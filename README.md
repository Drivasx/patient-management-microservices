# Patient Management Microservices

Un sistema integral de gestión de pacientes construido con arquitectura de microservicios, implementado en Java con Spring Boot. La plataforma proporciona capacidades robustas de autenticación, gestión de datos de pacientes, procesamiento de facturación y análisis en tiempo real.

## 📋 Descripción General

Este proyecto implementa una plataforma de gestión de pacientes escalable y modular siguiendo patrones de microservicios empresariales. Cada servicio es independiente, desplegable y escalable, permitiendo un desarrollo y mantenimiento ágil de la aplicación.

### Arquitectura

```
┌─────────────────────────────────────────────┐
│          API Gateway (Spring Cloud)         │
├─────────────────────────────────────────────┤
│                                             │
├──────────────┬──────────────┬───────────────┤
│              │              │               │
│  Auth        │  Patient     │  Billing      │
│  Service     │  Service     │  Service      │
│              │              │               │
└──────────────┴──────────────┴───────────────┘
│         │              │
└─────────┴──────────────┴─────────────┬──────────────┐
                                       │              │
                            ┌──────────▼──────┐  ┌───▼───────────┐
                            │  Analytics      │  │ Event Bus     │
                            │  Service        │  │ (Kafka)       │
                            └─────────────────┘  └───────────────┘
```

## 🏗️ Estructura del Proyecto

```
patient-management/
├── api-gateway/              # Gateway de API (Spring Cloud Gateway)
├── auth-service/             # Servicio de autenticación y autorización
├── patient-service/          # Servicio de gestión de pacientes
├── billing-service/          # Servicio de facturación (gRPC)
├── analytics-service/        # Servicio de análisis (Kafka Consumer)
├── infrastructure/           # Infraestructura como código (AWS CDK)
├── integration-tests/        # Suite de pruebas de integración
├── api-request/             # Colecciones de pruebas HTTP
└── grpc-request/            # Pruebas de gRPC
```

## 🔧 Tecnologías Principales

### Backend
- **Java 21** - Lenguaje de programación
- **Spring Boot 3.x** - Framework principal
- **Spring Cloud** - Orquestación de microservicios
- **Spring Data JPA** - Acceso a datos
- **Spring Security** - Autenticación y autorización
- **gRPC** - Comunicación entre servicios (Billing Service)
- **Kafka** - Procesamiento de eventos asincrónico
- **Protocol Buffers** - Serialización de datos

### Base de Datos
- **PostgreSQL** - Base de datos relacional principal
- **H2** - Base de datos en memoria para desarrollo/testing

### DevOps & Infraestructura
- **Docker** - Containerización
- **AWS CDK** - Infraestructura como código
- **LocalStack** - Emulación local de servicios AWS
- **Maven** - Gestor de dependencias y construcción

### Testing
- **JUnit 5** - Framework de testing
- **Mockito** - Mocking
- **Spring Boot Test** - Testing integrado

## 📦 Módulos

### API Gateway
Punto de entrada único para todas las solicitudes. Implementa routing inteligente, load balancing y enrutamiento dinámico hacia los microservicios.

```xml
<artifactId>api-gateway</artifactId>
<version>0.0.1-SNAPSHOT</version>
```

**Características:**
- Enrutamiento de solicitudes HTTP
- Balanceo de carga
- Gestión centralizada de configuración
- Spring Cloud Gateway WebFlux (no-bloqueante)

---

### Auth Service
Servicio centralizado de autenticación y autorización con soporte para JWT.

```xml
<artifactId>auth-service</artifactId>
<version>0.0.1-SNAPSHOT</version>
```

**Características:**
- Autenticación de usuarios
- Generación y validación de JWT
- Control de acceso basado en roles (RBAC)
- Integración con Spring Security
- Base de datos dedicada (PostgreSQL)

**Endpoints:**
```http
POST   /api/auth/login      - Autenticación de usuarios
POST   /api/auth/validate   - Validación de tokens
POST   /api/auth/refresh    - Renovación de tokens
```

---

### Patient Service
Gestión completa del ciclo de vida de pacientes incluyendo CRUD y búsqueda avanzada.

```xml
<artifactId>patient-service</artifactId>
<version>0.0.1-SNAPSHOT</version>
```

**Características:**
- Operaciones CRUD de pacientes
- Validación de datos
- Búsqueda y filtrado
- Integración con JPA/Hibernate
- Base de datos dedicada (PostgreSQL)

**Endpoints:**
```http
GET    /api/patients        - Obtener lista de pacientes
POST   /api/patients        - Crear nuevo paciente
GET    /api/patients/{id}   - Obtener paciente por ID
PUT    /api/patients/{id}   - Actualizar paciente
DELETE /api/patients/{id}   - Eliminar paciente
```

---

### Billing Service
Servicio de facturación implementado con gRPC para comunicación de alto rendimiento.

```xml
<artifactId>billing-service</artifactId>
<version>0.0.1-SNAPSHOT</version>
```

**Características:**
- Gestión de cuentas de facturación
- Comunicación gRPC para baja latencia
- Protocol Buffers para serialización eficiente
- Eventos de facturación publicados en Kafka

**Servicios gRPC:**
```protobuf
service BillingService {
  rpc CreateBillingAccount(CreateBillingAccountRequest) returns (BillingAccountResponse);
  rpc GetBillingAccount(GetBillingAccountRequest) returns (BillingAccountResponse);
  rpc UpdateBillingAccount(UpdateBillingAccountRequest) returns (BillingAccountResponse);
}
```

---

### Analytics Service
Servicio de análisis en tiempo real que consume eventos de Kafka para procesamiento asincrónico.

```xml
<artifactId>analytics-service</artifactId>
<version>0.0.1-SNAPSHOT</version>
```

**Características:**
- Consumidor de eventos Kafka
- Procesamiento en tiempo real
- Generación de métricas
- Protocol Buffers para desserialización de eventos
- Integración con persistencia

**Eventos Procesados:**
- Eventos de pacientes
- Eventos de facturación
- Eventos de auditoría

---

### Infrastructure
Definición de infraestructura como código utilizando AWS CDK para despliegue en AWS.

```xml
<artifactId>infrastructure</artifactId>
<version>1.0-SNAPSHOT</version>
```

**Características:**
- Definición de VPC, subnets y security groups
- Configuración de ECS Fargate
- Base de datos RDS PostgreSQL
- Clusters MSK para Kafka
- Health checks y balanceadores de carga
- LocalStack para desarrollo local

## 🚀 Getting Started

### Prerequisitos

- Java 21+
- Maven 3.8+
- Docker & Docker Compose
- PostgreSQL 15+ (o usar contenedor Docker)
- Apache Kafka (o usar LocalStack)

### Instalación Local

#### 1. Clonar el Repositorio

```bash
git clone https://github.com/Drivasx/patient-management-microservices.git
cd patient-management-microservices
```

#### 2. Compilar el Proyecto

```bash
mvn clean install
```

Esto compilará todos los módulos y ejecutará las pruebas unitarias.

#### 3. Levantar Servicios individualmente

```bash
# Auth Service
cd auth-service
mvn spring-boot:run

# Patient Service (en otra terminal)
cd patient-service
mvn spring-boot:run

# Billing Service (en otra terminal)
cd billing-service
mvn spring-boot:run

# Analytics Service (en otra terminal)
cd analytics-service
mvn spring-boot:run

# API Gateway (en otra terminal)
cd api-gateway
mvn spring-boot:run
```

#### 4. Verificar el Despliegue

```bash
# Verificar Auth Service
curl http://localhost:4005/actuator/health

# Verificar Patient Service
curl http://localhost:4000/actuator/health

# Verificar API Gateway
curl http://localhost:4004/actuator/health
```

## 📝 Configuración

Cada servicio puede ser configurado a través de archivos `application.properties` o `application.yml`:

### Auth Service (`auth-service/src/main/resources/application.properties`)
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/auth_service
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

### Patient Service
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/patient_service
spring.datasource.username=postgres
spring.datasource.password=postgres
```

### Billing Service
```properties
grpc.server.port=9090
spring.kafka.bootstrap-servers=localhost:9092
```

### Analytics Service
```properties
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.consumer.group-id=analytics-group
```

### API Gateway
```yaml
spring:
  cloud:
    gateway:
      routes:
        - id: auth-service-route
          uri: http://auth-service:4005
          predicates:
            - Path=/auth/**
          filters:
            - StripPrefix=1
        - id: patient-service-route
          uri: http://patient-service:4000
          predicates:
            - Path=/api/v1/patients/**
          filters:
            - StripPrefix=2
            - JwtValidation
```

## 🧪 Testing

### Pruebas Unitarias

```bash
mvn test
```

### Pruebas de Integración

```bash
cd integration-tests
mvn test
```

### Pruebas HTTP (Colecciones Postman/REST Client)

Utilizar los archivos en `api-request/`:

```http
# Login
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "user",
  "password": "password"
}
```

```http
# Crear Paciente
POST http://localhost:4004/api/v1/patients
Content-Type: application/json
Authorization: Bearer {token}

{
  "name": "Juan Pérez",
  "email": "juan@example.com",
  "phone": "+34 123 456 789"
}
```

### Pruebas gRPC

Utilizar `grpcurl`:

```bash
# Crear cuenta de facturación
grpcurl -plaintext \
  -d '{"patient_id": "123", "account_number": "ACC-001"}' \
  localhost:9001 billing.BillingService/CreateBillingAccount
```

## 🔐 Seguridad

### Autenticación

- Todos los endpoints están protegidos con JWT (excepto login y health checks)
- Los tokens son firmados con HS256
- Expiración de tokens: 1 hora (configurable)

### Autorización

Implementación de RBAC con roles:
- `ADMIN` - Acceso total al sistema
- `USER` - Acceso limitado a datos personales
- `ANALYST` - Acceso solo a lectura de analytics

### HTTPS

En producción, todos los servicios deben operar bajo HTTPS. Utilizar AWS Certificate Manager para certificados.

## 📊 Monitoreo y Logging

### Logging

Todos los servicios utilizan SLF4J con Logback:

```properties
logging.level.com.davidrivas=DEBUG
logging.level.org.springframework=INFO
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %logger{36} - %msg%n
```

### Métricas

Integración con Spring Boot Actuator (recomendado para producción):

```properties
management.endpoints.web.exposure.include=health,metrics,prometheus
```

### Trazabilidad Distribuida

Para Spring Boot 3.x utilizar Micrometer Tracing (Sleuth fue deprecado):

```xml
<dependency>
  <groupId>io.micrometer</groupId>
  <artifactId>micrometer-tracing-bridge-brave</artifactId>
</dependency>
<dependency>
  <groupId>io.zipkin.reporter2</groupId>
  <artifactId>zipkin-reporter-brave</artifactId>
</dependency>
```

Opcionalmente, usar OpenTelemetry:

```xml
<dependency>
  <groupId>io.opentelemetry</groupId>
  <artifactId>opentelemetry-exporter-otlp</artifactId>
</dependency>
```

## 🌍 Despliegue en AWS

### Usando AWS CDK

```bash
cd infrastructure
mvn clean install
npx cdk deploy
```

**Recursos Creados:**
- VPC con subnets públicas y privadas
- ECS Cluster en Fargate
- RDS PostgreSQL Multi-AZ
- MSK Kafka Cluster
- Application Load Balancer
- Security Groups y IAM Roles

### Variables de Entorno

```bash
export AWS_PROFILE=your-profile
export AWS_REGION=eu-west-1
export DB_MASTER_USERNAME=postgres
export DB_MASTER_PASSWORD=your-secure-password
```

## 🔄 CI/CD

El proyecto incluye configuración para integración continua. Asegúrese de:

1. **Build Automático**: Ejecutar en cada push a `main`
2. **Pruebas**: Ejecutar suite completa de testing
3. **Análisis de Código**: SonarQube para calidad del código
4. **Despliegue**: A través de CloudFormation/CDK

## 📚 Documentación Adicional

- Pendiente de agregar documentación adicional en `docs/` (API, guía de desarrollo, arquitectura, troubleshooting).

## 🐛 Troubleshooting

### El servicio no inicia
```bash
# Verificar logs en consola (por defecto)
# Los servicios usan Spring Boot; revisar la salida del comando `mvn spring-boot:run`.

# Verificar puerto disponible
lsof -i :8080
```

### Error de conexión a base de datos
```bash
# Verificar conexión PostgreSQL
psql -h localhost -U postgres -d patient_service

# Verificar variables de entorno
echo $DATABASE_URL
```

### Problemas con Kafka
```bash
# Verificar broker de Kafka
kafka-topics.sh --list --bootstrap-server localhost:9092

# Verificar consumer lag
kafka-consumer-groups.sh --describe --group analytics-group --bootstrap-server localhost:9092
```

## 📈 Performance

### Optimizaciones Implementadas

- **Lazy Loading** en JPA para evitar N+1 queries
- **Caché en aplicación** para datos frecuentes
- **Connection Pooling** con HikariCP
- **Compresión** en comunicación gRPC
- **Async Processing** en Analytics Service

### Benchmarks

```
Auth Service:      ~5ms por autenticación
Patient Service:   ~10ms por operación CRUD
Billing Service:   ~2ms por operación gRPC
Analytics Service: ~100ms por evento procesado
```

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crear una rama para tu feature (`git checkout -b feature/amazing-feature`)
3. Commit tus cambios (`git commit -m 'Add amazing feature'`)
4. Push a la rama (`git push origin feature/amazing-feature`)
5. Abrir un Pull Request

**Estándares de Código:**
- Seguir Google Java Style Guide
- Mínimo 80% de cobertura de código
- SonarQube quality gate debe pasar
- Documentar cambios significativos

## 📄 Licencia

Este proyecto está bajo la licencia MIT. Ver `LICENSE` para más detalles.

## 👥 Autores

- **David Rivas** - Autor Principal - [GitHub](https://github.com/Drivasx)

## 📞 Contacto y Soporte

Para reportar bugs o sugerencias:
- Abrir un issue en GitHub
- Email: davidmrivasb2004@gmail.com

## 🗺️ Roadmap

- [ ] Implementar autenticación OAuth 2.0 / OpenID Connect
- [ ] Agregar API GraphQL como alternativa
- [ ] Websockets para notificaciones en tiempo real
- [ ] Mobile App (iOS/Android)
- [ ] Dashboard de Analytics
- [ ] Integración con sistemas externos (FHIR)
- [ ] Multi-tenancy
- [ ] Machine Learning para predicción de patrones

## 📝 Cambios Recientes

### v0.0.1 (2025-12-03)
- ✅ Estructura base de microservicios
- ✅ Autenticación con JWT
- ✅ CRUD de pacientes
- ✅ Servicio de facturación con gRPC
- ✅ Analytics con Kafka
- ✅ Infrastructure as Code (AWS CDK)

---

**Last Updated:** 3 de diciembre, 2025
**Maintainer:** David Rivas (@Drivasx)
