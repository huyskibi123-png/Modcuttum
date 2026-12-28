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
package com.crimsonflow.blade.module;

public class HitboxModule {
    private boolean enabled = false;
    private boolean onlyWeapon = true;
    private boolean smartWeb = false;
    private boolean autoSwapWeb = false; // Tự đổi qua tơ rồi swap về
    private double scale = 2.0;
    private double maxDist = 3.4;
    private int lastWeaponSlot = -1; // Lưu slot vũ khí trước đó

    public boolean isEnabled() { return enabled; }
    public void toggle() { enabled = !enabled; }

    public boolean isOnlyWeapon() { return onlyWeapon; }
    public void toggleOnlyWeapon() { onlyWeapon = !onlyWeapon; }

    public boolean isSmartWeb() { return smartWeb; }
    public void toggleSmartWeb() { smartWeb = !smartWeb; }

    public boolean isAutoSwapWeb() { return autoSwapWeb; }
    public void toggleAutoSwapWeb() { autoSwapWeb = !autoSwapWeb; }

    public double getScale() { return scale; }
    public void setScale(double s) { scale = Math.max(1.5, Math.min(5.0, s)); }

    public double getMaxDist() { return maxDist; }
    public void setMaxDist(double d) { maxDist = Math.max(3.0, Math.min(4.5, d)); }

    public int getLastWeaponSlot() { return lastWeaponSlot; }
    public void setLastWeaponSlot(int slot) { lastWeaponSlot = slot; }
}
