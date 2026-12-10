package org.iesalandalus.programacion.robot.modelo;

public record Zona(int ancho, int alto) {

    public static final int ANCHO_MINIMO = 10;
    public static final int ANCHO_MAXIMO = 100;
    public static final int ALTO_MINIMO = 10;
    public static final int ALTO_MAXIMO = 100;

    public Zona {
        validarAncho(ancho);
        validarAlto(alto);
    }

    public Zona() {
        this(ANCHO_MINIMO, ALTO_MINIMO);
    }

    private void validarAncho(int ancho) {
        if (ancho < ANCHO_MINIMO || ancho > ANCHO_MAXIMO) {
            throw new IllegalArgumentException("Ancho no válido.");
        }
    }

    private void validarAlto(int alto) {
        if (alto < ALTO_MINIMO || alto > ALTO_MAXIMO) {
            throw new IllegalArgumentException("Alto no válido.");
        }
    }

    public Coordenada getCentro() {
        int centroAncho = ancho / 2;
        int centroAlto = alto / 2;

        return new Coordenada(centroAncho, centroAlto);
    }

    public boolean pertenece(Coordenada coordenada) {
        if (coordenada == null) {
            throw new NullPointerException("La coordenada no puede ser nula.");
        }

        return perteneceX(coordenada.x())
                && perteneceY(coordenada.y());
    }

    private boolean perteneceX(int x) {
        boolean perteneceX;

        if (x >= ancho || x < 0) {
            perteneceX = false;
        } else {
            perteneceX = true;
        }

        return perteneceX;
    }

    private boolean perteneceY(int y) {
        boolean perteneceY;

        if (y >= alto || y < 0) {
            perteneceY = false;
        } else {
            perteneceY = true;
        }

        return perteneceY;
    }
}