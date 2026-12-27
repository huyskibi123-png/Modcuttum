package com.crimsonflow.blade;

import com.crimsonflow.blade.module.HitboxModule;

public class ModuleManager {
    public static HitboxModule hitbox;

    public static void init() {
        hitbox = new HitboxModule();
    }
}
