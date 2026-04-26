package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;

public class RestFloor extends TowerFloor {
    private final int healAmount;

    public RestFloor(int floorNumber, int healAmount) {
        super(floorNumber);
        this.healAmount = healAmount;
    }

    @Override
    protected void announce() {
        System.out.println("\n=== Floor " + getFloorNumber() + " -- Sanctuary ===");
        System.out.println("  A calm, torchlit room. The air smells of herbs.");
    }

    @Override
    protected void setup() {
        System.out.println("  You take a moment to rest.");
    }

    @Override
    protected FloorResult resolveChallenge(Hero hero) {
        hero.heal(healAmount);
        return new FloorResult(true, "Rested and recovered " + healAmount + " HP.");
    }

    @Override
    protected void cleanup() {
        System.out.println("  Feeling restored, you continue upward.");
    }
}
