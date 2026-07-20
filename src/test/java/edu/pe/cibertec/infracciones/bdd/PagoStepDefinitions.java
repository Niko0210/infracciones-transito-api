package edu.pe.cibertec.infracciones.bdd;

import edu.pe.cibertec.infracciones.repository.MultaRepository;
import edu.pe.cibertec.infracciones.repository.PagoRepository;
import edu.pe.cibertec.infracciones.service.impl.PagoServiceImpl;
import io.cucumber.java.en.Given;

import java.util.Optional;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PagoStepDefinitions {

    private final MultaRepository multaRepository = mock(MultaRepository.class);
    private final PagoRepository pagoRepository = mock(PagoRepository.class);

    private final PagoServiceImpl pagoService = new PagoServiceImpl(pagoRepository, multaRepository);

    @Given("que no existe la multa con id {long}")
    public void queNoExisteLaMultaConId(Long multaId){
        when(multaRepository.findById(multaId)).thenReturn(Optional.empty());
    }

}
