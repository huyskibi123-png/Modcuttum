package com.crimsonflow.blade.module;

import org.lwjgl.glfw.GLFW;

public class HitboxModule {
    private boolean enabled = false;
    private double scale = 2.0;
    private double maxDist = 3.4;
    private int menuKey = GLFW.GLFW_KEY_R; // Phím R để mở menu

    public boolean isEnabled() { return enabled; }
    public void toggle() { enabled = !enabled; }
    public void setEnabled(boolean e) { enabled = e; }
    public double getScale() { return scale; }
    public double getMaxDist() { return maxDist; }
    public void setScale(double s) { scale = Math.max(1.5, Math.min(5.0, s)); }
    public int getMenuKey() { return menuKey; }
    public void setMenuKey(int key) { menuKey = key; }
}
