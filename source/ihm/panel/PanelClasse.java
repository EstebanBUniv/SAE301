package source.ihm.panel;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelClasse extends JPanel implements ActionListener
{
    private JTextField txtNomClasse;
	private JTextField txtClasseHeritee;
	private JTextField txtInterfaces;
	private PanelModifClasse panelModifClasse;

	private Controleur ctrl;

    public PanelClasse(Controleur ctrl)
    {
    	this.setLayout(new GridLayout(0, 2, 5, 5));

     	this.ctrl = ctrl;

        /*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

        this.txtNomClasse      = new JTextField();
        this.txtClasseHeritee  = new JTextField();
        this.txtInterfaces     = new JTextField();

        this.panelModifClasse   = new PanelModifClasse(this.ctrl);

        /*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

        this.add(new JLabel("Nom de la classe :"));
        this.add(this.txtNomClasse);
        this.add(new JLabel("Classe héritée :"));
        this.add(this.txtClasseHeritee);
        this.add(new JLabel("Interfaces implémentées :"));
        this.add(this.txtInterfaces);
        this.add(new JLabel("Multiplicité :"));
        this.add(this.panelModifClasse);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

        this.txtNomClasse    .addActionListener(this);
        this.txtClasseHeritee.addActionListener(this);
        this.txtInterfaces   .addActionListener(this);
    }

    public void actionPerformed( ActionEvent e )
    {
        if (e.getSource() == this.txtNomClasse)
        {
            System.out.println("Nom de la classe : " + this.txtNomClasse.getText());

        }
        else if (e.getSource() == this.txtClasseHeritee)
        {
            System.out.println("Classe héritée : " + this.txtClasseHeritee.getText());

        }
        else if (e.getSource() == this.txtInterfaces)
        {
            System.out.println("Interfaces : " + this.txtInterfaces.getText());

        }
    }
}
