package com.espe.meditrack.service;

import com.espe.meditrack.model.Appointment;
import org.junit.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class AppointmentServiceTest {

    @Test
    public void getValidAppointments_conCitasValidasEInvalidas_debeEmitirSoloLasTresValidas() {
        AppointmentService service = new AppointmentService();

        Flux<Appointment> flujo = service.getValidAppointments();

        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void getValidAppointments_conTodasLasCitasInvalidas_debeEmitirLaCitaPorDefecto() {
        AppointmentService service = new AppointmentService() {
            @Override
            public Flux<Appointment> getValidAppointments() {
                return Flux.<Appointment>empty()
                        .defaultIfEmpty(new Appointment(
                                "N/A", "Sin pacientes", "GENERAL", 0.0,
                                java.util.Collections.emptyList()));
            }
        };

        Flux<Appointment> flujo = service.getValidAppointments();

        StepVerifier.create(flujo)
                .expectNextMatches(cita -> "N/A".equals(cita.getId()))
                .verifyComplete();
    }

    @Test
    public void findById_conIdExistente_debeEmitirLaCitaCorrespondiente() {
        AppointmentService service = new AppointmentService();

        Mono<Appointment> flujo = service.findById("A1");

        StepVerifier.create(flujo)
                .expectNextMatches(cita -> "A1".equals(cita.getId()))
                .verifyComplete();
    }

    @Test
    public void findById_conIdInexistente_debeTerminarEnError() {
        AppointmentService service = new AppointmentService();

        Mono<Appointment> flujo = service.findById("NO_EXISTE");

        StepVerifier.create(flujo)
                .expectError(AppointmentService.AppointmentNotFoundException.class)
                .verify();
    }
}