package source.ihm.panel;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PanelModifMethode extends JPanel implements ActionListener
{

    private JComboBox<String> cmbMethode;
    private JButton btnAjouterMethode;
    private JButton btnSupprimerMethode;
    private JTextField txtAjoutNomMethode;

    private Controleur ctrl;

    public PanelModifMethode(Controleur ctrl)
    {

    	this.ctrl = ctrl;

        /*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

        this.cmbMethode          = new JComboBox<String>();
        this.btnAjouterMethode   = new JButton("+");
        this.btnSupprimerMethode = new JButton("-");
        this.txtAjoutNomMethode  = new JTextField(10);

        /*-------------------------*/
        /* Ajout des composants    */
        /*-------------------------*/

        this.add(this.cmbMethode);
        this.add(this.btnAjouterMethode);
        this.add(this.btnSupprimerMethode);

        /*---------------------------*/
        /* Activation des composants */
        /*---------------------------*/

        this.cmbMethode          .addActionListener(this);
        this.btnAjouterMethode   .addActionListener(this);
        this.btnSupprimerMethode .addActionListener(this);
        this.txtAjoutNomMethode  .addActionListener(this);

    }
    public void actionPerformed( ActionEvent e )
    {
       if (e.getSource() == this.cmbMethode)
        {
            System.out.println("Nom de la méthode : " + this.cmbMethode.getSelectedItem());
        }
        else if (e.getSource() == this.btnAjouterMethode)
        {
            this.removeAll();
            this.add(this.txtAjoutNomMethode);
            this.add(this.btnAjouterMethode);
            this.add(this.btnSupprimerMethode);
            this.repaint();
        }
        else if (e.getSource() == this.btnSupprimerMethode)
        {
            System.out.println("Bouton 'Supprimer' cliqué");
        }
        else if (e.getSource() == this.txtAjoutNomMethode)
        {
            String nomMethode = this.txtAjoutNomMethode.getText();
            System.out.println("Nom de la méthode à ajouter : " + nomMethode);
            this.removeAll();
            this.add(this.cmbMethode);
            this.add(this.btnAjouterMethode);
            this.add(this.btnSupprimerMethode);
            this.repaint();

        }
    }
}
