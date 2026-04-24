package vista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.Timer;
import modelo.ObjetoJuego;

public class EventosAreaJuego extends KeyAdapter {
    private AreaJuego areaJuego;
    private Timer reloj;

    public EventosAreaJuego(AreaJuego areaJuego) {
        this.areaJuego = areaJuego;
        
        // Создаем таймер на 40мс (как у учителя для транзиций)
        reloj = new Timer(40, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarJuego();
            }
        });
        reloj.start();
    }

    private void actualizarJuego() {
        // Двигаем врагов
        for (ObjetoJuego en : areaJuego.getEnemigos()) {
            en.mover();
            // Возврат машин на экран
            if (en.getPosX() > 800) en.setPosX(-60);
            if (en.getPosX() < -60) en.setPosX(800);
        }
        areaJuego.repaint();
     // Двигаем машины
        for (ObjetoJuego c : areaJuego.getCoches()) {
            c.mover();
            if (c.getPosX() > 800) c.setPosX(-100);
            if (c.getPosX() < -100) c.setPosX(800);
        }

        // Двигаем бревна
        for (ObjetoJuego t : areaJuego.getTroncos()) {
            t.mover();
            if (t.getPosX() > 800) t.setPosX(-250); // -250 потому что бревна длинные
            if (t.getPosX() < -250) t.setPosX(800);
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int tecla = e.getKeyCode();
        if (tecla == KeyEvent.VK_UP) areaJuego.getRana().saltar(0, -40);
        if (tecla == KeyEvent.VK_DOWN) areaJuego.getRana().saltar(0, 40);
        if (tecla == KeyEvent.VK_LEFT) areaJuego.getRana().saltar(-40, 0);
        if (tecla == KeyEvent.VK_RIGHT) areaJuego.getRana().saltar(40, 0);
        areaJuego.repaint();
    }
}