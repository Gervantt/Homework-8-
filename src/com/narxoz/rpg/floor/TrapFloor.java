package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.state.PoisonedState;

public class TrapFloor extends TowerFloor {
    private final int trapDamage;
    private final boolean poisonTrap;

    public TrapFloor(int floorNumber, int trapDamage, boolean poisonTrap) {
        super(floorNumber);
        this.trapDamage = trapDamage;
        this.poisonTrap = poisonTrap;
    }

    @Override
    protected void announce() {
        System.out.println("\n=== Floor " + getFloorNumber() + " -- Trap Room ===");
        if (poisonTrap) {
            System.out.println("  The floor is coated with a dark, oozing substance...");
        } else {
            System.out.println("  You hear the click of hidden mechanisms underfoot.");
        }
    }

    @Override
    protected void setup() {
        System.out.println("  You step forward carefully, but the trap springs!");
    }

    @Override
    protected FloorResult resolveChallenge(Hero hero) {
        hero.applyDamageRaw(trapDamage);
        System.out.println("  Trap deals " + trapDamage + " raw damage! HP: "
                + hero.getHp() + "/" + hero.getMaxHp());
        if (poisonTrap) {
            System.out.println("  You are poisoned for 3 rounds!");
            hero.setState(new PoisonedState(3));
        }
        if (!hero.isAlive()) {
            return new FloorResult(false, "Killed by the trap.");
        }
        return new FloorResult(true, "Survived the trap room.");
    }

    @Override
    protected void awardLoot(Hero hero) {
        System.out.println("  You spot a rune... it crumbles. Nothing gained.");
    }
}
