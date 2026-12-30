# Day 38: SOLID Clinic and Pattern Lab

A small Spring Boot project with five SOLID violations and refactors, plus a payment flow demonstrating Strategy, Factory, Adapter, and Builder.

## SOLID Clinic

See `SolidExamples.java` for each intentionally flawed example and its refactor:

| Principle | Violation | Refactor |
|---|---|---|
| Single Responsibility | Invoice calculates and prints | Separate calculation and formatting |
| Open/Closed | Discount calculator switches on customer type | Add discount policies through an interface |
| Liskov Substitution | Square changes the behavior expected of Rectangle | Use independent shapes with a shared area contract |
| Interface Segregation | Basic printer must implement scanning | Split printing and scanning interfaces |
| Dependency Inversion | Report service constructs a concrete database | Inject a storage abstraction |

## Pattern Lab

- **Strategy:** `CardPaymentStrategy` and `WalletPaymentStrategy` implement `PaymentStrategy`.
- **Factory:** `PaymentProviderFactory` selects a strategy from Spring's map of named beans.
- **Adapter:** `FakePaymentGatewayAdapter` adapts `FakeThirdPartyGateway` to `PaymentGateway`.
- **Builder:** `PaymentReceipt.Builder` creates payment receipts.

Run the app with `mvn spring-boot:run`, then submit a payment:

```shell
curl -X POST http://localhost:8080/payments ^
  -H "Content-Type: application/json" ^
  -d "{\"provider\":\"card\",\"amount\":25.50}"
```

Use `wallet` as the other provider. Unknown providers and invalid payment amounts are rejected.

Run tests with `mvn test`.
