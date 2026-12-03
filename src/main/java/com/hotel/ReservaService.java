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
        //2.
        if (!habitacion.matches("^[1-3][0-9]{2}$")) {
            return "Ingrese una habitación valida";
        }

        //3.
        String soloLetras = cliente.replaceAll("\\s+", "");
        if (!cliente.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$") || soloLetras.length() < 4) {
            return "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";

        }

        //4.
        if (!fechaReserva.isAfter(LocalDate.now())) {
            return "Debe ingresar una fecha valida";
        }

        //5.
        reservaRepository.guardarReserva(habitacion, cliente, fechaReserva);
        return "El registro ha sido exitoso";
        //-----
    }

}
