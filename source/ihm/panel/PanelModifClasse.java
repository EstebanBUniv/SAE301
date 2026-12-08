package source.ihm.panel;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PanelModifClasse extends JPanel implements ActionListener
{
    private JComboBox<String> cmbNomClasse;
    private JButton btnAjouterClasse;
    private JButton btnSupprimerClasse;
    private JTextField txtAjoutNomAttribut;

    private Controleur ctrl;

    public PanelModifClasse(Controleur ctrl)
    {

    	this.ctrl = ctrl;

        /*-------------------------*/
		/* Création des composants */
		/*-------------------------*/
        this.cmbNomClasse       = new JComboBox<String>();
        this.btnAjouterClasse   = new JButton("+");
        this.btnSupprimerClasse = new JButton("-");

        /*-------------------------*/
        /* Ajout des composants    */
        /*-------------------------*/

        this.add(this.cmbNomClasse);
        this.add(this.btnAjouterClasse);
        this.add(this.btnSupprimerClasse);

        /*---------------------------*/
        /* Activation des composants */
        /*---------------------------*/

        this.cmbNomClasse      .addActionListener(this);
        this.btnAjouterClasse  .addActionListener(this);
        this.btnSupprimerClasse.addActionListener(this);
    }
    public void actionPerformed( ActionEvent e )
    {
        if (e.getSource() == this.cmbNomClasse)
        {
            System.out.println("Nom de la classe : " + this.cmbNomClasse.getSelectedItem());
        }
        else if (e.getSource() == this.btnAjouterClasse)
        {
            this.removeAll();
            this.add(this.cmbNomClasse);
            this.add(this.btnAjouterClasse);
            this.add(this.btnSupprimerClasse);
        }
        else if (e.getSource() == this.btnSupprimerClasse)
        {
            System.out.println("Bouton 'Supprimer' cliqué");
        }
        else if (e.getSource() == this.txtAjoutNomAttribut)
        {
            String nomAttribut = this.txtAjoutNomAttribut.getText();
            System.out.println("Nom de la classe à ajouter : " + nomAttribut);
        }
    }
}
