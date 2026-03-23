# gatewayx-discovery

> GatewayX 프로젝트의 Service Discovery (Eureka Server) 모듈

이 저장소는 [GatewayX 모노레포](https://github.com/JinHyukShin/gatewayx)에서 분리된 마이크로서비스입니다.

## 개요

Netflix Eureka 기반 서비스 레지스트리입니다. 모든 마이크로서비스가 이 서버에 등록되고,
서비스 간 통신 시 이 서버를 통해 인스턴스를 탐색합니다.

## 기술 스택

- Java 25, Spring Boot 3.4.4
- Spring Cloud 2024.0.1 (Netflix Eureka Server)

## 실행 방법

```bash
# 빌드
./gradlew build

# 실행
./gradlew bootRun
```

기본 포트: `8761`
Eureka Dashboard: `http://localhost:8761`

### Docker

```bash
docker build -t gatewayx-discovery .
docker run -p 8761:8761 gatewayx-discovery
```

## 모노레포

전체 프로젝트 구조는 [모노레포](https://github.com/JinHyukShin/gatewayx)를 참고하세요.
