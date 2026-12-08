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

	private JComboBox<String> cmbNomClasseInterface;
	private JButton btnAjouterClasseInterface;
	private JButton btnSupprimerClasseInterface;
	private JTextField txtAjoutNomAttributInterface;

	private JComboBox<String> cmbNomClasseMultiplicite;
	private JButton btnAjouterClasseMultiplicite;
	private JButton btnSupprimerClasseMultiplicite;
	private JTextField txtAjoutNomAttributMultiplicite;

	private JPanel panelInterface;
	private JPanel panelMultiplicite;
	private JPanel panelChamps;

	private int indiceClasse = -1;

	private Controleur ctrl;

	public PanelClasse(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout(0, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelChamps = new JPanel(new GridLayout(0, 2, 5, 5));

		this.panelInterface    = new JPanel();
		this.panelMultiplicite = new JPanel();

		this.txtNomClasse     = new JTextField();
		this.txtClasseHeritee = new JTextField();

		this.cmbNomClasseMultiplicite       = new JComboBox<String>();
		this.btnAjouterClasseMultiplicite   = new JButton("+");
		this.btnSupprimerClasseMultiplicite = new JButton("-");

		this.cmbNomClasseInterface       = new JComboBox<String>();
		this.btnAjouterClasseInterface   = new JButton("+");
		this.btnSupprimerClasseInterface = new JButton("-");

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelInterface.add(this.cmbNomClasseInterface);
		this.panelInterface.add(this.btnAjouterClasseInterface);
		this.panelInterface.add(this.btnSupprimerClasseInterface);

		this.panelMultiplicite.add(this.cmbNomClasseMultiplicite);
		this.panelMultiplicite.add(this.btnAjouterClasseMultiplicite);
		this.panelMultiplicite.add(this.btnSupprimerClasseMultiplicite);

		this.panelChamps.add(new JLabel("Nom de la classe :"));
		this.panelChamps.add(this.txtNomClasse);
		this.panelChamps.add(new JLabel("Classe héritée :"));
		this.panelChamps.add(this.txtClasseHeritee);
		this.panelChamps.add(new JLabel("Interfaces implémentées :"));
		this.panelChamps.add(this.panelInterface);
		this.panelChamps.add(new JLabel("Multiplicité :"));
		this.panelChamps.add(this.panelMultiplicite);

		this.add(this.panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.txtNomClasse    .addActionListener(this);
		this.txtClasseHeritee.addActionListener(this);

		this.cmbNomClasseInterface      .addActionListener(this);
		this.btnAjouterClasseInterface  .addActionListener(this);
		this.btnSupprimerClasseInterface.addActionListener(this);

		this.cmbNomClasseMultiplicite      .addActionListener(this);
		this.btnAjouterClasseMultiplicite  .addActionListener(this);
		this.btnSupprimerClasseMultiplicite.addActionListener(this);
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
		else if (e.getSource() == this.cmbNomClasseMultiplicite)
		{
			System.out.println("Nom de la classe : " + this.cmbNomClasseMultiplicite.getSelectedItem());
		}
		else if (e.getSource() == this.btnSupprimerClasseMultiplicite)
		{
			System.out.println("Bouton 'Supprimer' cliqué");
		}
		else if (e.getSource() == this.txtAjoutNomAttributMultiplicite)
		{
			String nomAttribut = this.txtAjoutNomAttributMultiplicite.getText();
			System.out.println("Nom de la classe à ajouter : " + nomAttribut);
		}
		else if (e.getSource() == this.btnAjouterClasseMultiplicite)
		{
			this.demanderRelation("multiplicite");
		}
		else if (e.getSource() == this.btnAjouterClasseInterface)
		{
			this.demanderRelation("interface");
		}
	}

	private void demanderRelation(String implementation)
	{
		int indice = this.indiceClasse;
		if (indice < 0 || indice >= this.ctrl.getNbClasses())
		{
			JOptionPane.showMessageDialog(this, "Sélectionne d’abord une classe.");
			return;
		}

		String nom = JOptionPane.showInputDialog(this, implementation.equals("interface") ? "Nom de l’interface :" : "Nom de la classe à relier :");

		if (nom == null || nom.trim().isEmpty()) return;

		String erreur = this.ctrl.ajouterRelation(indice, nom.trim(), implementation);
		if (erreur != null)
		{
			JOptionPane.showMessageDialog(this, erreur);
			return;
		}

		this.setText(indice);
	}

	public void setText(int indiceClasseSelectionne)
	{

		this.indiceClasse = indiceClasseSelectionne;
		this.txtNomClasse.setText(this.ctrl.getNomClasse(indiceClasseSelectionne));

		Classe tmp = this.ctrl.getClasseHeriter(indiceClasseSelectionne);
		if (tmp != null) this.txtClasseHeritee.setText(tmp.getNom());


		this.cmbNomClasseInterface.removeAllItems();

		for (String  s : this.ctrl.getNomInterface(indiceClasseSelectionne))
		{
			this.cmbNomClasseInterface.addItem(s);
		}

		this.cmbNomClasseMultiplicite.removeAllItems();

		for (String  s : this.ctrl.getNomMultiplicite(indiceClasseSelectionne))
		{
			this.cmbNomClasseMultiplicite.addItem(s);
		}

		//this.ctrl.getInterface(numClasse)
	}
}
