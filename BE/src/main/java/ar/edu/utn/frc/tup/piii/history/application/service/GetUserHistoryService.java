package ar.edu.utn.frc.tup.piii.history.application.service;

import ar.edu.utn.frc.tup.piii.dtos.MatchHistoryDto;
import ar.edu.utn.frc.tup.piii.history.application.port.in.GetUserHistoryUseCase;
import ar.edu.utn.frc.tup.piii.services.HistoryService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * Application service implementing {@link GetUserHistoryUseCase}.
 */
@Service
public class GetUserHistoryService implements GetUserHistoryUseCase {

    private final HistoryService historyService;

    /**
     * Creates a new GetUserHistoryService.
     *
     * @param historyService history query delegate
     */
    public GetUserHistoryService(final HistoryService historyService) {
        this.historyService = Objects.requireNonNull(historyService);
    }

    @Override
    public Slice<MatchHistoryDto> getUserMatchHistory(final String username, final Pageable pageable) {
        return historyService.getUserMatchHistory(username, pageable);
    }
}
