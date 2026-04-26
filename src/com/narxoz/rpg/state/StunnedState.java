package com.narxoz.rpg.state;
import com.narxoz.rpg.combatant.Hero;

public class StunnedState implements HeroState {
    @Override public int modifyDamageDealt(int base)    { return 0; }
    @Override public int modifyDamageReceived(int base) { return base; }
    @Override public void tick(Hero hero) {
        System.out.println("  [Stun] " + hero.getName() + " shakes off the stun.");
        hero.setState(new NormalState());
    }
    @Override public String getName() { return "Stunned"; }
}
