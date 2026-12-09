package ar.edu.utn.frc.tup.piii.replay.application.port.in;

import ar.edu.utn.frc.tup.piii.dtos.ReplayResponseDTO;
import ar.edu.utn.frc.tup.piii.dtos.UserMatchHistoryDTO;

import java.util.List;

/**
 * Inbound query port for match replays and user match history summaries.
 */
public interface ReplayQueryUseCase {

    /**
     * Retrieves the replay for a given match.
     *
     * @param matchId match identifier
     * @return replay response
     */
    ReplayResponseDTO getReplay(Long matchId);

    /**
     * Retrieves match history summaries for a user.
     *
     * @param username user's username
     * @return list of match history summaries
     */
    List<UserMatchHistoryDTO> getUserMatchHistory(String username);
}
