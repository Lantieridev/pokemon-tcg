package ar.edu.utn.frc.tup.piii.engine.manager;

/**
 * Supported Pokémon TCG constructed deck formats.
 */
public enum DeckFormat {
    /** Scarlet &amp; Violet era sets (sv*) and basic energies. */
    STANDARD,
    /** Black &amp; White era onwards (bw*, xy*, sm*, swsh*, sv*) and basic energies. */
    EXPANDED,
    /** No set/era restriction. */
    UNLIMITED
}
