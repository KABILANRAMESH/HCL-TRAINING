
/*
 * DAY 27 - REST DESIGN PRINCIPLES
 * Project: Hospital OPD Management System
 *
 * Examples of the five HTTP methods used in REST APIs.
 */

public class RestApiExamples {

    // 1. GET - Retrieve information
    // Example: GET /api/v1/patients
    public void getPatients() {
        System.out.println("GET: Retrieve all patients");
    }

    // 2. POST - Create a new resource
    // Example: POST /api/v1/appointments
    public void bookAppointment() {
        System.out.println("POST: Book a new appointment");
    }

    // 3. PUT - Update an existing resource
    // Example: PUT /api/v1/patients/{id}
    public void updatePatient() {
        System.out.println("PUT: Update patient details");
    }

    // 4. PATCH - Partially update a resource
    // Example: PATCH /api/v1/appointments/{id}/cancel
    public void cancelAppointment() {
        System.out.println("PATCH: Cancel an appointment");
    }

    // 5. DELETE - Remove a resource
    // Example: DELETE /api/v1/patients/{id}
    public void deletePatient() {
        System.out.println("DELETE: Delete a patient record");
    }

    public static void main(String[] args) {

        RestApiExamples examples = new RestApiExamples();

        examples.getPatients();
        examples.bookAppointment();
        examples.updatePatient();
        examples.cancelAppointment();
        examples.deletePatient();
    }
}
