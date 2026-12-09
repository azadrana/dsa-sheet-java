# 09 · Deployment: Docker, Kubernetes, CI/CD

## Docker
A **container** packages the app with its runtime and libraries, so it runs the same everywhere. It's lighter than a VM because it shares the host kernel.

```dockerfile
# Multi-stage build for a Spring Boot app
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY . .
RUN ./mvnw -q -DskipTests package

FROM eclipse-temurin:17-jre                        # smaller runtime image
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
RUN useradd -r app && chown app app.jar
USER app                                            # don't run as root
EXPOSE 8080
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
```
| Term | Meaning |
|---|---|
| Image | read-only template (layers) |
| Container | running instance of an image |
| Registry | image store (Docker Hub, ECR, GHCR) |
| Volume | persistent data outside the container |
| docker compose | run several containers locally (app + Postgres + Kafka) |

Spring Boot can also build images without a Dockerfile: `./mvnw spring-boot:build-image` (Buildpacks).

## Kubernetes (K8s) essentials
| Object | Purpose |
|---|---|
| **Pod** | smallest unit: one or more containers sharing network/storage |
| **Deployment** | keeps N replicas of a pod running; rolling updates and rollbacks |
| **Service** | stable name + virtual IP + load balancing for a set of pods (discovery) |
| **Ingress / Gateway API** | HTTP routing from outside into Services |
| **ConfigMap / Secret** | configuration / sensitive configuration |
| **HPA** | Horizontal Pod Autoscaler: scale replicas on CPU/custom metrics |
| **Namespace** | logical isolation (dev, prod, team) |
| **StatefulSet** | pods with stable identity and storage (databases, Kafka) |
| **Probes** | liveness, readiness, startup |

```yaml
apiVersion: apps/v1
kind: Deployment
metadata: { name: order-service }
spec:
  replicas: 3
  selector: { matchLabels: { app: order-service } }
  template:
    metadata: { labels: { app: order-service } }
    spec:
      containers:
        - name: app
          image: ghcr.io/acme/order-service:1.4.2
          ports: [{ containerPort: 8080 }]
          resources:
            requests: { cpu: 250m, memory: 512Mi }
            limits:   { memory: 768Mi }
          readinessProbe: { httpGet: { path: /actuator/health/readiness, port: 8080 } }
          livenessProbe:  { httpGet: { path: /actuator/health/liveness,  port: 8080 } }
---
apiVersion: v1
kind: Service
metadata: { name: order-service }
spec:
  selector: { app: order-service }
  ports: [{ port: 80, targetPort: 8080 }]
```
Other services now call `http://order-service`.

## Deployment strategies
| Strategy | How | Pros / cons |
|---|---|---|
| **Rolling** (K8s default) | replace pods a few at a time | no downtime; old and new run together briefly |
| **Blue-green** | two full environments, switch traffic at once | instant rollback; double resources |
| **Canary** | send 5% → 25% → 100% of traffic to the new version | real-traffic testing, small blast radius; needs good metrics |
| **Feature flags** | deploy code off, turn on at runtime | decouple deploy from release |
| Recreate | stop all, start new | downtime; simplest |

**Backward compatibility** is a must: DB migrations in expand → migrate → contract steps; APIs versioned (`/v1`, `/v2`) or additive changes only.

## CI/CD pipeline
```
git push → build → unit tests → static analysis/security scan → build image → push to registry
        → deploy to staging → integration/contract tests → approval → canary to prod → monitor → full rollout
```
Tools: GitHub Actions, Jenkins, GitLab CI, Argo CD (GitOps: Git is the source of truth for cluster state), Helm (K8s packaging).

## Testing microservices
| Test | Scope |
|---|---|
| Unit | one class |
| Integration | service + real DB/Kafka (**Testcontainers**) |
| **Contract** | consumer and provider agree on the API (Spring Cloud Contract, Pact) without deploying both |
| End-to-end | full system; few, slow, brittle |
Test pyramid: many unit tests, some integration and contract tests, few E2E.

## Service mesh (Istio, Linkerd)
A sidecar proxy (Envoy) next to each pod handles mTLS, retries, timeouts, circuit breaking, traffic splitting (canary) and telemetry without code changes. Powerful, but adds operational complexity.

## Quick revision
- Docker image (multi-stage, non-root) → registry → K8s Deployment + Service.
- Probes: readiness for traffic, liveness for restart. HPA for scaling.
- Rolling / blue-green / canary. Backward-compatible DB and API changes.
- Contract tests + Testcontainers. GitOps with Argo CD.
