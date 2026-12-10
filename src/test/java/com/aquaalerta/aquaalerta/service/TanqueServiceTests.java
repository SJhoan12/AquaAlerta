package com.aquaalerta.aquaalerta.service;

import com.aquaalerta.aquaalerta.Tanque;
import com.aquaalerta.aquaalerta.repository.LecturaNivelRepository;
import com.aquaalerta.aquaalerta.repository.TanqueRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class TanqueServiceTests {

    @Test
    void toggleRegistraInstanteDeActivacionYLoLimpiaAlDesactivar() {
        TanqueRepository tanqueRepository = mock(TanqueRepository.class);
        LecturaNivelRepository lecturaRepository = mock(LecturaNivelRepository.class);
        TanqueService service = new TanqueService(tanqueRepository, lecturaRepository);
        Tanque tanque = new Tanque();
        tanque.setId("tanque-01");
        when(tanqueRepository.findById("tanque-01"))
                .thenReturn(Optional.of(tanque), Optional.of(tanque));
        when(tanqueRepository.save(any(Tanque.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        LocalDateTime antesDeActivar = LocalDateTime.now(ZoneId.of("America/Lima"));
        Tanque activado = service.alternarModoVigilancia("tanque-01");
        LocalDateTime despuesDeActivar = LocalDateTime.now(ZoneId.of("America/Lima"));

        assertTrue(activado.isModoVigilancia());
        assertNotNull(activado.getModoVigilanciaActivadoDesde());
        assertFalse(activado.getModoVigilanciaActivadoDesde().isBefore(antesDeActivar));
        assertFalse(activado.getModoVigilanciaActivadoDesde().isAfter(despuesDeActivar));

        Tanque desactivado = service.alternarModoVigilancia("tanque-01");
        assertFalse(desactivado.isModoVigilancia());
        assertNull(desactivado.getModoVigilanciaActivadoDesde());
    }
}
