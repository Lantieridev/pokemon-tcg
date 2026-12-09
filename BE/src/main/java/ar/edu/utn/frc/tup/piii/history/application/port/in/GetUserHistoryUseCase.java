package ar.edu.utn.frc.tup.piii.history.application.port.in;

import ar.edu.utn.frc.tup.piii.dtos.MatchHistoryDto;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;

/**
 * Inbound query port for retrieving a user's match history.
 */
@FunctionalInterface
public interface GetUserHistoryUseCase {

    /**
     * Returns a slice of match history entries for the given username.
     *
     * @param username authenticated user's username
     * @param pageable pagination parameters
     * @return slice of match history entries
     */
    Slice<MatchHistoryDto> getUserMatchHistory(String username, Pageable pageable);
}
