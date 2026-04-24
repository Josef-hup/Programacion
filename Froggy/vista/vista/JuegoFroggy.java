	package vista;

import java.awt.BorderLayout;
import java.awt.EventQueue;
import javax.swing.JFrame;

public class JuegoFroggy extends JFrame {
    private static final long serialVersionUID = 1L;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    JuegoFroggy frame = new JuegoFroggy();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public JuegoFroggy() {
        setTitle("Froggy Project");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 910, 720);
        
        // Добавляем твою игровую панель
        AreaJuego area = new AreaJuego();
        getContentPane().add(area, BorderLayout.CENTER);
    }
}