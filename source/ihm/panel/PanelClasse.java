package source.ihm.panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelClasse extends JPanel implements ActionListener
{
    private JTextField txtNomClasse;
	private JTextField txtClasseHeritee;
	private JTextField txtInterfaces;
	private JTextField txtMultiplicite;

    public PanelClasse()
    {
    	this.setLayout(new GridLayout(0, 2, 5, 5));

        /*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

        this.txtNomClasse      = new JTextField();
        this.txtClasseHeritee  = new JTextField();
        this.txtInterfaces     = new JTextField();
        this.txtMultiplicite   = new JTextField();

        /*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

        this.add(new JLabel("Nom de la classe :"));
        this.add(this.txtNomClasse);
        this.add(new JLabel("Classe héritée :"));
        this.add(this.txtClasseHeritee);
        this.add(new JLabel("Interfaces :"));
        this.add(this.txtInterfaces);
        this.add(new JLabel("Multiplicité :"));
        this.add(this.txtMultiplicite);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

        this.txtNomClasse    .addActionListener(this);
        this.txtClasseHeritee.addActionListener(this);
        this.txtInterfaces   .addActionListener(this);
        this.txtMultiplicite .addActionListener(this);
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
        else if (e.getSource() == this.txtMultiplicite)
        {
            System.out.println("Multiplicité : " + this.txtMultiplicite.getText());
        }
    }
}
