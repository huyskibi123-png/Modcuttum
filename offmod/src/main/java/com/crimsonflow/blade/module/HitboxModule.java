package com.crimsonflow.blade.module;

public class HitboxModule {
    private boolean enabled = false;
    private double scale = 2.0;
    private double maxDist = 3.4;

    public boolean isEnabled() { return enabled; }
    public void toggle() { enabled = !enabled; }
    public double getScale() { return scale; }
    public double getMaxDist() { return maxDist; }
    public void setScale(double s) { scale = Math.max(1.5, Math.min(5.0, s)); }
}
