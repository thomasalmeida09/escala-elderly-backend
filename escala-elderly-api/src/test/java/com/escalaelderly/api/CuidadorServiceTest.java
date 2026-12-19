package com.escalaelderly.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

class CuidadorServiceTest {

    private final CuidadorService service = new CuidadorService();

    @Test
    void cargaInicialTemSeisCuidadores() {
        assertEquals(6, service.listar().size());
    }

    @Test
    void idTresESempreOCarlosRocha() {
        List<Cuidador> lista = service.listar();
        Cuidador terceiro = lista.get(2);
        assertEquals(3L, terceiro.id());
        assertEquals("Carlos Rocha", terceiro.nome());
        assertEquals(StatusCuidador.PRESENTE, terceiro.status());
    }
}
