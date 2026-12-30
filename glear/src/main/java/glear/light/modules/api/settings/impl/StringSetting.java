package glear.light.modules.api.settings.impl;

import glear.light.modules.api.settings.api.Setting;

import java.util.function.Supplier;
public class StringSetting extends Setting<String> {

    boolean onlyNumber;
    public StringSetting(String name, String defaultVal) {
        super(name, defaultVal);
    }

    public StringSetting(String name, String defaultVal, String description, boolean onlyNumber) {
        super(name, defaultVal);
        this.onlyNumber = onlyNumber;
    }

    @Override
    public StringSetting setVisible(Supplier<Boolean> bool) {
        return (StringSetting) super.setVisible(bool);
    }

    public boolean getOnlyNumber() { return this.onlyNumber; }
    public boolean isOnlyNumber() { return this.onlyNumber; }
    public void setOnlyNumber(boolean onlyNumber) { this.onlyNumber = onlyNumber; }
}
