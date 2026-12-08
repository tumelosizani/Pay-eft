# Contributing to Pay-eft

Thank you for your interest in contributing to **Pay-eft**!

## Getting Started

### Prerequisites

- **JDK 25** (as configured in CI)
- **Docker & Docker Compose** (for PostgreSQL, Zookeeper, and Kafka)

### Local Setup

1. Fork and clone the repository:
   ```bash
   git clone https://github.com/tumelosizani/Pay-eft.git
   cd Pay-eft
   ```
2. Start supporting infrastructure (PostgreSQL, Zookeeper, Kafka):
   ```bash
   docker compose up -d
   ```
3. Build and run tests across all modules:
   ```bash
   ./gradlew build
   ```
   On Windows PowerShell:
   ```powershell
   .\gradlew.bat build
   ```

## Repository Structure

- `gateway-service` — Payment initiation and orchestration entry point
- `customer-service` — Customer identity verification
- `consent-service` — Consent management and 2FA triggering
- `twofa-service` — OTP / push 2FA handling
- `transaction-service` — Finalized transaction recording and queries
- `common-events` — Shared Kafka event contracts
- `build-logic` — Shared Gradle conventions

## Making Changes

1. Create a feature or fix branch from `master`:
   ```bash
   git checkout -b feat/short-description
   ```
2. Keep changes focused and atomic.
3. Add or update tests for any new behavior or bug fix.
4. Ensure `./gradlew build` passes before opening a pull request.
5. Fill out the Pull Request template when submitting your PR against `master`.

## Reporting Bugs & Security Issues

- For bugs and feature ideas, please use the issue templates under **Issues**.
- For security vulnerabilities, please follow [SECURITY.md](SECURITY.md) and report privately.
