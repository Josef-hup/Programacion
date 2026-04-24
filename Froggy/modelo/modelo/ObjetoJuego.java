package modelo;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class ObjetoJuego {
	
	private Color color;
	private int ancho, alto;
	private int posX,posY;
	private int velocidad;
	private int dirH;
	
	
	public ObjetoJuego(Color color, int ancho, int alto, int posX, int posY, int velocidad, int dirH) {
        this.color = color;
        this.ancho = ancho;
        this.alto = alto;
        this.posX = posX;
        this.posY = posY;
        this.velocidad = velocidad;
        this.dirH = dirH;
    }
	
	public void dibujar(Graphics g) {
        g.setColor(color);
        g.fillRect(posX, posY, ancho, alto); 
    }
	
	public void mover() {
        posX = posX + velocidad * dirH;
    }
    public Rectangle getRect() {
        return new Rectangle(posX, posY, ancho, alto);
    }

    public int getPosX() { return posX; }
    public void setPosX(int posX) { this.posX = posX; }
    public int getPosY() { return posY; }
    public void setPosY(int posY) { this.posY = posY; }
    public int getAncho() { return ancho; }
    public int getAlto() { return alto; }
}
