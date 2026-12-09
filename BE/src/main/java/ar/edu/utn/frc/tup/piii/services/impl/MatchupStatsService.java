package ar.edu.utn.frc.tup.piii.services.impl;

import ar.edu.utn.frc.tup.piii.dtos.MatchupStatDTO;
import ar.edu.utn.frc.tup.piii.persistence.entity.MatchEntity;
import ar.edu.utn.frc.tup.piii.persistence.entity.UserEnergyStatEntity;
import ar.edu.utn.frc.tup.piii.persistence.repository.MatchRepository;
import ar.edu.utn.frc.tup.piii.persistence.repository.UserEnergyStatRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Aggregates match outcomes by each side's dominant energy type.
 */
@Service
public class MatchupStatsService {

    private final MatchRepository matchRepository;
    private final UserEnergyStatRepository energyStatRepository;

    /**
     * Creates a new MatchupStatsService.
     *
     * @param matchRepository      repository of matches
     * @param energyStatRepository repository of per-user energy usage stats
     */
    public MatchupStatsService(final MatchRepository matchRepository,
                               final UserEnergyStatRepository energyStatRepository) {
        this.matchRepository = matchRepository;
        this.energyStatRepository = energyStatRepository;
    }

    /**
     * Computes win/loss rates grouped by (energyType, opponentEnergyType).
     *
     * @return list of matchup statistics; empty when insufficient data exists
     */
    public List<MatchupStatDTO> getMatchupStats() {
        final Map<Long, String> dominantByUser = computeDominantEnergyByUser();
        if (dominantByUser.isEmpty()) {
            return List.of();
        }
        return toSortedDtos(aggregateMatches(dominantByUser));
    }

    private Map<String, long[]> aggregateMatches(final Map<Long, String> dominantByUser) {
        final Map<String, long[]> counts = new HashMap<>();
        for (final MatchEntity match : matchRepository.findAll()) {
            if (match.getPlayer1() == null || match.getPlayer2() == null || match.getWinner() == null) {
                continue;
            }
            final String p1Type = dominantByUser.get(match.getPlayer1().getId());
            final String p2Type = dominantByUser.get(match.getPlayer2().getId());
            if (p1Type == null || p2Type == null) {
                continue;
            }
            final boolean p1Won = match.getWinner().getId().equals(match.getPlayer1().getId());
            recordOutcome(counts, p1Type, p2Type, p1Won);
            recordOutcome(counts, p2Type, p1Type, !p1Won);
        }
        return counts;
    }

    private static List<MatchupStatDTO> toSortedDtos(final Map<String, long[]> counts) {
        final List<MatchupStatDTO> result = new ArrayList<>();
        for (final Map.Entry<String, long[]> entry : counts.entrySet()) {
            final String[] parts = entry.getKey().split("\\|", 2);
            final long wins = entry.getValue()[0];
            final long losses = entry.getValue()[1];
            final long total = wins + losses;
            final double winRate = total == 0 ? 0.0 : (double) wins / total;
            result.add(new MatchupStatDTO(parts[0], parts[1], wins, losses, winRate));
        }
        result.sort(Comparator.comparing(MatchupStatDTO::energyType)
                .thenComparing(MatchupStatDTO::opponentEnergyType));
        return result;
    }

    private Map<Long, String> computeDominantEnergyByUser() {
        final Map<Long, UserEnergyStatEntity> bestByUser = new HashMap<>();
        for (final UserEnergyStatEntity stat : energyStatRepository.findAll()) {
            if (stat.getUser() == null || stat.getEnergyType() == null) {
                continue;
            }
            final Long userId = stat.getUser().getId();
            final UserEnergyStatEntity current = bestByUser.get(userId);
            if (current == null || stat.getTimesPlayed() > current.getTimesPlayed()) {
                bestByUser.put(userId, stat);
            }
        }
        final Map<Long, String> result = new HashMap<>();
        for (final Map.Entry<Long, UserEnergyStatEntity> entry : bestByUser.entrySet()) {
            result.put(entry.getKey(), entry.getValue().getEnergyType());
        }
        return result;
    }

    private static void recordOutcome(final Map<String, long[]> counts,
                                      final String myType,
                                      final String oppType,
                                      final boolean won) {
        final String key = myType + "|" + oppType;
        final long[] wl = counts.computeIfAbsent(key, k -> new long[2]);
        if (won) {
            wl[0]++;
        } else {
            wl[1]++;
        }
    }
}
