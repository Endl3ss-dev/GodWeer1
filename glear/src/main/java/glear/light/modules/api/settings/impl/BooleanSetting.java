package glear.light.modules.api.settings.impl;

import glear.light.modules.api.settings.api.Setting;

import java.util.function.Supplier;

public class BooleanSetting extends Setting<Boolean> {

    /** Бинд для этого булеана. -1 = нет бинда. */
    private int bind = -1;

    public BooleanSetting(String name, Boolean defaultVal) {
        super(name, defaultVal);
    }

    @Override
    public BooleanSetting setVisible(Supplier<Boolean> bool) {
        return (BooleanSetting) super.setVisible(bool);
    }

    public boolean isBound() {
        return bind > 0;
    }

    public int getBind() { return this.bind; }
    public void setBind(int bind) { this.bind = bind; }
}
