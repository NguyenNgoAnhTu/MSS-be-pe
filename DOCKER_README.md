# MSS Microservices - Docker Deployment Guide

## Tổng Quan (Overview)

Project này bao gồm 4 microservices và 1 PostgreSQL database:
- **MSAccount** (Port 8081) - Service quản lý tài khoản và authentication
- **MSBrand** (Port 8082) - Service quản lý thương hiệu
- **MSBlindBox** (Port 8083) - Service quản lý blind box
- **APIGateway** (Port 8084) - API Gateway cho tất cả services
- **PostgreSQL** (Port 5432) - Database server

## Yêu Cầu (Requirements)

- Docker Desktop hoặc Docker Engine (version 20.10+)
- Docker Compose (version 2.0+)
- RAM tối thiểu: 4GB
- Disk space: ~5GB

## Cấu Trúc Thư Mục (Directory Structure)

```
MSS-be-pe/
├── docker-compose.yml          # File cấu hình chính
├── init-db.sql                 # Script khởi tạo databases
├── MSAccount_SE181559/
│   ├── Dockerfile
│   ├── .dockerignore
│   └── src/
├── MSBrand_SE181559/
│   ├── Dockerfile
│   ├── .dockerignore
│   └── src/
├── MSBlindBox_SE181559/
│   ├── Dockerfile
│   ├── .dockerignore
│   └── src/
└── APIGateway_SE181559/
    ├── Dockerfile
    ├── .dockerignore
    └── src/
```

## Cách Sử Dụng (Usage)

### 1. Build và Chạy Tất Cả Services

```bash
# Di chuyển vào thư mục root
cd D:\Code_ki8\MSS\MSS-be-pe

# Build và start tất cả services
docker-compose up --build
```

**Lưu ý:** Lần đầu tiên build có thể mất 5-10 phút vì cần download dependencies.

### 2. Chạy Ở Chế Độ Background (Detached Mode)

```bash
docker-compose up -d --build
```

### 3. Xem Logs

```bash
# Xem logs của tất cả services
docker-compose logs -f

# Xem logs của một service cụ thể
docker-compose logs -f account-service
docker-compose logs -f brand-service
docker-compose logs -f blindbox-service
docker-compose logs -f api-gateway
docker-compose logs -f postgres
```

### 4. Kiểm Tra Status

```bash
# Xem status của các containers
docker-compose ps

# Kiểm tra health của services
docker ps
```

### 5. Stop Services

```bash
# Stop tất cả services (giữ lại data)
docker-compose stop

# Stop và xóa containers (giữ lại volumes/data)
docker-compose down

# Stop, xóa containers VÀ xóa volumes/data
docker-compose down -v
```

### 6. Restart Service Cụ Thể

```bash
# Restart một service
docker-compose restart account-service

# Rebuild và restart một service
docker-compose up -d --build account-service
```

## Ports Mapping

| Service | Container Port | Host Port | URL |
|---------|---------------|-----------|-----|
| PostgreSQL | 5432 | 5432 | localhost:5432 |
| MSAccount | 8081 | 8081 | http://localhost:8081 |
| MSBrand | 8082 | 8082 | http://localhost:8082 |
| MSBlindBox | 8083 | 8083 | http://localhost:8083 |
| APIGateway | 8084 | 8084 | http://localhost:8084 |

## API Endpoints (via API Gateway)

```
# Authentication APIs
http://localhost:8084/api/auth/**

# Brand APIs
http://localhost:8084/api/brands/**

# BlindBox APIs
http://localhost:8084/api/blindboxes/**
```

## Database Configuration

### Thông Tin Kết Nối (Connection Info)

```
Host: localhost
Port: 5432
Username: postgres
Password: 12345

Databases:
- mss301summer25dbaccount
- mss301summer25dbbrand
- mss301summer25dbblindbox
```

### Kết Nối Database Từ Host Machine

```bash
# Using psql
psql -h localhost -U postgres -d mss301summer25dbaccount

# Using pgAdmin or DBeaver
Host: localhost
Port: 5432
```

## Troubleshooting

### 1. Port Đã Được Sử Dụng

Nếu gặp lỗi "port is already allocated":

```bash
# Kiểm tra process đang sử dụng port
# Windows
netstat -ano | findstr :8081

# Linux/Mac
lsof -i :8081

# Stop các services cũ
docker-compose down
```

### 2. Build Lỗi

```bash
# Xóa cache và rebuild
docker-compose build --no-cache

# Xóa tất cả images cũ
docker system prune -a
```

### 3. Database Connection Failed

```bash
# Kiểm tra PostgreSQL đã ready chưa
docker-compose logs postgres

# Restart database
docker-compose restart postgres

# Nếu vẫn lỗi, xóa volume và tạo lại
docker-compose down -v
docker-compose up -d
```

### 4. Service Không Start

```bash
# Xem logs để debug
docker-compose logs -f [service-name]

# Kiểm tra health check
docker inspect [container-name]

# Restart service
docker-compose restart [service-name]
```

## Lệnh Hữu Ích (Useful Commands)

```bash
# Xem resource usage
docker stats

# Vào trong container
docker exec -it account-service sh
docker exec -it postgres psql -U postgres

# Xóa tất cả unused images, containers, volumes
docker system prune -a --volumes

# Xem networks
docker network ls
docker network inspect mss-network

# Backup database
docker exec mss-postgres pg_dump -U postgres mss301summer25dbaccount > backup.sql

# Restore database
docker exec -i mss-postgres psql -U postgres mss301summer25dbaccount < backup.sql
```

## Production Deployment

### 1. Thay Đổi Credentials

Đổi password và credentials trong `docker-compose.yml`:

```yaml
environment:
  DB_PASSWORD: <your-secure-password>
  POSTGRES_PASSWORD: <your-secure-password>
```

### 2. Sử Dụng Environment File

Tạo file `.env`:

```env
DB_PASSWORD=secure-password
JWT_SECRET=your-jwt-secret
```

Update `docker-compose.yml`:

```yaml
env_file:
  - .env
```

### 3. Resource Limits

Thêm resource limits trong `docker-compose.yml`:

```yaml
services:
  account-service:
    deploy:
      resources:
        limits:
          cpus: '0.5'
          memory: 512M
        reservations:
          memory: 256M
```

### 4. Logging Configuration

```yaml
logging:
  driver: "json-file"
  options:
    max-size: "10m"
    max-file: "3"
```

## Development vs Production

### Development Mode

```bash
# Sử dụng default docker-compose.yml
docker-compose up
```

### Production Mode

```bash
# Sử dụng production override
docker-compose -f docker-compose.yml -f docker-compose.prod.yml up -d
```

## Contact & Support

Nếu gặp vấn đề, vui lòng liên hệ team development hoặc tạo issue trên repository.

---

**Lưu Ý:** Đảm bảo đã stop tất cả Maven processes đang chạy trước khi start Docker containers để tránh port conflicts.

```bash
# Stop Maven processes
# Windows: Tìm và kill Java processes trong Task Manager
# Linux/Mac:
pkill -f "spring-boot:run"
```