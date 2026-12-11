package ui;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import model.RidingStyle;
import model.SkillLevel;

public class FenetrePlanche extends JFrame {

	private final JTextField champTaille = new JTextField();
	private final JTextField champPoids = new JTextField();
	private final JComboBox<SkillLevel> listeNiveau = new JComboBox<>(SkillLevel.values());
	private final JComboBox<RidingStyle> listeStyle = new JComboBox<>(RidingStyle.values());
	private final JButton boutonCalculer = new JButton("Calculer");
	private final JLabel labelResultat = new JLabel(" ");

    public FenetrePlanche() {
        setTitle("TaillePlanche");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Taille :"));
        add(champTaille);
        add(champPoids);
        
        add(boutonCalculer);
        add(labelResultat);
    }

    public static void main(String[] args) {
        new FenetrePlanche().setVisible(true);
    }
}