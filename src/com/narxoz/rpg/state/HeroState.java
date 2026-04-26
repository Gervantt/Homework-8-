package com.narxoz.rpg.state;
import com.narxoz.rpg.combatant.Hero;

public interface HeroState {
    int modifyDamageDealt(int baseDamage);
    int modifyDamageReceived(int baseDamage);
    void tick(Hero hero);
    String getName();
}
