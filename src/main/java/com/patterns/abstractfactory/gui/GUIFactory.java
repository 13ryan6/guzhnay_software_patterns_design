package com.patterns.abstractfactory.gui;

/**
 * PATRON: ABSTRACT FACTORY
 * Fabrica una familia coherente de widgets (Button, Checkbox, Menu)
 * para un SO especifico, garantizando que nunca se mezclen estilos
 * de distintas plataformas.
 */
public interface GUIFactory {
    Button createButton();
    Checkbox createCheckbox();
    Menu createMenu();
}
