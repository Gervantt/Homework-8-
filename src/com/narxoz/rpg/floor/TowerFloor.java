package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;

public abstract class TowerFloor {
    private final int floorNumber;

    public TowerFloor(int floorNumber) { this.floorNumber = floorNumber; }

    /** Template method — skeleton is fixed; subclasses fill in the steps. */
    public final FloorResult explore(Hero hero) {
        announce();
        setup();
        FloorResult result = resolveChallenge(hero);
        if (result.isSuccess()) {
            awardLoot(hero);
        }
        cleanup();
        return result;
    }

    protected abstract void        announce();
    protected abstract void        setup();
    protected abstract FloorResult resolveChallenge(Hero hero);

    /** Optional hook — override to grant items / HP bonuses on success. */
    protected void awardLoot(Hero hero) {}

    /** Optional hook — override for teardown messages or state resets. */
    protected void cleanup() {}

    public int getFloorNumber() { return floorNumber; }
}
