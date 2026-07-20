package edu.pe.cibertec.infracciones.service.impl;

import edu.pe.cibertec.infracciones.exception.MultaNotFoundException;
import edu.pe.cibertec.infracciones.exception.PagoYaRealizadoException;
import edu.pe.cibertec.infracciones.model.EstadoMulta;
import edu.pe.cibertec.infracciones.model.Multa;
import edu.pe.cibertec.infracciones.repository.MultaRepository;
import edu.pe.cibertec.infracciones.repository.PagoRepository;
import org.hibernate.boot.internal.Extends;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PagoServiceImplTest {

    @Mock
    private PagoRepository pagoRepository;

    @Mock
    private MultaRepository multaRepository;

    @InjectMocks
    private PagoServiceImpl pagoServiceImpl;

    /// Dada un id de multa intexiste, cuando se procesa el pago, entonces lanza MultaNotFoundException
    @Test
    @DisplayName("Dada un id de multa intexiste, cuando se procesa el pago, entonces lanza MultaNotFoundException")
    void procesarPagoConMultaInexistenteLanzaExcepcion(){
        Long multaId = 99999L;

        when(multaRepository.findById(multaId)).thenReturn(Optional.empty());

        assertThrows(MultaNotFoundException.class, () -> pagoServiceImpl.procesarPago(multaId));

    }

    /// Dada una multa con estado PAGADA, cuando se procesa el pago, entonces se lanza PagoYaRealizado
    @Test
    @DisplayName("Dada una multa con estado PAGADA, cuando se procesa el pago, entonces se lanza PagoYaRealizado")

    void procesarPagoConMultaYaPagadaLanzaException(){
        Long multaId = 1L;
        Multa multa = new Multa();
        multa.setId(multaId);
        multa.setEstado(EstadoMulta.PAGADA);

        when(multaRepository.findById(multaId)).thenReturn(Optional.of(multa));

        assertThrows(PagoYaRealizadoException.class, () -> pagoServiceImpl.procesarPago(multaId));
    }

}