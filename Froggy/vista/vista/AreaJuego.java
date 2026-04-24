package vista;

import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import javax.swing.ImageIcon;

import modelo.Rana;
import modelo.ObjetoJuego;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class AreaJuego extends JPanel {
	private static final long serialVersionUID = 1L;

	private Rana rana;
	private ArrayList<ObjetoJuego> coches;
	private ArrayList<ObjetoJuego> troncos;
	private Image imgFondo;
	private JLabel fondo;
	private JLabel imgLinea2;
	private JLabel imgLinea1;
	private JLabel imgLinea4;
	private JLabel imgBrevnolargo2;
	private JLabel imgBrevnoLargo_1;
	private JLabel imgBrevnoMid;
	private JLabel imgBrevnoMid_1;
	private JLabel imgBrevnoSmall;
	private JLabel imgBrevnoSmall_1;
	private JLabel imgBrevnoSmall_2;
	private JLabel imgLotus_1;
	private JLabel imgLotus_2;
	private JLabel imgLotus_3;
	private JLabel imgLotus_4;

	public AreaJuego() {
		// Ставим лягушку ровно на нижнюю траву
        rana = new Rana(380, 510);
        coches = new ArrayList<>();
        troncos = new ArrayList<>();


		Timer timer = new Timer(30, new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				// Двигаем машины
				for (ObjetoJuego c : coches) {
					c.mover();
					if (c.getPosX() > 800)
						c.setPosX(-100);
					if (c.getPosX() < -100)
						c.setPosX(800);
				}
				// Двигаем бревна
				for (ObjetoJuego t : troncos) {
					t.mover();
					if (t.getPosX() > 800)
						t.setPosX(-250);
					if (t.getPosX() < -250)
						t.setPosX(800);
				}
				// Даем команду перерисовать экран с новыми координатами
				repaint();
			}
		});
		timer.start();

		this.addKeyListener(new KeyAdapter() {
			@Override
			public void keyPressed(KeyEvent e) {
				int tecla = e.getKeyCode();
				int paso = 50;

				if (tecla == KeyEvent.VK_UP) {
					rana.setPosY(rana.getPosY() - paso);
				} else if (tecla == KeyEvent.VK_DOWN) {
					rana.setPosY(rana.getPosY() + paso);
				} else if (tecla == KeyEvent.VK_LEFT) {
					rana.setPosX(rana.getPosX() - paso);
				} else if (tecla == KeyEvent.VK_RIGHT) {
					rana.setPosX(rana.getPosX() + paso);
				}

				if (rana.getPosX() < 0)
					rana.setPosX(0);
				if (rana.getPosX() > 750)
					rana.setPosX(750);
				if (rana.getPosY() < 0)
					rana.setPosY(0);
				if (rana.getPosY() > 550)
					rana.setPosY(550);

				repaint();
			}
		});

		this.setFocusable(true);
		setLayout(null);
		
		imgLotus_1 = new JLabel("");
		imgLotus_1.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/lotus.png")));
		imgLotus_1.setHorizontalAlignment(SwingConstants.CENTER);
		imgLotus_1.setBounds(269, 58, 82, 52);
		add(imgLotus_1);
		
		imgLotus_3 = new JLabel("");
		imgLotus_3.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/lotus.png")));
		imgLotus_3.setHorizontalAlignment(SwingConstants.CENTER);
		imgLotus_3.setBounds(557, 58, 82, 52);
		add(imgLotus_3);
		
		imgLotus_4 = new JLabel("");
		imgLotus_4.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/lotus.png")));
		imgLotus_4.setHorizontalAlignment(SwingConstants.CENTER);
		imgLotus_4.setBounds(715, 58, 82, 52);
		add(imgLotus_4);
		
		imgLotus_2 = new JLabel("");
		imgLotus_2.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/lotus.png")));
		imgLotus_2.setHorizontalAlignment(SwingConstants.CENTER);
		imgLotus_2.setBounds(416, 58, 82, 52);
		add(imgLotus_2);
		
		JLabel imgFrog = new JLabel("");
		imgFrog.setHorizontalAlignment(SwingConstants.CENTER);
		imgFrog.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/frogGo.png")));
		imgFrog.setBounds(416, 648, 58, 44);
		add(imgFrog);
		
		JLabel imgLotus = new JLabel("");
		imgLotus.setHorizontalAlignment(SwingConstants.CENTER);
		imgLotus.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/lotus.png")));
		imgLotus.setBounds(125, 58, 82, 52);
		add(imgLotus);
		
		imgBrevnoSmall_2 = new JLabel("");
		imgBrevnoSmall_2.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/smallBrev.png")));
		imgBrevnoSmall_2.setBounds(610, 121, 195, 50);
		add(imgBrevnoSmall_2);
		
		imgBrevnoSmall_1 = new JLabel("");
		imgBrevnoSmall_1.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/smallBrev.png")));
		imgBrevnoSmall_1.setBounds(295, 121, 195, 50);
		add(imgBrevnoSmall_1);
		
		imgBrevnoSmall = new JLabel("");
		imgBrevnoSmall.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/smallBrev.png")));
		imgBrevnoSmall.setBounds(40, 121, 195, 50);
		add(imgBrevnoSmall);
		
		imgBrevnoMid_1 = new JLabel("");
		imgBrevnoMid_1.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/midlBrev.png")));
		imgBrevnoMid_1.setBounds(520, 206, 285, 50);
		add(imgBrevnoMid_1);
		
		imgBrevnoMid = new JLabel("");
		imgBrevnoMid.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/midlBrev.png")));
		imgBrevnoMid.setBounds(108, 206, 285, 50);
		add(imgBrevnoMid);
		
		imgBrevnoLargo_1 = new JLabel("");
		imgBrevnoLargo_1.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/normBrev.png")));
		imgBrevnoLargo_1.setBounds(218, 277, 355, 50);
		add(imgBrevnoLargo_1);
		
		imgLinea4 = new JLabel("");
		imgLinea4.setIcon(new ImageIcon(AreaJuego.class.getResource("/coches/CocheGrande.png")));
		imgLinea4.setBounds(742, 408, 148, 49);
		add(imgLinea4);
		
		JLabel imgLinea3 = new JLabel("");
		imgLinea3.setIcon(new ImageIcon(AreaJuego.class.getResource("/coches/fioletova.png")));
		imgLinea3.setBounds(10, 475, 70, 35);
		add(imgLinea3);
		
		imgLinea2 = new JLabel("");
		imgLinea2.setIcon(new ImageIcon(AreaJuego.class.getResource("/coches/Escalera.png")));
		imgLinea2.setBounds(793, 538, 97, 44);
		add(imgLinea2);
		
		imgLinea1 = new JLabel("");
		imgLinea1.setIcon(new ImageIcon(AreaJuego.class.getResource("/coches/cocheAmariyo.png")));
		imgLinea1.setBounds(10, 596, 70, 35);
		add(imgLinea1);
		
		fondo = new JLabel("New label");
		fondo.setIcon(new ImageIcon(AreaJuego.class.getResource("/img/mapa3 (2).jpg")));
		fondo.setBounds(10, 11, 900, 706);
		add(fondo);
		this.requestFocusInWindow();

		imgFondo = new ImageIcon("img/mapa3.jpg").getImage();
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);

		if (imgFondo != null) {
			g.drawImage(imgFondo, 0, 0, getWidth(), getHeight(), this);
		} else {
			g.setColor(Color.BLACK);
			g.fillRect(0, 0, getWidth(), getHeight());
		}
	}

	public Rana getRana() {
		return rana;
	}

	public ArrayList<ObjetoJuego> getCoches() {
		return coches;
	}

	public ArrayList<ObjetoJuego> getTroncos() {
		return troncos;
	}
}