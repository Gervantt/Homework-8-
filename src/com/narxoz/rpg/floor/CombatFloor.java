package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;

public class CombatFloor extends TowerFloor {
    private final Monster monster;

    public CombatFloor(int floorNumber, Monster monster) {
        super(floorNumber);
        this.monster = monster;
    }

    @Override
    protected void announce() {
        System.out.println("\n=== Floor " + getFloorNumber() + " -- Combat ===");
        System.out.println("  A " + monster + " blocks the path!");
    }

    @Override
    protected void setup() {
        System.out.println("  You ready your weapon.");
    }

    @Override
    protected FloorResult resolveChallenge(Hero hero) {
        int round = 1;
        while (hero.isAlive() && monster.isAlive()) {
            System.out.println("  -- Round " + round++ + " --");
            hero.attack(monster);
            if (monster.isAlive()) {
                hero.receiveDamage(monster.getDamage());
            }
            hero.tick();
        }
        if (hero.isAlive()) {
            return new FloorResult(true, "Defeated " + monster.getName() + "!");
        } else {
            return new FloorResult(false, "Fell in battle against " + monster.getName() + ".");
        }
    }

    @Override
    protected void awardLoot(Hero hero) {
        System.out.println("  You find a health potion and recover 10 HP.");
        hero.heal(10);
    }

    @Override
    protected void cleanup() {
        System.out.println("  The chamber falls silent.");
    }
}
