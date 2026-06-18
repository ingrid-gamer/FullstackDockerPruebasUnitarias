package com.example.resenasmix.service;

import com.example.resenasmix.model.Usuario;
import com.example.resenasmix.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository repository;

    @InjectMocks
    private UsuarioService service;

    @Test
    void actualizarModificaNombreYEmail() {
        Usuario existente = new Usuario();
        existente.setId(1L);
        existente.setNombre("Nombre viejo");
        existente.setEmail("viejo@mail.com");

        Usuario datos = new Usuario();
        datos.setNombre("Nombre nuevo");
        datos.setEmail("nuevo@mail.com");

        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(existente)).thenReturn(existente);

        Usuario resultado = service.actualizar(1L, datos);

        assertEquals("Nombre nuevo", resultado.getNombre());
        assertEquals("nuevo@mail.com", resultado.getEmail());
    }
}