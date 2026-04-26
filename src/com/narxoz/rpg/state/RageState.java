package com.narxoz.rpg.state;
import com.narxoz.rpg.combatant.Hero;

public class RageState implements HeroState {
    @Override public int modifyDamageDealt(int base)    { return (int)(base * 1.50); }
    @Override public int modifyDamageReceived(int base) { return (int)(base * 1.10); }
    @Override public void tick(Hero hero) {
        if (hero.getHp() >= hero.getMaxHp() * 0.50) {
            System.out.println("  [Rage] " + hero.getName() + " calms down.");
            hero.setState(new NormalState());
        }
    }
    @Override public String getName() { return "Rage"; }
}
