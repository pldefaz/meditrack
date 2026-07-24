package com.espe.meditrack.model;

import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertThrows;

public class AppointmentTest {

    @Test
    public void getters_alConstruirCita_devuelvenLosValoresRecibidos() {
        List<String> emails = new ArrayList<>(List.of("a@mail.com", "b@mail.com"));
        Appointment appointment = new Appointment("A1", "Juan Perez", "Cardiologia", 50.0, emails);
        String id = appointment.getId();
        String patientName = appointment.getPatientName();
        String specialty = appointment.getSpecialty();
        Double cost = appointment.getCostUsd();
        List<String> notifyEmails = appointment.getNotifyEmails();
        assertEquals("A1", id);
        assertEquals("Juan Perez", patientName);
        assertEquals("Cardiologia", specialty);
        assertEquals(50.0, cost, 0.0001);
        assertEquals(List.of("a@mail.com", "b@mail.com"), notifyEmails);
    }

    @Test
    public void constructor_alModificarListaOriginalLuegoDeCrear_noAlteraEstadoInterno() {
        List<String> emailsOriginales = new ArrayList<>();
        emailsOriginales.add("original@mail.com");
        Appointment appointment = new Appointment("A2", "Maria Lopez", "Pediatria", 30.0, emailsOriginales);
        emailsOriginales.add("intruso@mail.com");
        assertEquals(1, appointment.getNotifyEmails().size());
        assertEquals("original@mail.com", appointment.getNotifyEmails().get(0));
    }

    @Test
    public void getNotifyEmails_alLlamarloDosVeces_devuelveListasDistintasALaOriginal() {
        List<String> emails = new ArrayList<>(List.of("a@mail.com"));
        Appointment appointment = new Appointment("A3", "Carlos Ruiz", "Dermatologia", 40.0, emails);
        List<String> emailsDevueltos = appointment.getNotifyEmails();
        assertNotSame(emails, emailsDevueltos);
    }

    @Test
    public void getNotifyEmails_alIntentarModificarla_lanzaExcepcion() {
        Appointment appointment = new Appointment("A4", "Ana Torres", "Pediatria", 20.0, List.of("a@mail.com"));
        List<String> emailsDevueltos = appointment.getNotifyEmails();
        assertThrows(UnsupportedOperationException.class,
                () -> emailsDevueltos.add("nuevo@mail.com"));
    }
}