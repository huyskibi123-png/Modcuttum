package com.crimsonflow.blade;

public class ModuleManager {
    public static HitboxModule hitbox;

    public static void init() {
        hitbox = new HitboxModule();
    }
}
