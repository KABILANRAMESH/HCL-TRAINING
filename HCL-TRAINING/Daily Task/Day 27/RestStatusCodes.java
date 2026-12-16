
/*
 * DAY 27 - REST DESIGN PRINCIPLES
 * Project: Hospital OPD Management System
 *
 * Common HTTP status codes used in REST APIs.
 */

public class RestStatusCodes {

    public static void main(String[] args) {

        System.out.println("HOSPITAL OPD - HTTP STATUS CODES");
        System.out.println("--------------------------------");

        // 2xx - Success
        System.out.println("200 - OK: Request successful");
        System.out.println("201 - CREATED: Resource created");
        System.out.println("204 - NO CONTENT: Successful with no response body");

        // 4xx - Client Errors
        System.out.println("400 - BAD REQUEST: Invalid request");
        System.out.println("401 - UNAUTHORIZED: Authentication required or failed");
        System.out.println("403 - FORBIDDEN: Access denied");
        System.out.println("404 - NOT FOUND: Resource not found");
        System.out.println("409 - CONFLICT: Resource conflict");
        System.out.println("422 - UNPROCESSABLE ENTITY: Validation error");

        // 5xx - Server Errors
        System.out.println("500 - INTERNAL SERVER ERROR: Unexpected server error");
    }
}
