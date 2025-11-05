#!/bin/bash

# MSS Microservices Deployment Script
# Author: Claude Code
# Description: Script to build and deploy all microservices using Docker Compose

set -e

echo "=========================================="
echo "  MSS Microservices Deployment"
echo "=========================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Function to print colored messages
print_success() {
    echo -e "${GREEN}✓ $1${NC}"
}

print_warning() {
    echo -e "${YELLOW}⚠ $1${NC}"
}

print_error() {
    echo -e "${RED}✗ $1${NC}"
}

# Check if Docker is installed
if ! command -v docker &> /dev/null; then
    print_error "Docker is not installed. Please install Docker first."
    exit 1
fi

# Check if Docker Compose is installed
if ! command -v docker-compose &> /dev/null; then
    print_error "Docker Compose is not installed. Please install Docker Compose first."
    exit 1
fi

print_success "Docker and Docker Compose are installed"

# Stop existing containers
echo ""
echo "Stopping existing containers..."
docker-compose down 2>/dev/null || true
print_success "Stopped existing containers"

# Clean up old images (optional)
read -p "Do you want to remove old images and rebuild from scratch? (y/N): " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
    echo "Removing old images..."
    docker-compose down --rmi all 2>/dev/null || true
    print_success "Removed old images"
fi

# Build and start services
echo ""
echo "Building and starting services..."
echo "This may take several minutes on first run..."
docker-compose up --build -d

# Wait for services to be ready
echo ""
echo "Waiting for services to start..."
sleep 10

# Check service health
echo ""
echo "Checking service health..."

services=("postgres" "account-service" "brand-service" "blindbox-service" "api-gateway")
ports=(5432 8081 8082 8083 8084)

for i in "${!services[@]}"; do
    service="${services[$i]}"
    port="${ports[$i]}"

    if docker ps | grep -q "$service"; then
        print_success "$service is running on port $port"
    else
        print_error "$service failed to start"
        docker-compose logs "$service"
    fi
done

# Display logs command
echo ""
echo "=========================================="
echo "  Deployment Complete!"
echo "=========================================="
echo ""
echo "Services are running at:"
echo "  - PostgreSQL:   http://localhost:5432"
echo "  - MSAccount:    http://localhost:8081"
echo "  - MSBrand:      http://localhost:8082"
echo "  - MSBlindBox:   http://localhost:8083"
echo "  - API Gateway:  http://localhost:8084"
echo ""
echo "Useful commands:"
echo "  View logs:          docker-compose logs -f"
echo "  View logs (service): docker-compose logs -f account-service"
echo "  Stop services:      docker-compose down"
echo "  Restart service:    docker-compose restart account-service"
echo ""
print_warning "To view real-time logs, run: docker-compose logs -f"