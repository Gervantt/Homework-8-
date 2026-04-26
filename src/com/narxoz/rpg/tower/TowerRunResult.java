package com.narxoz.rpg.tower;

public class TowerRunResult {
    private final int     floorsCleared;
    private final int     totalFloors;
    private final boolean completed;

    public TowerRunResult(int floorsCleared, int totalFloors, boolean completed) {
        this.floorsCleared = floorsCleared;
        this.totalFloors   = totalFloors;
        this.completed     = completed;
    }

    public int     getFloorsCleared() { return floorsCleared; }
    public int     getTotalFloors()   { return totalFloors; }
    public boolean isCompleted()      { return completed; }

    @Override public String toString() {
        return completed
            ? "Tower cleared! All " + totalFloors + " floors conquered."
            : "Run ended on floor " + (floorsCleared + 1) + "/" + totalFloors + ".";
    }
}
