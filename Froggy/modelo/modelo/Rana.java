package modelo;

import java.awt.Color;

public class Rana extends ObjetoJuego {
    
    public Rana(int posX, int posY) {
        super(Color.GREEN, 40, 40, posX, posY, 0, 0);
    }

    public void saltar(int dx, int dy) {
        setPosX(getPosX() + dx);
        setPosY(getPosY() + dy);
    }
}