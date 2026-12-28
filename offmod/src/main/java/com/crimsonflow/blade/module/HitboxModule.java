package com.crimsonflow.blade.module;

public class HitboxModule {
    private boolean enabled = false;
    private boolean onlyWeapon = true;
    private boolean smartWeb = false;
    private double scale = 2.0;
    private double maxDist = 3.4;

    public boolean isEnabled() { return enabled; }
    public void toggle() { enabled = !enabled; }
    public void setEnabled(boolean e) { enabled = e; }

    public boolean isOnlyWeapon() { return onlyWeapon; }
    public void toggleOnlyWeapon() { onlyWeapon = !onlyWeapon; }

    public boolean isSmartWeb() { return smartWeb; }
    public void toggleSmartWeb() { smartWeb = !smartWeb; }

    public double getScale() { return scale; }
    public void setScale(double s) { scale = Math.max(1.5, Math.min(5.0, s)); }

    public double getMaxDist() { return maxDist; }
    public void setMaxDist(double d) { maxDist = Math.max(3.0, Math.min(4.5, d)); }
}
