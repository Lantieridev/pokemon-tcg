package ar.edu.utn.frc.tup.piii.services.impl;

import ar.edu.utn.frc.tup.piii.dtos.MatchupStatDTO;
import ar.edu.utn.frc.tup.piii.persistence.entity.MatchEntity;
import ar.edu.utn.frc.tup.piii.persistence.entity.UserEnergyStatEntity;
import ar.edu.utn.frc.tup.piii.persistence.entity.UserEntity;
import ar.edu.utn.frc.tup.piii.persistence.repository.MatchRepository;
import ar.edu.utn.frc.tup.piii.persistence.repository.UserEnergyStatRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MatchupStatsServiceTest {

    @Mock
    private MatchRepository matchRepository;

    @Mock
    private UserEnergyStatRepository energyStatRepository;

    @InjectMocks
    private MatchupStatsService service;

    @Test
    void returnsEmptyListWhenNoEnergyStatsExist() {
        when(energyStatRepository.findAll()).thenReturn(List.of());
        assertTrue(service.getMatchupStats().isEmpty());
    }

    @Test
    void aggregatesWinRatesByDominantEnergyType() {
        UserEntity alice = UserEntity.builder().id(1L).username("alice").build();
        UserEntity bob = UserEntity.builder().id(2L).username("bob").build();

        UserEnergyStatEntity aliceFire = UserEnergyStatEntity.builder()
                .user(alice).energyType("FIRE").timesPlayed(10).build();
        UserEnergyStatEntity bobWater = UserEnergyStatEntity.builder()
                .user(bob).energyType("WATER").timesPlayed(8).build();

        MatchEntity match = MatchEntity.builder()
                .id(100L).player1(alice).player2(bob).winner(alice).build();

        when(energyStatRepository.findAll()).thenReturn(List.of(aliceFire, bobWater));
        when(matchRepository.findAll()).thenReturn(List.of(match));

        List<MatchupStatDTO> stats = service.getMatchupStats();
        assertEquals(2, stats.size());
        MatchupStatDTO fireVsWater = stats.get(0);
        assertEquals("FIRE", fireVsWater.energyType());
        assertEquals("WATER", fireVsWater.opponentEnergyType());
        assertEquals(1L, fireVsWater.wins());
        assertEquals(0L, fireVsWater.losses());
        assertEquals(1.0, fireVsWater.winRate());
    }
}
