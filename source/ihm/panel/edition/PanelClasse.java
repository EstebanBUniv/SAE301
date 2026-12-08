package source.ihm.panel.edition;

import javax.swing.*;

import source.Controleur;
import source.metier.classe.Classe;

import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelClasse extends JPanel implements ActionListener
{
	private JTextField txtNomClasse;
	private JTextField txtClasseHeritee;
	private JTextField txtInterfaces;

	private JComboBox<String> cmbNomClasse;
	private JButton btnAjouterClasse;
	private JButton btnSupprimerClasse;
	private JTextField txtAjoutNomAttribut;

	private JPanel panelModifClasse;
	private JPanel panelChamps;

	private Controleur ctrl;

	public PanelClasse(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout(0, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelChamps     = new JPanel(new GridLayout(0, 2, 5, 5));
		this.panelModifClasse = new JPanel();

		this.txtNomClasse     = new JTextField();
		this.txtClasseHeritee = new JTextField();
		this.txtInterfaces    = new JTextField();

		this.cmbNomClasse       = new JComboBox<String>();
		this.btnAjouterClasse   = new JButton("+");
		this.btnSupprimerClasse = new JButton("-");

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelModifClasse.add(this.cmbNomClasse);
		this.panelModifClasse.add(this.btnAjouterClasse);
		this.panelModifClasse.add(this.btnSupprimerClasse);

		this.panelChamps.add(new JLabel("Nom de la classe :"));
		this.panelChamps.add(this.txtNomClasse);
		this.panelChamps.add(new JLabel("Classe héritée :"));
		this.panelChamps.add(this.txtClasseHeritee);
		this.panelChamps.add(new JLabel("Interfaces implémentées :"));
		this.panelChamps.add(this.txtInterfaces);
		this.panelChamps.add(new JLabel("Multiplicité :"));
		this.panelChamps.add(this.panelModifClasse);

		this.add(this.panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.txtNomClasse    .addActionListener(this);
		this.txtClasseHeritee.addActionListener(this);
		this.txtInterfaces   .addActionListener(this);

		this.cmbNomClasse      .addActionListener(this);
		this.btnAjouterClasse  .addActionListener(this);
		this.btnSupprimerClasse.addActionListener(this);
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
		else if (e.getSource() == this.cmbNomClasse)
		{
			System.out.println("Nom de la classe : " + this.cmbNomClasse.getSelectedItem());
		}
		else if (e.getSource() == this.btnAjouterClasse)
		{
			this.panelModifClasse.removeAll();
			this.panelModifClasse.add(this.cmbNomClasse);
			this.panelModifClasse.add(this.btnAjouterClasse);
			this.panelModifClasse.add(this.btnSupprimerClasse);
		}
		else if (e.getSource() == this.btnSupprimerClasse)
		{
			System.out.println("Bouton 'Supprimer' cliqué");
		}
		else if (e.getSource() == this.txtAjoutNomAttribut)
		{
			String nomAttribut = this.txtAjoutNomAttribut.getText();
			System.out.println("Nom de la classe à ajouter : " + nomAttribut);
		}
	}

	public void setText(int indiceClasseSelectionne)
	{
		this.txtNomClasse.setText(this.ctrl.getNomClasse(indiceClasseSelectionne));

		Classe tmp = this.ctrl.getClasseHerite(indiceClasseSelectionne);
		if (tmp != null) this.txtClasseHeritee.setText(tmp.getNom());

		//this.ctrl.getInterface(numClasse)
	}
}
