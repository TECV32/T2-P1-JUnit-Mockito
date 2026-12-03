package com.hotel;

import java.time.LocalDate;

public class ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    //1.
    public String registrarHabitacion(String habitacion, String cliente, LocalDate fechaReserva) {
        if (habitacion == null || habitacion.trim().isEmpty() ||
                cliente == null || cliente.trim().isEmpty() ||
                fechaReserva == null) {
            return "Debe ingresar los datos requeridos";
        }
        return "";
    }

    //2.

}
