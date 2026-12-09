import { TestBed } from '@angular/core/testing';
import { BattleUiStore } from './battle-ui.store';

describe('BattleUiStore', () => {
  let uiStore: BattleUiStore;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [BattleUiStore]
    });
    uiStore = TestBed.inject(BattleUiStore);
  });

  it('starts with campaignVictoryStep = 1 and showFilledProgress = false', () => {
    expect(uiStore.campaignVictoryStep()).toBe(1);
    expect(uiStore.showFilledProgress()).toBeFalse();
    expect(uiStore.achievements()).toEqual([]);
  });

  it('detects campaign matches for gym leader bots but not Bot-001', () => {
    expect(uiStore.isCampaignOpponent('Bot-Brock')).toBeTrue();
    expect(uiStore.isCampaignOpponent('Bot-001')).toBeFalse();
    expect(uiStore.isCampaignOpponent('player-bob')).toBeFalse();
    expect(uiStore.isCampaignOpponent(undefined)).toBeFalse();
  });

  it('returns campaign node info for known gym leaders and null otherwise', () => {
    const brock = uiStore.getCampaignNodeInfo('Bot-Brock');
    expect(brock).not.toBeNull();
    expect(brock?.badge).toBe('Medalla Roca');
    expect(uiStore.getCampaignNodeInfo('Bot-001')).toBeNull();
  });
});
