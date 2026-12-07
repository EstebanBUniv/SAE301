package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelAttribut extends JPanel implements ActionListener
{
	private JTextField txtVisibilite;
	private JTextField txtNomAttribut;
	private JTextField txtNomModifAttribut;
	private JTextField txtTypeAttribut;
	private JTextField txtPorteeAttribut;

    public PanelAttribut()
    {
    	this.setLayout(new GridLayout(0, 2, 5, 5));

        /*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

        this.txtVisibilite          = new JTextField();
        this.txtNomAttribut         = new JTextField();
        this.txtNomModifAttribut    = new JTextField();
        this.txtTypeAttribut        = new JTextField();
        this.txtPorteeAttribut      = new JTextField();
        /*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

        this.add(new JLabel("Visibilité :"));
        this.add(this.txtVisibilite);
        this.add(new JLabel("Nom de l'attribut :"));
        this.add(this.txtNomAttribut);
        this.add(new JLabel("Nom modifié de l'attribut :"));
        this.add(this.txtNomModifAttribut);
        this.add(new JLabel("Type de l'attribut :"));
        this.add(this.txtTypeAttribut);
        this.add(new JLabel("Portée de l'attribut :"));
        this.add(this.txtPorteeAttribut);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/
        this.txtVisibilite      .addActionListener(this);
        this.txtNomAttribut     .addActionListener(this);
        this.txtNomModifAttribut.addActionListener(this);
        this.txtTypeAttribut    .addActionListener(this);
        this.txtPorteeAttribut  .addActionListener(this);
    }

    public void actionPerformed( ActionEvent e )
    {
        if (e.getSource() == this.txtVisibilite)
        {
            System.out.println("Visibilité : " + this.txtVisibilite.getText());

        }
        else if (e.getSource() == this.txtNomAttribut)
        {
            System.out.println("Nom de l'attribut : " + this.txtNomAttribut.getText());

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
