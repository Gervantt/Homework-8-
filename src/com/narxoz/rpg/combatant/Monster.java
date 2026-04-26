package com.narxoz.rpg.combatant;

public class Monster {
    private final String name;
    private int hp;
    private final int damage;

    public Monster(String name, int hp, int damage) {
        this.name = name; this.hp = hp; this.damage = damage;
    }

    public boolean isAlive()           { return hp > 0; }
    public void receiveDamage(int amt) { hp = Math.max(0, hp - amt); }
    public int  getDamage()            { return damage; }
    public String getName()            { return name; }
    public int  getHp()                { return hp; }

    @Override public String toString() {
        return name + " [HP:" + hp + " DMG:" + damage + "]";
    }
}
