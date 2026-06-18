package com.example.resenasmix.service;

import com.example.resenasmix.dto.JuegoExternoDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FreeToGameServiceTest {

    @Mock
    private RestTemplate restTemplate;

    private FreeToGameService service;

    @BeforeEach
    void setUp() {
        service = new FreeToGameService(restTemplate, "https://www.freetogame.com/api/games");
    }

    @Test
    void listarJuegosExternosRetornaLista() {
        JuegoExternoDTO juego = new JuegoExternoDTO(
                1L,
                "Fortnite",
                "https://example.com/thumb.jpg",
                "Battle royale",
                "Shooter",
                "PC",
                "Epic Games",
                "Epic Games",
                "2017-07-21",
                "https://www.freetogame.com/fortnite"
        );

        when(restTemplate.getForObject(
                "https://www.freetogame.com/api/games",
                JuegoExternoDTO[].class
        )).thenReturn(new JuegoExternoDTO[]{juego});

        List<JuegoExternoDTO> resultado = service.listarJuegosExternos();

        assertEquals(1, resultado.size());
        assertEquals("Fortnite", resultado.get(0).getTitle());
    }
}