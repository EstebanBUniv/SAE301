package source.ihm.panel;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PanelModifAttribut extends JPanel implements ActionListener
{
    private JComboBox<String> cmbNomAttribut;
    private JButton btnAjouterAttribut;
    private JButton btnSupprimerAttribut;
    private JTextField txtAjoutNomAttribut;

    private Controleur ctrl;

    public PanelModifAttribut(Controleur ctrl)
    {

    	this.ctrl = ctrl;

        /*-------------------------*/
		/* Création des composants */
		/*-------------------------*/
        this.cmbNomAttribut       = new JComboBox<String>();
        this.btnAjouterAttribut   = new JButton("+");
        this.btnSupprimerAttribut = new JButton("-");
        this.txtAjoutNomAttribut  = new JTextField(10);

        /*-------------------------*/
        /* Ajout des composants    */
        /*-------------------------*/

        this.add(this.cmbNomAttribut);
        this.add(this.btnAjouterAttribut);
        this.add(this.btnSupprimerAttribut);

        /*---------------------------*/
        /* Activation des composants */
        /*---------------------------*/

        this.cmbNomAttribut      .addActionListener(this);
        this.btnAjouterAttribut  .addActionListener(this);
        this.btnSupprimerAttribut.addActionListener(this);
        this.txtAjoutNomAttribut .addActionListener(this);
    }
    public void actionPerformed( ActionEvent e )
    {
        if (e.getSource() == this.cmbNomAttribut)
        {
            System.out.println("Nom de l'attribut : " + this.cmbNomAttribut.getSelectedItem());
        }
        else if (e.getSource() == this.btnAjouterAttribut)
        {
            this.removeAll();
            this.add(this.txtAjoutNomAttribut);
            this.add(this.btnAjouterAttribut);
            this.add(this.btnSupprimerAttribut);
            this.repaint();
        }
        else if (e.getSource() == this.btnSupprimerAttribut)
        {
            System.out.println("Bouton 'Supprimer' cliqué");
        }
        else if (e.getSource() == this.txtAjoutNomAttribut)
        {
            String nomAttribut = this.txtAjoutNomAttribut.getText();
            System.out.println("Nom de l'attribut à ajouter : " + nomAttribut);
            //this.cmbNomAttribut.addItem(nomAttribut);
            this.txtAjoutNomAttribut.setText("");
            this.removeAll();
            this.add(this.cmbNomAttribut);
            this.add(this.btnAjouterAttribut);
            this.add(this.btnSupprimerAttribut);
            this.repaint();
        }
    }
}
