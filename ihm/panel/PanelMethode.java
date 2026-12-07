package panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PanelMethode extends JPanel implements ActionListener
{
    private JTextField txtNomMethode;
	private JTextField txtVisibiliteMethode;
	private JTextField txtNomModifMethode;
	private JTextField txtNomParametre;
	private JTextField txtNomModifParametre;
	private JTextField txtTypeParametre;


    public PanelMethode() 
    {
        /*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

        this.txtNomMethode          = new JTextField();
        this.txtVisibiliteMethode   = new JTextField();
        this.txtNomModifMethode     = new JTextField();
        this.txtNomParametre        = new JTextField();
        this.txtNomModifParametre   = new JTextField();
        this.txtTypeParametre       = new JTextField();

        /*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

        this.add( new JLabel("Nom de la méthode :"));
        this.add( this.txtNomMethode );
        this.add( new JLabel("Visibilité de la méthode :"));
        this.add( this.txtVisibiliteMethode );
        this.add( new JLabel("Nom modifié de la méthode :"));
        this.add( this.txtNomModifMethode );
        this.add( new JLabel("Nom du paramètre :"));
        this.add( this.txtNomParametre );
        this.add( new JLabel("Nom modifié du paramètre :"));
        this.add( this.txtNomModifParametre );
        this.add( new JLabel("Type du paramètre :"));
        this.add( this.txtTypeParametre );
    }

    public void actionPerformed( ActionEvent e )
    {

    }
    
}
