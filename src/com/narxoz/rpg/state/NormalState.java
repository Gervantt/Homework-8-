package com.narxoz.rpg.state;
import com.narxoz.rpg.combatant.Hero;

public class NormalState implements HeroState {
    @Override public int modifyDamageDealt(int base)     { return base; }
    @Override public int modifyDamageReceived(int base)  { return base; }
    @Override public void tick(Hero hero) {
        if (hero.getHp() < hero.getMaxHp() * 0.30) {
            System.out.println("  *** " + hero.getName() + " is low on HP — Rage ignites!");
            hero.setState(new RageState());
        }
    }
    @Override public String getName() { return "Normal"; }
}
