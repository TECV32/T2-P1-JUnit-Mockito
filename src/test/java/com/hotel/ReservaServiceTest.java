package com.hotel;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ReservaServiceTest {

    @Mock
    private ReservaRepository reservaRepository;

    @InjectMocks
    private ReservaService reservaService;

    // Separación

    // 1.
    @Test
    void test1_camposEnBlanco_debeRetornarError() {
        String resultado = reservaService.registrarHabitacion("", "Carlos Perez", LocalDate.now().plusDays(1));
        assertEquals("Debe ingresar los datos requeridos", resultado);
        verifyNoInteractions(reservaRepository);
    }

    // 2.
    @Test
    void test2_habitacionInvalida_debeRetornarError() {
        String resultado = reservaService.registrarHabitacion("405", "Carlos Perez", LocalDate.now().plusDays(1));
        assertEquals("Ingrese una habitación valida", resultado);
        verifyNoInteractions(reservaRepository);
    }

    //3.
    @Test
    void test3_nombreClienteInvalido_debeRetornarError() {
        String resultado = reservaService.registrarHabitacion("105", "Ana", LocalDate.now().plusDays(1));
        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verifyNoInteractions(reservaRepository);
    }

    //4.
    @Test
    void test4_fechaReservaInvalida_debeRetornarError() {
        String resultado = reservaService.registrarHabitacion("201", "Carlos Perez", LocalDate.now());
        assertEquals("Debe ingresar una fecha valida", resultado);
        verifyNoInteractions(reservaRepository);
    }

    //5.
    @Test
    void test5_datosValidos_debeRegistrarExitosamente() {
        LocalDate fechaFutura = LocalDate.now().plusDays(3);
        String resultado = reservaService.registrarHabitacion("302", "Carlos Perez", fechaFutura);

        assertEquals("El registro ha sido exitoso", resultado);
        verify(reservaRepository, times(1)).guardarReserva("302", "Carlos Perez", fechaFutura);
    }

}
