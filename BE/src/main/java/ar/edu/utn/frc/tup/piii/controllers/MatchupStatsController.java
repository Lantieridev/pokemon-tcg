package ar.edu.utn.frc.tup.piii.controllers;

import ar.edu.utn.frc.tup.piii.dtos.MatchupStatDTO;
import ar.edu.utn.frc.tup.piii.services.impl.MatchupStatsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Exposes read-only matchup win-rate statistics.
 */
@RestController
@RequestMapping("/api/stats")
public class MatchupStatsController {

    private final MatchupStatsService matchupStatsService;

    /**
     * Creates a new MatchupStatsController.
     *
     * @param matchupStatsService service computing matchup statistics
     */
    public MatchupStatsController(final MatchupStatsService matchupStatsService) {
        this.matchupStatsService = matchupStatsService;
    }

    /**
     * Returns win-rate statistics grouped by dominant energy-type matchups.
     *
     * @return list of matchup stats (empty if insufficient data)
     */
    @GetMapping("/matchups")
    public ResponseEntity<List<MatchupStatDTO>> getMatchups() {
        return ResponseEntity.ok(matchupStatsService.getMatchupStats());
    }
}
