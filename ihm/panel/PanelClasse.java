package panel;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class PanelClasse extends JPanel implements ActionListener
{
    private JTextField txtNomClasse;
	private JTextField txtClasseHeritee;
	private JTextField txtInterfaces;
	private JTextField txtMultiplicite;

    public PanelClasse() 
    {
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
    }

    public void actionPerformed( ActionEvent e )
    {

    }
}
