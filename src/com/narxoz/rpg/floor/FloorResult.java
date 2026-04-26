package com.narxoz.rpg.floor;

public class FloorResult {
    private final boolean success;
    private final String  description;

    public FloorResult(boolean success, String description) {
        this.success     = success;
        this.description = description;
    }

    public boolean isSuccess()      { return success; }
    public String  getDescription() { return description; }

    @Override public String toString() {
        return (success ? "[SUCCESS] " : "[FAILED]  ") + description;
    }
}
