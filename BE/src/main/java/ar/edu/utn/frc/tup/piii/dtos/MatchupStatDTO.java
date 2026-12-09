package ar.edu.utn.frc.tup.piii.dtos;

/**
 * Win-rate statistics for a dominant energy-type matchup.
 *
 * @param energyType         the player's dominant energy type
 * @param opponentEnergyType the opponent's dominant energy type
 * @param wins               number of wins in this matchup
 * @param losses             number of losses in this matchup
 * @param winRate            win rate in [0.0, 1.0]
 */
public record MatchupStatDTO(
        String energyType,
        String opponentEnergyType,
        long wins,
        long losses,
        double winRate
) {
}
