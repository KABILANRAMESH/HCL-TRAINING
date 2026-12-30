# Class Diagram

```mermaid
classDiagram
    class AppointmentService {
        -AppointmentValidator validator
        -AppointmentRepository repository
        -NotificationService notificationService
        +bookAppointment(Appointment)
    }
    class AppointmentValidator {
        +validate(Appointment)
    }
    class AppointmentRepository {
        <<interface>>
        +save(Appointment)
    }
    class InMemoryAppointmentRepository
    class NotificationService {
        -NotificationStrategy strategy
        +sendConfirmation(String)
    }
    class NotificationStrategy {
        <<interface>>
        +send(String, String)
    }
    class EmailNotificationStrategy
    class SmsNotificationStrategy
    class PaymentStrategy {
        <<interface>>
        +pay(double)
    }
    class PaymentFactory {
        +create(String)$ PaymentStrategy
    }
    class SmsAdapter
    class ExternalSmsGateway
    class Invoice {
        +builder()$ Builder
    }

    AppointmentService --> AppointmentValidator
    AppointmentService --> AppointmentRepository
    AppointmentService --> NotificationService
    InMemoryAppointmentRepository ..|> AppointmentRepository
    NotificationService --> NotificationStrategy
    EmailNotificationStrategy ..|> NotificationStrategy
    SmsNotificationStrategy ..|> NotificationStrategy
    SmsAdapter ..|> NotificationStrategy
    SmsAdapter --> ExternalSmsGateway
    PaymentStrategy <|.. UpiPaymentStrategy
    PaymentStrategy <|.. CashPaymentStrategy
    PaymentFactory ..> PaymentStrategy
```
