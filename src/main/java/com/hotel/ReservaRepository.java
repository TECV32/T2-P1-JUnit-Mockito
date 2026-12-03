package com.hotel;
import java.time.LocalDate;

public interface ReservaRepository {
    void guardarReserva(String habitación, String cliente, LocalDate fechaReserva);
}
