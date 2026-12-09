package ar.edu.utn.frc.tup.piii.engine.manager;

import ar.edu.utn.frc.tup.piii.engine.model.Card;
import ar.edu.utn.frc.tup.piii.engine.model.EnergyCard;
import ar.edu.utn.frc.tup.piii.engine.model.ValidationResult;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Validates deck composition rules. RF-02b.
 * Enforces the 1-ACE-SPEC-per-deck limit and optional format legality.
 */
public final class DeckValidator {

    private static final long MAX_ACE_SPEC_PER_DECK = 1L;
    private static final String TOO_MANY_ACE_SPEC = "too_many_ace_spec";
    private static final String ILLEGAL_FOR_FORMAT = "illegal_for_format";

    /**
     * Validates the given deck against all composition rules (UNLIMITED format).
     *
     * @param deck the list of cards to validate (must not be null)
     * @return {@link ValidationResult.Valid} if legal, {@link ValidationResult.Invalid} otherwise
     */
    public ValidationResult validate(final List<Card> deck) {
        return validate(deck, DeckFormat.UNLIMITED);
    }

    /**
     * Validates the given deck against composition rules and the specified format legality.
     *
     * @param deck   the list of cards to validate (must not be null)
     * @param format the target format (must not be null)
     * @return {@link ValidationResult.Valid} if legal, {@link ValidationResult.Invalid} otherwise
     */
    public ValidationResult validate(final List<Card> deck, final DeckFormat format) {
        Objects.requireNonNull(deck, "deck must not be null");
        Objects.requireNonNull(format, "format must not be null");
        final long aceSpecCount = deck.stream().filter(Card::isAceSpec).count();
        if (aceSpecCount > MAX_ACE_SPEC_PER_DECK) {
            return new ValidationResult.Invalid(TOO_MANY_ACE_SPEC);
        }
        if (format != DeckFormat.UNLIMITED) {
            final boolean hasIllegalCard = deck.stream().anyMatch(card -> !isLegalInFormat(card, format));
            if (hasIllegalCard) {
                return new ValidationResult.Invalid(ILLEGAL_FOR_FORMAT);
            }
        }
        return new ValidationResult.Valid();
    }

    private static boolean isLegalInFormat(final Card card, final DeckFormat format) {
        if (card instanceof EnergyCard energy && energy.isBasic()) {
            return true;
        }
        final String id = card.getCardId() == null ? "" : card.getCardId().toLowerCase(Locale.ROOT);
        if (format == DeckFormat.STANDARD) {
            return id.startsWith("sv");
        }
        // EXPANDED: Black & White onwards
        return id.startsWith("bw")
                || id.startsWith("xy")
                || id.startsWith("sm")
                || id.startsWith("swsh")
                || id.startsWith("sv");
    }
}
