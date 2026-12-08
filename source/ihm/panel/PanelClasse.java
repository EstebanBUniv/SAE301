package source.ihm.panel;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelClasse extends JPanel implements ActionListener
{
	private JTextField txtNomClasse;
	private JTextField txtClasseHeritee;
	private JTextField txtInterfaces;
	private PanelModifClasse panelModifClasse;

	private JPanel panelChamps;

	private Controleur ctrl;

	public PanelClasse(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout(0, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelChamps = new JPanel(new GridLayout(0, 2, 5, 5));

		this.txtNomClasse      = new JTextField();
		this.txtClasseHeritee  = new JTextField();
		this.txtInterfaces     = new JTextField();

		this.panelModifClasse   = new PanelModifClasse(this.ctrl);

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		panelChamps.add(new JLabel("Nom de la classe :"));
		panelChamps.add(this.txtNomClasse);
		panelChamps.add(new JLabel("Classe héritée :"));
		panelChamps.add(this.txtClasseHeritee);
		panelChamps.add(new JLabel("Interfaces implémentées :"));
		panelChamps.add(this.txtInterfaces);
		panelChamps.add(new JLabel("Multiplicité :"));
		panelChamps.add(this.panelModifClasse);

		this.add(panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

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
	
	public void setText(int indiceClasseSelectionne)
	{
		this.txtNomClasse.setText(this.ctrl.getNomClasse(indiceClasseSelectionne));
	}
}
