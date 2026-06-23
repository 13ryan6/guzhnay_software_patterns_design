package com.patterns.adapter.graphics;

/**
 * Libreria antigua (Adaptee) que dibuja con metodos propios y que no
 * se puede/quiere reescribir.
 */
public class LegacyGraphicsLibrary {
    public void drawLine(int x1, int y1, int x2, int y2) {
        System.out.println("[LegacyGraphicsLibrary] Linea de (" + x1 + "," + y1 + ") a (" + x2 + "," + y2 + ")");
    }

    public void drawCircle(int x, int y, int radius) {
        System.out.println("[LegacyGraphicsLibrary] Circulo en (" + x + "," + y + ") radio=" + radius);
    }
}
