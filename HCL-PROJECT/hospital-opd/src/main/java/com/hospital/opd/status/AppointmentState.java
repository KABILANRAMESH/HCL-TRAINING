
package com.hospital.opd.status;

public sealed interface AppointmentState
        permits AppointmentState.Booked,
        AppointmentState.Confirmed,
        AppointmentState.CheckedIn,
        AppointmentState.InConsultation,
        AppointmentState.Completed,
        AppointmentState.Cancelled {

    record Booked() implements AppointmentState {}

    record Confirmed() implements AppointmentState {}

    record CheckedIn() implements AppointmentState {}

    record InConsultation() implements AppointmentState {}

    record Completed() implements AppointmentState {}

    record Cancelled() implements AppointmentState {}
}
