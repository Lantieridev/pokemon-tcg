package ar.edu.utn.frc.tup.piii.replay.application.service;

import ar.edu.utn.frc.tup.piii.dtos.ReplayResponseDTO;
import ar.edu.utn.frc.tup.piii.dtos.UserMatchHistoryDTO;
import ar.edu.utn.frc.tup.piii.replay.application.port.in.ReplayQueryUseCase;
import ar.edu.utn.frc.tup.piii.services.ReplayService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

/**
 * Application service implementing {@link ReplayQueryUseCase}.
 */
@Service
public class ReplayQueryService implements ReplayQueryUseCase {

    private final ReplayService replayService;

    /**
     * Creates a new ReplayQueryService.
     *
     * @param replayService replay query delegate
     */
    public ReplayQueryService(final ReplayService replayService) {
        this.replayService = Objects.requireNonNull(replayService, "replayService must not be null");
    }

    @Override
    public ReplayResponseDTO getReplay(final Long matchId) {
        return replayService.getReplay(matchId);
    }

    @Override
    public List<UserMatchHistoryDTO> getUserMatchHistory(final String username) {
        return replayService.getUserMatchHistory(username);
    }
}
