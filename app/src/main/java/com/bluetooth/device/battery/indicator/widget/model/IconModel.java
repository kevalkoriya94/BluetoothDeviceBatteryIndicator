package com.bluetooth.device.battery.indicator.widget.model;


public class IconModel {
    int icon;
    boolean isSelected;

    public IconModel(int i, boolean z) {
        this.icon = i;
        this.isSelected = z;
    }

    public int getIcon() {
        return this.icon;
    }

    public void setIcon(int i) {
        this.icon = i;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setSelected(boolean z) {
        this.isSelected = z;
    }
}
