package com.narxoz.rpg.tower;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.floor.FloorResult;
import com.narxoz.rpg.floor.TowerFloor;

import java.util.List;

public class TowerRunner {

    public TowerRunResult run(Hero hero, List<TowerFloor> floors) {
        System.out.println("\n========================================");
        System.out.println(" THE HAUNTED TOWER  --  Ascent begins");
        System.out.println("  Hero: " + hero);
        System.out.println("========================================");

        int cleared = 0;
        for (TowerFloor floor : floors) {
            FloorResult result = floor.explore(hero);
            System.out.println("  Result: " + result);

            if (!hero.isAlive()) {
                System.out.println("\n" + hero.getName() + " has fallen. The tower wins.");
                return new TowerRunResult(cleared, floors.size(), false);
            }
            cleared++;
        }
        System.out.println("\n" + hero.getName() + " has ascended the tower!");
        return new TowerRunResult(cleared, floors.size(), true);
    }
}
