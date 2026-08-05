package com.voidnur.client.modules;

public abstract class Module {
    private String name;
    private String description;
    private int key;
    private boolean enabled;

    public Module(String name, String description, int key) {
        this.name = name;
        this.description = description;
        this.key = key;
        this.enabled = false;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getKey() {
        return key;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
        if (enabled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public abstract void onEnable();
    public abstract void onDisable();
    public abstract void onUpdate();
}
