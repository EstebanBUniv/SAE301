package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.GridLayout;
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
    	this.setLayout(new GridLayout(0, 2, 5, 5));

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

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

        this.txtNomMethode       .addActionListener(this);
        this.txtVisibiliteMethode.addActionListener(this);
        this.txtNomModifMethode  .addActionListener(this);
        this.txtNomParametre     .addActionListener(this);
        this.txtNomModifParametre.addActionListener(this);
        this.txtTypeParametre    .addActionListener(this);
    }

    public void actionPerformed( ActionEvent e )
    {
        if (e.getSource() == this.txtNomMethode)
        {
            System.out.println("Nom de la méthode : " + this.txtNomMethode.getText());

        }
        else if (e.getSource() == this.txtVisibiliteMethode)
        {
            System.out.println("Visibilité de la méthode : " + this.txtVisibiliteMethode.getText());

        }
        else if (e.getSource() == this.txtNomModifMethode)
        {
            System.out.println("Nom modifié de la méthode : " + this.txtNomModifMethode.getText());

        }
        else if (e.getSource() == this.txtNomParametre)
        {
            System.out.println("Nom du paramètre : " + this.txtNomParametre.getText());

        }
        else if (e.getSource() == this.txtNomModifParametre)
        {
            System.out.println("Nom modifié du paramètre : " + this.txtNomModifParametre.getText());

        }
        else if (e.getSource() == this.txtTypeParametre)
        {
            System.out.println("Type du paramètre : " + this.txtTypeParametre.getText());
        }
    }

}
