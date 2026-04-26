package com.narxoz.rpg.combatant;

import com.narxoz.rpg.state.HeroState;
import com.narxoz.rpg.state.NormalState;

public class Hero {
    private final String name;
    private int hp;
    private final int maxHp;
    private final int baseDamage;
    private HeroState state;

    public Hero(String name, int maxHp, int baseDamage) {
        this.name = name; this.maxHp = maxHp; this.hp = maxHp;
        this.baseDamage = baseDamage; this.state = new NormalState();
    }

    public void attack(Monster monster) {
        int dmg = state.modifyDamageDealt(baseDamage);
        monster.receiveDamage(dmg);
        System.out.println("  " + name + " [" + state.getName() + "] attacks "
                + monster.getName() + " for " + dmg
                + (dmg == 0 ? " dmg (STUNNED — no damage!)" : " dmg")
                + ". Monster HP: " + monster.getHp());
    }

    public void receiveDamage(int raw) {
        int amt = state.modifyDamageReceived(raw);
        hp = Math.max(0, hp - amt);
        System.out.println("  " + name + " takes " + amt + " damage. HP: " + hp + "/" + maxHp);
    }

    public void applyDamageRaw(int amount) { hp = Math.max(0, hp - amount); }

    public void heal(int amount) {
        hp = Math.min(maxHp, hp + amount);
        System.out.println("  " + name + " heals " + amount + " HP. HP: " + hp + "/" + maxHp);
    }

    public void tick() { state.tick(this); }

    public boolean  isAlive()               { return hp > 0; }
    public void     setState(HeroState s)   { this.state = s; }
    public HeroState getState()             { return state; }
    public String   getName()               { return name; }
    public int      getHp()                 { return hp; }
    public int      getMaxHp()              { return maxHp; }

    @Override public String toString() {
        return name + " [HP:" + hp + "/" + maxHp + " | " + state.getName() + "]";
    }
}
