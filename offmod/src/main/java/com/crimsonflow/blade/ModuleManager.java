package com.crimsonflow.blade;
import com.crimsonflow.blade.module.*;
public class ModuleManager {
    public static HitboxModule hitbox;
    public static EspModule esp;
    public static void init() {
        hitbox = new HitboxModule();
        esp = new EspModule();
        esp.register();
    }
}
