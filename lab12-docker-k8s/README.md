# lab12-docker-k8s

Dockerizing a Spring Boot application and deploying to Kubernetes.

## Docker

```bash
# Build the image
docker build -t docker-k8s-demo:1.0.0 .

# Run with docker-compose (app + PostgreSQL)
docker-compose up -d

# Stop
docker-compose down
```

## Kubernetes

```bash
# Apply all manifests
kubectl apply -f k8s/namespace.yaml
kubectl apply -f k8s/secret.yaml
kubectl apply -f k8s/postgres-pvc.yaml
kubectl apply -f k8s/postgres-deployment.yaml
kubectl apply -f k8s/deployment.yaml

# Check status
kubectl get pods -n spring-app
kubectl get services -n spring-app
```
