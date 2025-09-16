package projetstrings;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class FrameString {
    private JPanel monPanel;
    private JTextArea champString;
    private JButton boutonResultats;
    private JTextField champMot;
    private JPanel panelOccurences;
    private JLabel reponse1;
    private JLabel reponse3;
    private JLabel reponse2;
    private JLabel reponse4;
    private JLabel reponse5;
    private JLabel reponse6;

    public static void main(String[] args) {
        JFrame frame = new JFrame("FrameString");
        frame.setContentPane(new FrameString().monPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1100, 600);
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }

    public FrameString()
    {
        Ecouteur ec = new Ecouteur ();
        boutonResultats.addActionListener(ec);
    }

    private class Ecouteur implements ActionListener
    {
        @Override
        public void actionPerformed(ActionEvent e) {
            String texte = champString.getText();
            String q1;
            // codez ici question 1 ( caractère à l'indice 8 )
            if(texte.length() >= 9) {
            q1 = String.valueOf(texte.charAt(8));
            }
            else {q1 = ("Le texte n'est pas assez long");
            }
            reponse1.setText(String.valueOf(q1));
            // codez ici question 2 ( indice du premier e )
            if(texte.contains("e")) {
                reponse2.setText(String.valueOf(texte.indexOf("e")));
            }
            else {
                reponse2.setText("Lettre 'e' introuvable");
            }
            // codez ici question 3 ( indice du dernier e )
            if(texte.contains("e")) {
                reponse3.setText(String.valueOf(texte.lastIndexOf("e")));
            }
            else {
                reponse3.setText("Lettre 'e' introuvable");
            }
            // codez ici question 4 ( nombre de caractères de la phrase )
            if(!texte.isEmpty()) {
                reponse4.setText(String.valueOf(texte.length()));
            }
            else {
                reponse4.setText("null");
            }
            // codez ici question 5 ( commence par une majuscule ) ( chercher dans classe Character )
            if(!texte.isEmpty()) {
                reponse5.setText(String.valueOf(Character.isUpperCase(texte.charAt(0))));
            }
            else {
                reponse5.setText("null");
            }
            // codez ici question 6 ( nombre d'occurences d'un mot )
            String word = champMot.getText();
            int compteur = 0;
            while (!texte.isEmpty() && !champMot.getText().isEmpty()){
                if (texte.contains(word)){
                    compteur++;
                }
                else {
                    break;
                }
                texte = texte.substring(texte.indexOf(word) + 1);
            }
            reponse6.setText(String.valueOf(compteur));
        }
	}
}

