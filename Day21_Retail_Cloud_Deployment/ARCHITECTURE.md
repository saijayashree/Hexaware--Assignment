# Day 21 – Set 1: Cloud Architecture and Service Comparison

## 1. AWS deployment architecture

```mermaid
flowchart TD
    U[Customers - up to 5,000 concurrent users] --> ALB[AWS Application Load Balancer]
    ALB --> APP[Java Order App - ECS on Fargate]
    APP --> DB[(Amazon RDS for MySQL 8.4)]
    APP --> S3[Amazon S3 - order documents and files]
    APP --> CW[Amazon CloudWatch - logs, metrics and alarms]
    ALB --> CW
    DB --> CW
```

The load balancer distributes incoming requests across multiple application tasks. The application tier can scale out during sales events. The database is managed separately and should be sized, monitored and load-tested for peak traffic. Object storage holds files rather than storing large documents inside application containers.

## 2. AWS and Azure service mapping

| Component | AWS choice | Azure equivalent |
|---|---|---|
| Load balancer | Application Load Balancer (ALB) | Azure Application Gateway |
| Java application containers | Amazon ECS with AWS Fargate | Azure Container Apps |
| Managed MySQL 8.4 | Amazon RDS for MySQL (confirm engine-version availability in target region before deployment) | Azure Database for MySQL Flexible Server (confirm supported version/region) |
| Object storage | Amazon S3 | Azure Blob Storage |
| Monitoring and logs | Amazon CloudWatch | Azure Monitor and Log Analytics |

## 3. Service models

| Component | Typical service model | Reason |
|---|---|---|
| Application Load Balancer / Application Gateway | PaaS | Cloud provider operates the load-balancing service. |
| ECS Fargate / Azure Container Apps | PaaS | Provider manages the underlying compute platform; team supplies the container and app. |
| RDS MySQL / Azure Database for MySQL | PaaS | Provider manages database infrastructure and routine platform operations; customer manages data and configuration. |
| S3 / Blob Storage | PaaS | Provider operates the storage service; customer manages objects, access and retention. |
| CloudWatch / Azure Monitor | PaaS | Provider supplies monitoring and telemetry platform. |

SaaS is not the main model in this architecture because the retailer is deploying its own application rather than consuming a complete end-user software product.

## 4. Scaling and operational notes
- Use multiple application instances across availability zones.
- Configure health checks and autoscaling based on CPU, memory, request count or queue depth.
- Use database connection pooling; do not open an unlimited number of database connections.
- Monitor database CPU, storage, connections, slow queries and replication/backup health.
- Store secrets in a managed secret store, not in source code or the container image.
- Load-test the full system to validate the 5,000-concurrent-user target. This diagram is a logical design, not proof of capacity.
