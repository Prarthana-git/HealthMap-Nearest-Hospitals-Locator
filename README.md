# HealthMap-Nearest-Hospitals-Locator
A Java Spring Boot backend service that returns the nearest hospitals based on user location (latitude &amp; longitude).  The backend is deployed on AWS ECS Fargate with an ALB and optionally exposed via API Gateway.

AWS Services Used
- **DynamoDB:** Stores hospital data (name, address, latitude, longitude, specialties)
- **ECS + Fargate:** Runs the containerized Spring Boot application
- **ALB:** Routes HTTP traffic to ECS tasks
- **API Gateway (optional):** Provides public REST endpoint
- **CloudWatch:** Monitors logs and performance

Features
- Accepts user location via REST API
- Returns nearest hospitals sorted by distance
- Haversine formula used for distance calculation
- Configurable for adding new hospitals

Prerequisites
- Java 17+
- Maven
- Docker (for container)
- AWS CLI configured (no hardcoded credentials)
- An AWS account with ECS, ALB, DynamoDB access

Setup & Deployment
# 1. Build the project locally
mvn clean install

# 2. Build Docker image
docker build -t healthmap-hospitals-locator .

# 3. Push Docker image to AWS ECR
aws ecr create-repository --repository-name healthmap-hospitals-locator
docker tag healthmap-hospitals-locator:latest <ECR_URI>:latest
docker push <ECR_URI>:latest

# 4. Deploy on ECS Fargate
# - Create ECS cluster
# - Create Task Definition with container port 8080
# - Create ALB and Target Group
# - Configure ECS service to use ALB

# 5. Test API
curl http://<ALB_or_API_Gateway_URL>/hospitals?lat=18.9480&lon=72.8231

Notes / Tips
- Spring Boot must listen on 0.0.0.0:8080 for ECS + ALB integration
- ALB Target Group health check path should return HTTP 200
- Use CloudWatch to monitor container logs
