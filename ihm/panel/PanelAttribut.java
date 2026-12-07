package panel;

import javax.swing.*;
import java.awt.event.ActionListener;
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
    }

    public void actionPerformed( ActionEvent e )
    {

    }
    
}
