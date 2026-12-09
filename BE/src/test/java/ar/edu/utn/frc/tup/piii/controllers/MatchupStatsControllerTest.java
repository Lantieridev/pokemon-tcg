package ar.edu.utn.frc.tup.piii.controllers;

import ar.edu.utn.frc.tup.piii.dtos.MatchupStatDTO;
import ar.edu.utn.frc.tup.piii.services.impl.MatchupStatsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class MatchupStatsControllerTest {

    @Mock
    private MatchupStatsService matchupStatsService;

    @InjectMocks
    private MatchupStatsController controller;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void returnsMatchupStats() throws Exception {
        when(matchupStatsService.getMatchupStats())
                .thenReturn(List.of(new MatchupStatDTO("FIRE", "WATER", 3L, 1L, 0.75)));

        mockMvc.perform(get("/api/stats/matchups"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].energyType").value("FIRE"))
                .andExpect(jsonPath("$[0].opponentEnergyType").value("WATER"))
                .andExpect(jsonPath("$[0].winRate").value(0.75));
    }
}
