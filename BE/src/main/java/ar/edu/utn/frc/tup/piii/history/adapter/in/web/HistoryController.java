package ar.edu.utn.frc.tup.piii.history.adapter.in.web;

import ar.edu.utn.frc.tup.piii.dtos.MatchHistoryDto;
import ar.edu.utn.frc.tup.piii.history.application.port.in.GetUserHistoryUseCase;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

/**
 * Inbound web adapter for user match history.
 */
@RestController
@RequestMapping("/api/users/me/history")
public class HistoryController {

    private static final int MIN_PAGE_SIZE = 1;
    private static final int MAX_PAGE_SIZE = 50;

    private final GetUserHistoryUseCase getUserHistoryUseCase;

    /**
     * Creates a new HistoryController.
     *
     * @param getUserHistoryUseCase inbound query use case
     */
    public HistoryController(final GetUserHistoryUseCase getUserHistoryUseCase) {
        this.getUserHistoryUseCase = Objects.requireNonNull(getUserHistoryUseCase);
    }

    /**
     * Returns a paginated slice of the authenticated user's match history.
     *
     * @param userDetails authenticated user
     * @param page        zero-based page index
     * @param size        page size (capped at 50)
     * @return slice of match history entries
     */
    @GetMapping
    public ResponseEntity<Slice<MatchHistoryDto>> getUserHistory(
            @AuthenticationPrincipal final UserDetails userDetails,
            @RequestParam(defaultValue = "0") final int page,
            @RequestParam(defaultValue = "10") final int size) {
        if (userDetails == null) {
            throw new IllegalArgumentException("User details must not be null.");
        }
        if (page < 0) {
            throw new IllegalArgumentException("Page index must not be less than zero.");
        }
        if (size < MIN_PAGE_SIZE) {
            throw new IllegalArgumentException("Page size must be greater than zero.");
        }
        final int cappedSize = Math.min(size, MAX_PAGE_SIZE);
        final Slice<MatchHistoryDto> history = getUserHistoryUseCase.getUserMatchHistory(
                userDetails.getUsername(), PageRequest.of(page, cappedSize));
        return ResponseEntity.ok(history);
    }
}
