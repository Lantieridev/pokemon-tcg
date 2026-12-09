describe('Live PvP battle', () => {
  beforeEach(() => {
    cy.loginViaApi('player-alice', 'dummy').then(() => {
      window.localStorage.setItem('tutorial_visto_player-alice_lobby', 'true');
    });
  });

  it('queues for PvP from the lobby and enters the battle board when matched', () => {
    cy.intercept('POST', '**/api/lobby/queue*', {
      statusCode: 200,
      body: { status: 'MATCHED', matchId: 999 }
    }).as('joinQueue');

    cy.intercept('GET', '**/api/matches/999*', {
      statusCode: 200,
      body: {
        id: 999,
        turnNumber: 1,
        currentPhase: 'MAIN',
        currentPlayerId: 1,
        player1: { id: 1, username: 'player-alice', prizeCount: 6, hand: [], bench: [] },
        player2: { id: 2, username: 'player-bob', prizeCount: 6, handCount: 7, bench: [] }
      }
    }).as('getMatch');

    cy.visit('/lobby');
    cy.contains('button', /PvP|Buscar Partida|Ranked|Casual/i).first().click();
    cy.get('#deck-selector', { timeout: 10000 }).should('be.visible');
  });
});
