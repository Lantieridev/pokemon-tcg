package ar.edu.utn.frc.tup.piii.ranking.application.port.in;

import ar.edu.utn.frc.tup.piii.dtos.RankingDto;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;

/**
 * Inbound query port for retrieving global player rankings.
 */
@FunctionalInterface
public interface GetGlobalRankingUseCase {

    /**
     * Returns a slice of global rankings for the given page request.
     *
     * @param pageable pagination parameters
     * @return slice of ranking entries
     */
    Slice<RankingDto> getGlobalRanking(Pageable pageable);
}
