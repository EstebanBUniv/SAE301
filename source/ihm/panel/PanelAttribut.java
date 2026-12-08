package source.ihm.panel;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelAttribut extends JPanel implements ActionListener
{
	private JComboBox<String>  cmbVisibilite;
	private JTextField         txtNomModifAttribut;
	private JTextField         txtTypeAttribut;
	private JTextField         txtPorteeAttribut;
    private PanelModifAttribut panelModifAttribut;
    private Controleur         ctrl;

    public PanelAttribut(Controleur ctrl)
    {
        this.ctrl = ctrl;
    	this.setLayout(new GridLayout(0, 2, 5, 5));

        /*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

        this.cmbVisibilite          = new JComboBox<String>();
        this.txtNomModifAttribut    = new JTextField();
        this.txtTypeAttribut        = new JTextField();
        this.txtPorteeAttribut      = new JTextField();
        this.panelModifAttribut     = new PanelModifAttribut(this.ctrl);
        /*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

        this.add(new JLabel("Visibilité :"));
        this.add(this.cmbVisibilite);
        this.add(new JLabel("Nom de l'attribut :"));
        this.add(panelModifAttribut);
        this.add(new JLabel("Nom modifié de l'attribut :"));
        this.add(this.txtNomModifAttribut);
        this.add(new JLabel("Type de l'attribut :"));
        this.add(this.txtTypeAttribut);
        this.add(new JLabel("Portée de l'attribut :"));
        this.add(this.txtPorteeAttribut);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/
        this.cmbVisibilite      .addActionListener(this);
        this.txtNomModifAttribut.addActionListener(this);
        this.txtTypeAttribut    .addActionListener(this);
        this.txtPorteeAttribut  .addActionListener(this);
    }

    public void actionPerformed( ActionEvent e )
    {
        if (e.getSource() == this.cmbVisibilite)
        {
            System.out.println("Visibilité : " + this.cmbVisibilite.getSelectedItem());
        }
        else if (e.getSource() == this.txtNomModifAttribut)
        {
            System.out.println("Nom modifié de l'attribut : " + this.txtNomModifAttribut.getText());

        }
        else if (e.getSource() == this.txtTypeAttribut)
        {
            System.out.println("Type de l'attribut : " + this.txtTypeAttribut.getText());

        }
        else if (e.getSource() == this.txtPorteeAttribut)
        {
            System.out.println("Portée de l'attribut : " + this.txtPorteeAttribut.getText());
        }
    }

}
