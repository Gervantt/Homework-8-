package com.narxoz.rpg;

import com.narxoz.rpg.combatant.Hero;
import com.narxoz.rpg.combatant.Monster;
import com.narxoz.rpg.floor.BossFloor;
import com.narxoz.rpg.floor.CombatFloor;
import com.narxoz.rpg.floor.RestFloor;
import com.narxoz.rpg.floor.TowerFloor;
import com.narxoz.rpg.floor.TrapFloor;
import com.narxoz.rpg.tower.TowerRunResult;
import com.narxoz.rpg.tower.TowerRunner;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Hero hero = new Hero("Arkan", 100, 18);

        List<TowerFloor> floors = Arrays.asList(
            new CombatFloor(1, new Monster("Skeleton Guard", 30, 8)),
            new TrapFloor  (2, 12, true),
            new RestFloor  (3, 20),
            new CombatFloor(4, new Monster("Stone Golem", 50, 14)),
            new TrapFloor  (5, 8, false),
            new BossFloor  (6, new Monster("Shadow Lich", 80, 20))
        );

        TowerRunner runner = new TowerRunner();
        TowerRunResult result = runner.run(hero, floors);

        System.out.println("\n========================================");
        System.out.println(" FINAL: " + result);
        System.out.println(" Hero:  " + hero);
        System.out.println("========================================");
    }
}
