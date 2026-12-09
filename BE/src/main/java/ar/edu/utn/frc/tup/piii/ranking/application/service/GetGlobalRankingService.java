package ar.edu.utn.frc.tup.piii.ranking.application.service;

import ar.edu.utn.frc.tup.piii.dtos.RankingDto;
import ar.edu.utn.frc.tup.piii.ranking.application.port.in.GetGlobalRankingUseCase;
import ar.edu.utn.frc.tup.piii.services.RankingService;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.Objects;

/**
 * Application service implementing {@link GetGlobalRankingUseCase}.
 */
@Service
public class GetGlobalRankingService implements GetGlobalRankingUseCase {

    private final RankingService rankingService;

    /**
     * Creates a new GetGlobalRankingService.
     *
     * @param rankingService ranking query delegate
     */
    public GetGlobalRankingService(final RankingService rankingService) {
        this.rankingService = Objects.requireNonNull(rankingService);
    }

    @Override
    public Slice<RankingDto> getGlobalRanking(final Pageable pageable) {
        return rankingService.getGlobalRanking(pageable);
    }
}
