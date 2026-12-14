# Hospital OPD Management System – Spring Bean Plan

## 1. Services

| Service | Responsibility |
|---|---|
| PatientService | Register and manage patients |
| DoctorService | Manage doctor details and schedules |
| AppointmentService | Book and cancel appointments |
| TokenService | Generate OPD tokens |
| BillingService | Manage patient bills |
| PrescriptionService | Manage prescriptions |
| NotificationService | Send appointment reminders |

## 2. Repositories

| Repository | Responsibility |
|---|---|
| PatientRepository | Access patient data |
| DoctorRepository | Access doctor data |
| AppointmentRepository | Access appointment data |
| BillRepository | Access billing data |
| PrescriptionRepository | Access prescription data |

## 3. Strategies

| Strategy | Responsibility |
|---|---|
| EmailNotificationSender | Send email notifications |
| SmsNotificationSender | Send SMS notifications |
| PaymentStrategy | Handle different payment methods |

## 4. Dependency Injection

- Use `@Service` for service classes.
- Use `@Repository` for repository classes.
- Use `@Component` for notification strategies.
- Use constructor injection to provide dependencies.
- Use `@Qualifier` to select a specific notification implementation.
- Use `@Primary` to define the default implementation.

## 5. Example Dependency Flow

AppointmentController → AppointmentService → AppointmentRepository

AppointmentService → NotificationService → EmailNotificationSender / SmsNotificationSender

## 6. Bean Scope

- Singleton: Services and repositories use the default singleton scope.
- Prototype: Use only when a new object is required for each request from the Spring container.

## 7. Conclusion

Spring IoC and Dependency Injection help manage application objects and their dependencies. This makes the Hospital OPD Management System easier to maintain, test and extend.