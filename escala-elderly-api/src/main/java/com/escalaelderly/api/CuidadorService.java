package com.escalaelderly.api;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Service;

/** Guarda os cuidadores em memória enquanto a aplicação estiver rodando. */
@Service
public class CuidadorService {

    private final Map<Long, Cuidador> cuidadores = new ConcurrentHashMap<>();

    public CuidadorService() {
        carregarDadosIniciais();
    }

    public List<Cuidador> listar() {
        List<Cuidador> lista = new ArrayList<>(cuidadores.values());
        lista.sort(Comparator.comparing(Cuidador::id));
        return lista;
    }

    /** Mesma carga do Caregive.json do frontend: id 3 é sempre o Carlos Rocha. */
    private void carregarDadosIniciais() {
        adicionar(new Cuidador(1L, "Ana Souza", StatusCuidador.PRESENTE, "Diurno (07h - 19h)", "Quarto 01", "(11) 99999-0001"));
        adicionar(new Cuidador(2L, "Lucas Lima", StatusCuidador.PRESENTE, "Diurno (07h - 19h)", "Quarto 02", "(11) 99999-0002"));
        adicionar(new Cuidador(3L, "Carlos Rocha", StatusCuidador.PRESENTE, "Diurno (07h - 19h)", "Quarto 03", "(11) 99999-0003"));
        adicionar(new Cuidador(4L, "Mariana Costa", StatusCuidador.PRESENTE, "Noturno (19h - 07h)", "Quarto 04", "(11) 99999-0004"));
        adicionar(new Cuidador(5L, "Beatriz Alves", StatusCuidador.FOLGA, "Folguista", "-", "(11) 99999-0005"));
        adicionar(new Cuidador(6L, "Rafael Nunes", StatusCuidador.FOLGA, "Folguista", "-", "(11) 99999-0006"));
    }

    private void adicionar(Cuidador cuidador) {
        cuidadores.put(cuidador.id(), cuidador);
    }
}