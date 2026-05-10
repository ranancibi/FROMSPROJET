package oi.fromesproject;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class MaFenetre extends JFrame implements ActionListener, ItemListener, FocusListener {

    static public final String[] nomCouleurs = {
        "rouge", "vert", "jaune", "bleu"
    };

    static public final Color[] couleurs = {
        Color.red, Color.green, Color.yellow, Color.blue
    };

    private PaneauDessin panDes;
    private JPanel panCom;
    private JComboBox comboCoulFond;
    private JTextField txtLargeur, txtHauteur;
    private JCheckBox cOvale, cRectangle;

    public MaFenetre() {

        setTitle("FIGURES");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Container contenu = getContentPane();

        /** panneau dessin **/
        panDes = new PaneauDessin();
        contenu.add(panDes);

        panDes.setBackground(Color.white);

        /** panneau commandes **/
        panCom = new JPanel();
        contenu.add(panCom, BorderLayout.SOUTH);

        /** choix couleur **/
        comboCoulFond = new JComboBox(nomCouleurs);
        panCom.add(comboCoulFond);
        comboCoulFond.addItemListener(this);

        /** dimensions **/
        JLabel dim = new JLabel("DIMENSIONS");
        panCom.add(dim);

        txtLargeur = new JTextField("100", 5);
        panCom.add(txtLargeur);
        txtLargeur.addActionListener(this);
        txtLargeur.addFocusListener(this);

        txtHauteur = new JTextField("100", 5);
        panCom.add(txtHauteur);
        txtHauteur.addActionListener(this);
        txtHauteur.addFocusListener(this);

        /** formes **/
        cOvale = new JCheckBox("Cercle");
        panCom.add(cOvale);
        cOvale.addActionListener(this);

        cRectangle = new JCheckBox("Carre");
        panCom.add(cRectangle);
        cRectangle.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ev) {

        if (ev.getSource() == txtLargeur)
            setLargeur();

        if (ev.getSource() == txtHauteur)
            setHauteur();

        if (ev.getSource() == cOvale)
            panDes.setOvale(cOvale.isSelected());

        if (ev.getSource() == cRectangle)
            panDes.setRectangle(cRectangle.isSelected());

        panDes.repaint();
    }

    public void itemStateChanged(ItemEvent e) {

        String couleur = (String) comboCoulFond.getSelectedItem();
        panDes.setCouleur(couleur);
    }

    public void focusLost(FocusEvent e) {

        if (e.getSource() == txtLargeur) {
            setLargeur();
            panDes.repaint();
        }

        if (e.getSource() == txtHauteur) {
            setHauteur();
            panDes.repaint();
        }
    }

    public void focusGained(FocusEvent e) {
    }

    private void setLargeur() {

        String ch = txtLargeur.getText();
        panDes.setLargeur(Integer.parseInt(ch));
    }

    private void setHauteur() {

        String ch = txtHauteur.getText();
        panDes.setHauteur(Integer.parseInt(ch));
    }
}

class PaneauDessin extends JPanel {

    private boolean rectangle = false;
    private boolean ovale = false;

    private int largeur = 300;
    private int hauteur = 85;

    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        if (ovale)
            g.drawOval(150, 150, largeur, hauteur);

        if (rectangle)
            g.drawRect(200, 50, largeur, hauteur);
    }

    public void setRectangle(boolean b) {
        rectangle = b;
    }

    public void setOvale(boolean b) {
        ovale = b;
    }

    public void setLargeur(int l) {
        largeur = l;
    }

    public void setHauteur(int h) {
        hauteur = h;
    }

    public void setCouleur(String c) {

        for (int i = 0; i < MaFenetre.nomCouleurs.length; i++) {

            if (c.equals(MaFenetre.nomCouleurs[i])) {

                setBackground(MaFenetre.couleurs[i]);
            }
        }
    }
}

public class FromesProject {

    public static void main(String[] args) {

        MaFenetre fen = new MaFenetre();
        fen.setVisible(true);
    }
}