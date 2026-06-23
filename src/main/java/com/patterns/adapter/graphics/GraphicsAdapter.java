package com.patterns.adapter.graphics;

/**
 * PATRON: ADAPTER
 * Adapta la libreria vieja (drawLine/drawCircle) a la interfaz nueva
 * (render()) que espera la aplicacion.
 */
public class GraphicsAdapter implements Renderable {

    public enum Shape { LINE, CIRCLE }

    private final LegacyGraphicsLibrary legacyLibrary;
    private final Shape shape;

    public GraphicsAdapter(LegacyGraphicsLibrary legacyLibrary, Shape shape) {
        this.legacyLibrary = legacyLibrary;
        this.shape = shape;
    }

    @Override
    public void render() {
        switch (shape) {
            case LINE -> legacyLibrary.drawLine(0, 0, 10, 10);
            case CIRCLE -> legacyLibrary.drawCircle(5, 5, 3);
        }
    }
}
