package com.hotel;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    public String registrarHabitacion(String habitacion, String cliente, LocalDate fechaReserva) {
        return ""; // Implementaremos paso a paso con TDD
    }
}
