package ui;

import javax.swing.JFrame;

public class FenetrePlanche extends JFrame {

    public FenetrePlanche() {
        setTitle("SnowRent - Taille de planche");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        FenetrePlanche fenetre = new FenetrePlanche();
        fenetre.setVisible(true);
    }
}