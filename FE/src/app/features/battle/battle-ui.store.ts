import { Injectable, signal } from '@angular/core';
import { UserAchievementProgressDTO } from '../../core/services/profile.service';

export interface CampaignNodeInfo {
  id: number;
  name: string;
  badge: string;
  color: string;
  coins: number;
  xp: number;
  nextGym: string;
  badgeIcon: string;
}

const CAMPAIGN_GYM_MAP: Record<string, CampaignNodeInfo> = {
  'Bot-Brock': { id: 1, name: 'Gimnasio Plateada', badge: 'Medalla Roca', color: '#8e8e8e', coins: 50, xp: 100, nextGym: 'Celeste', badgeIcon: '⛰️' },
  'Bot-Misty': { id: 2, name: 'Gimnasio Celeste', badge: 'Medalla Cascada', color: '#3498db', coins: 100, xp: 150, nextGym: 'Carmín', badgeIcon: '💧' },
  'Bot-LtSurge': { id: 3, name: 'Gimnasio Carmín', badge: 'Medalla Trueno', color: '#f1c40f', coins: 150, xp: 200, nextGym: 'Azuliza', badgeIcon: '⚡' },
  'Bot-Erika': { id: 4, name: 'Gimnasio Azuliza', badge: 'Medalla Arcoiris', color: '#2ecc71', coins: 200, xp: 250, nextGym: 'Fucsia', badgeIcon: '🌈' },
  'Bot-Koga': { id: 5, name: 'Gimnasio Fucsia', badge: 'Medalla Alma', color: '#9b59b6', coins: 250, xp: 300, nextGym: 'Azafrán', badgeIcon: '💜' },
  'Bot-Sabrina': { id: 6, name: 'Gimnasio Azafrán', badge: 'Medalla Pantano', color: '#e056fd', coins: 300, xp: 350, nextGym: 'Canela', badgeIcon: '👁️' },
  'Bot-Blaine': { id: 7, name: 'Gimnasio Canela', badge: 'Medalla Volcán', color: '#e74c3c', coins: 350, xp: 400, nextGym: 'Verde', badgeIcon: '🔥' },
  'Bot-Giovanni': { id: 8, name: 'Gimnasio Verde', badge: 'Medalla Tierra', color: '#27ae60', coins: 500, xp: 500, nextGym: 'Liga Pokémon', badgeIcon: '🌲' }
};

@Injectable()
export class BattleUiStore {
  readonly achievements = signal<UserAchievementProgressDTO[]>([]);
  readonly showFilledProgress = signal<boolean>(false);
  readonly campaignVictoryStep = signal<number>(1);

  isCampaignOpponent(oppUsername: string | undefined | null): boolean {
    return oppUsername ? oppUsername.startsWith('Bot-') && oppUsername !== 'Bot-001' : false;
  }

  getCampaignNodeInfo(oppUsername: string | undefined | null): CampaignNodeInfo | null {
    if (!this.isCampaignOpponent(oppUsername) || !oppUsername) {
      return null;
    }
    return CAMPAIGN_GYM_MAP[oppUsername] || null;
  }
}
