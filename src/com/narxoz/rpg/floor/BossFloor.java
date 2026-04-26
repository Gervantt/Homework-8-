package com.narxoz.rpg.floor;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;
import com.narxoz.rpg.state.StunnedState;

public class BossFloor extends TowerFloor {
    private final Monster boss;

    public BossFloor(int floorNumber, Monster boss) {
        super(floorNumber);
        this.boss = boss;
    }

    @Override
    protected void announce() {
        System.out.println("\n=== Floor " + getFloorNumber() + " -- BOSS FLOOR ===");
        System.out.println("  Thunder cracks. The " + boss.getName() + " awakens!");
        System.out.println("  " + boss);
    }

    @Override
    protected void setup() {
        System.out.println("  The room trembles. This is it.");
    }

    @Override
    protected FloorResult resolveChallenge(Hero hero) {
        int round = 1;
        boolean bossAbilityUsed = false;
        int bossHalfHp = boss.getHp() / 2;
        while (hero.isAlive() && boss.isAlive()) {
            System.out.println("  -- Round " + round + " --");
            hero.attack(boss);
            if (boss.isAlive()) {
                if (!bossAbilityUsed && boss.getHp() <= bossHalfHp) {
                    System.out.println("  " + boss.getName() + " lets out a ROAR -- you are stunned!");
                    hero.setState(new StunnedState());
                    bossAbilityUsed = true;
                }
                hero.receiveDamage(boss.getDamage());
            }
            hero.tick();
            round++;
        }
        if (hero.isAlive()) {
            return new FloorResult(true, boss.getName() + " has been vanquished!");
        } else {
            return new FloorResult(false, "Defeated by " + boss.getName() + ".");
        }
    }

    @Override
    protected void awardLoot(Hero hero) {
        System.out.println("  A radiant light restores 30 HP.");
        hero.heal(30);
    }

    @Override
    protected void cleanup() {
        System.out.println("  The tower crumbles. You have conquered the Haunted Tower!");
    }
}
