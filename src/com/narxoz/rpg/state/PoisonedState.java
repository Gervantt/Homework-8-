package com.narxoz.rpg.state;
import com.narxoz.rpg.combatant.Hero;

public class PoisonedState implements HeroState {
    private int roundsLeft;
    private static final int POISON_DMG = 5;

    public PoisonedState(int rounds) { this.roundsLeft = rounds; }

    @Override public int modifyDamageDealt(int base)    { return (int)(base * 0.80); }
    @Override public int modifyDamageReceived(int base) { return (int)(base * 1.20); }
    @Override public void tick(Hero hero) {
        hero.applyDamageRaw(POISON_DMG);
        roundsLeft--;
        System.out.println("  [Poison] " + hero.getName() + " takes " + POISON_DMG
                + " poison damage. Rounds left: " + roundsLeft + ". HP: " + hero.getHp());
        if (roundsLeft <= 0) {
            System.out.println("  [Poison] The poison wears off.");
            hero.setState(new NormalState());
        }
    }
    @Override public String getName() { return "Poisoned(" + roundsLeft + ")"; }
}
