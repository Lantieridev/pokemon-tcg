package ar.edu.utn.frc.tup.piii.ranking.adapter.in.web;

import ar.edu.utn.frc.tup.piii.dtos.RankingDto;
import ar.edu.utn.frc.tup.piii.ranking.application.port.in.GetGlobalRankingUseCase;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

/**
 * Inbound web adapter for global player rankings.
 */
@RestController
@RequestMapping("/api/rankings")
public class RankingController {

    private static final int MIN_PAGE_SIZE = 1;
    private static final int MAX_PAGE_SIZE = 50;

    private final GetGlobalRankingUseCase getGlobalRankingUseCase;

    /**
     * Creates a new RankingController.
     *
     * @param getGlobalRankingUseCase inbound query use case
     */
    public RankingController(final GetGlobalRankingUseCase getGlobalRankingUseCase) {
        this.getGlobalRankingUseCase = Objects.requireNonNull(getGlobalRankingUseCase);
    }

    /**
     * Returns a paginated slice of global player rankings.
     *
     * @param page zero-based page index
     * @param size page size (capped at 50)
     * @return slice of ranking entries
     */
    @GetMapping
    public ResponseEntity<Slice<RankingDto>> getGlobalRanking(
            @RequestParam(defaultValue = "0") final int page,
            @RequestParam(defaultValue = "10") final int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Page index must not be less than zero.");
        }
        if (size < MIN_PAGE_SIZE) {
            throw new IllegalArgumentException("Page size must be greater than zero.");
        }
        final int cappedSize = Math.min(size, MAX_PAGE_SIZE);
        final Slice<RankingDto> ranking = getGlobalRankingUseCase.getGlobalRanking(PageRequest.of(page, cappedSize));
        return ResponseEntity.ok(ranking);
    }
}
