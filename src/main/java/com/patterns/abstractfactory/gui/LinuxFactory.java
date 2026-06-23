package com.patterns.abstractfactory.gui;

public class LinuxFactory implements GUIFactory {
    public Button createButton() { return new LinuxButton(); }
    public Checkbox createCheckbox() { return new LinuxCheckbox(); }
    public Menu createMenu() { return new LinuxMenu(); }
}
