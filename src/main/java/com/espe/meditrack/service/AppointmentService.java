package com.espe.meditrack.service;

import com.espe.meditrack.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.Collections;
import java.util.List;

@Service
public class AppointmentService {

    public Flux<Appointment> getValidAppointments() {
        return Flux.just(
                        new Appointment("A1", "Juan Perez", "Cardiologia",
                                50.0, List.of("juan@mail.com")),
                        new Appointment("A2", "Maria Lopez", "Pediatria",
                                30.0, List.of("maria@mail.com", "tutor@mail.com")),
                        new Appointment("A3", "Carlos Ruiz", "Cardiologia",
                                0.0, List.of("carlos@mail.com")),
                        new Appointment("A4", "Ana Torres", "Dermatologia",
                                40.0, Collections.emptyList()),
                        new Appointment("A5", "Luis Vera", "Pediatria",
                                25.0, List.of("luis@mail.com"))
                )
                .filter(appointment -> appointment.getCostUsd() != null
                        && appointment.getCostUsd() > 0
                        && appointment.getNotifyEmails() != null
                        && !appointment.getNotifyEmails().isEmpty())
                .map(appointment -> new Appointment(
                        appointment.getId(),
                        appointment.getPatientName(),
                        appointment.getSpecialty().toUpperCase(),
                        appointment.getCostUsd(),
                        appointment.getNotifyEmails()))
                .defaultIfEmpty(new Appointment(
                        "N/A", "Sin pacientes", "GENERAL", 0.0,
                        Collections.emptyList()));
    }

    public Mono<Appointment> findById(String id) {
        return getValidAppointments()
                .filter(appointment -> appointment.getId().equals(id))
                .next()
                .switchIfEmpty(Mono.error(
                        new AppointmentNotFoundException(
                                "No se encontro la cita con id: " + id)));
    }

    public static class AppointmentNotFoundException extends RuntimeException {
        public AppointmentNotFoundException(String message) {
            super(message);
        }
    }
}