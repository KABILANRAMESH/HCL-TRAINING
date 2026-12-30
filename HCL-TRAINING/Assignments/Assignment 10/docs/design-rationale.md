# Design Rationale

## 1. Single Responsibility Principle
The original appointment manager mixed validation, persistence, and email sending. The refactored design assigns validation to `AppointmentValidator`, persistence to `AppointmentRepository`, and notification delivery to notification classes. `AppointmentService` coordinates the workflow.

## 2. Strategy Pattern
`NotificationStrategy` defines a common `send` operation. `EmailNotificationStrategy` and `SmsNotificationStrategy` provide interchangeable algorithms. The notification service depends on the interface.

## 3. Constructor Injection and Dependency Inversion
`AppointmentService` receives its validator, repository, and notification service through its constructor. `NotificationService` receives `NotificationStrategy`, an abstraction, rather than constructing a concrete notifier.

## 4. Other Patterns
- Factory: `PaymentFactory` creates a UPI or cash payment strategy based on the requested payment type.
- Adapter: `SmsAdapter` wraps `ExternalSmsGateway` so it can be used through `NotificationStrategy`.
- Repository: `AppointmentRepository` separates appointment persistence from business logic.
- Builder: `Invoice.Builder` makes invoice construction readable when optional fields are added.

## 5. Avoiding Unnecessary Patterns
Patterns add types, indirection, and maintenance overhead. If a requirement is simple and unlikely to vary, a direct implementation may be clearer. Introduce a pattern when it addresses a real need such as interchangeable behavior, external integration, complex object creation, or separation of persistence.

## Conclusion
The design separates responsibilities, reduces coupling, and makes behavior easier to replace and test without adding patterns where they provide no practical benefit.
