package source.ihm.panel.edition;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

public class PanelClasse extends JPanel implements ActionListener
{
	private JTextField txtNomClasse;
	private JTextField txtNouveauNomClasse;
	private JLabel lblNomClasse;
	private JButton btnAjouterClasse;
	private JButton btnSupprimerClasse;
	private JPanel panelGestionClasse;

	private JComboBox<String> cmbNomClasseStereotype;
	private JButton btnAjouterStereotype;
	private JButton btnSupprimerStereotype;

	private JComboBox<String> cmbClassePredefini;
	private JButton btnAjouterPredefini;
	private JButton btnSupprimerPredefini;

	private JPanel panelChamps;
	private JPanel panelStereotype;
	private JPanel panelPredefini;

	private JComboBox<String> cmbVisibilite;
	private boolean           enRemplissage;

	private JCheckBox chkAttributs;
	private JCheckBox chkMethodes;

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

		this.panelGestionClasse = new JPanel();
		this.panelStereotype   = new JPanel();
		this.panelPredefini = new JPanel();

		this.txtNomClasse     = new JTextField(10);
		this.txtNouveauNomClasse = new JTextField(10);
		this.lblNomClasse = new JLabel("Classe :", SwingConstants.LEFT);
		this.lblNomClasse.setPreferredSize(new Dimension(115, 25));
		this.lblNomClasse.setMinimumSize(new Dimension(115, 25));
		this.lblNomClasse.setMaximumSize(new Dimension(115, 25));
		this.btnAjouterClasse = new JButton(Icones.PLUS);
		this.btnSupprimerClasse = new JButton(Icones.MOINS);
		this.btnSupprimerClasse.setEnabled(false);

		this.cmbNomClasseStereotype = new JComboBox<String>();
		this.btnAjouterStereotype   = new JButton(Icones.PLUS);
		this.btnSupprimerStereotype = new JButton(Icones.MOINS);

		this.cmbClassePredefini = new JComboBox<String>();
		this.btnAjouterPredefini = new JButton(Icones.PLUS);
		this.btnSupprimerPredefini = new JButton(Icones.MOINS);

		this.cmbVisibilite = new JComboBox<String>(this.ctrl.getVisibilites());

		this.chkAttributs = new JCheckBox("Attributs");
		this.chkMethodes  = new JCheckBox("Méthodes");

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelGestionClasse.add(this.lblNomClasse);
		this.panelGestionClasse.add(this.txtNomClasse);
		this.panelGestionClasse.add(this.btnAjouterClasse);
		this.panelGestionClasse.add(this.btnSupprimerClasse);

		this.panelStereotype.add(this.cmbNomClasseStereotype);
		this.panelStereotype.add(this.btnAjouterStereotype);
		this.panelStereotype.add(this.btnSupprimerStereotype);

		this.panelPredefini.add(this.cmbClassePredefini);
		this.panelPredefini.add(this.btnAjouterPredefini);
		this.panelPredefini.add(this.btnSupprimerPredefini);

		this.panelChamps.add( new JLabel("Stéréotype :"));
		this.panelChamps.add( this.panelStereotype );
		this.panelChamps.add( new JLabel("Prédéfini :"));
		this.panelChamps.add( this.panelPredefini);
		this.panelChamps.add(new JLabel("Visibilité :"));
		this.panelChamps.add(this.cmbVisibilite);

		JPanel panelCompartiments = new JPanel();
		panelCompartiments.add(this.chkAttributs);
		panelCompartiments.add(this.chkMethodes);
		this.panelChamps.add(new JLabel("Compartiments affichés :"));
		this.panelChamps.add(panelCompartiments);

		this.panelChamps.setVisible(false);
		this.add(this.panelGestionClasse, BorderLayout.NORTH);
		this.add(this.panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.txtNomClasse    .addActionListener(this);
		this.txtNouveauNomClasse.addActionListener(this);
		this.btnAjouterClasse.addActionListener(this);
		this.btnSupprimerClasse.addActionListener(this);

		this.cmbNomClasseStereotype.addActionListener(this);
		this.btnAjouterStereotype  .addActionListener(this);
		this.btnSupprimerStereotype.addActionListener(this);

		this.cmbClassePredefini.addActionListener(this);
		this.btnAjouterPredefini.addActionListener(this);
		this.btnSupprimerPredefini.addActionListener(this);

		this.cmbVisibilite.addActionListener(this);

		this.chkAttributs.addActionListener(this);
		this.chkMethodes .addActionListener(this);
	}

	public void actionPerformed( ActionEvent e )
	{
		if (e.getSource() == this.btnAjouterClasse)
		{
			if (this.txtNouveauNomClasse.getParent() == this.panelGestionClasse)
			{
				this.txtNouveauNomClasse.setText("");
				this.afficherGestionNomClasse();
				return;
			}

			this.panelGestionClasse.removeAll();
			this.lblNomClasse.setText("Nouvelle classe :");
			this.panelGestionClasse.add(this.lblNomClasse);
			this.panelGestionClasse.add(this.txtNouveauNomClasse);
			this.panelGestionClasse.add(this.btnAjouterClasse);
			this.panelGestionClasse.add(this.btnSupprimerClasse);
			this.btnAjouterClasse.setIcon(null);
			this.btnAjouterClasse.setText("Annuler");
			this.btnAjouterClasse.setPreferredSize(new Dimension(80, 25));
			this.btnAjouterClasse.setMinimumSize(new Dimension(80, 25));
			this.btnAjouterClasse.setMaximumSize(new Dimension(80, 25));
			this.panelGestionClasse.revalidate();
			this.panelGestionClasse.repaint();
			this.txtNouveauNomClasse.requestFocusInWindow();
		}
		else if (e.getSource() == this.txtNouveauNomClasse)
		{
			String erreur = this.ctrl.ajouterClasse(this.txtNouveauNomClasse.getText());
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				return;
			}

			this.txtNouveauNomClasse.setText("");
			this.afficherGestionNomClasse();
		}
		else if (e.getSource() == this.btnSupprimerClasse)
		{
			supprimerClasse();
		}
		else if (e.getSource() == this.txtNomClasse)
		{
			if (this.indiceClasse == -1) return;

			String nom = this.txtNomClasse.getText();
			String erreur = this.ctrl.validerNomClasse(this.indiceClasse, nom);
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				this.txtNomClasse.setText(this.ctrl.getNomClasse(this.indiceClasse));
				return;
			}

			this.ctrl.setNomClasse(this.indiceClasse, nom);
		}
		else if ( e.getSource() == this.btnAjouterStereotype )
		{
			this.ajouterStereotype();
		}
		else if ( e.getSource() ==this.btnSupprimerStereotype )
		{
			if (this.cmbNomClasseStereotype.getSelectedIndex() == -1) return;
			this.ctrl.supprimerStereotypeClasse(this.indiceClasse, this.cmbNomClasseStereotype.getSelectedIndex());

			this.cmbNomClasseStereotype.removeAllItems();
			for (String s : this.ctrl.getStereotypesClasse(this.indiceClasse))
				this.cmbNomClasseStereotype.addItem(s);
		}
		else if ( e.getSource() == this.btnAjouterPredefini )
		{
			this.ajouterPredefini();
		}
		else if ( e.getSource() == this.btnSupprimerPredefini )
		{
			if (this.cmbClassePredefini.getSelectedIndex() == -1) return;
			this.ctrl.supprimerPredefiniClasse(this.indiceClasse, this.cmbClassePredefini.getSelectedIndex());

			this.cmbClassePredefini.removeAllItems();
			for (String s : this.ctrl.getPredefinisClasse(this.indiceClasse))
				this.cmbClassePredefini.addItem(s);
		}
		else if (e.getSource() == this.cmbVisibilite)
		{
			if (this.enRemplissage || this.indiceClasse == -1) return;
			this.ctrl.setVisibiliteClasse(this.indiceClasse, (String) this.cmbVisibilite.getSelectedItem());
		}
		else if (e.getSource() == this.chkAttributs)
		{
			if (this.indiceClasse == -1) return;
			this.ctrl.setAfficheAttributsClasse(this.indiceClasse, this.chkAttributs.isSelected());
		}
		else if (e.getSource() == this.chkMethodes)
		{
			if (this.indiceClasse == -1) return;
			this.ctrl.setAfficheMethodesClasse(this.indiceClasse, this.chkMethodes.isSelected());
		}
	}

	private void afficherGestionNomClasse()
	{
		this.panelGestionClasse.removeAll();
		this.lblNomClasse.setText("Classe :");
		this.panelGestionClasse.add(this.lblNomClasse);
		this.panelGestionClasse.add(this.txtNomClasse);
		this.panelGestionClasse.add(this.btnAjouterClasse);
		this.panelGestionClasse.add(this.btnSupprimerClasse);
		this.btnAjouterClasse.setText(null);
		this.btnAjouterClasse.setIcon(Icones.PLUS);
		this.btnAjouterClasse.setPreferredSize(new Dimension(25, 25));
		this.btnAjouterClasse.setMinimumSize(new Dimension(25, 25));
		this.btnAjouterClasse.setMaximumSize(new Dimension(25, 25));
		this.panelGestionClasse.revalidate();
		this.panelGestionClasse.repaint();
	}


	private void ajouterStereotype()
	{
		if (this.indiceClasse < 0 || this.indiceClasse >= this.ctrl.getNbClasses())
		{
			JOptionPane.showMessageDialog(this, "Sélectionne d’abord une classe.");
			return;
		}

		String stereotype = JOptionPane.showInputDialog(this, "Nom du stéréotype :");

		if (stereotype == null || stereotype.trim().isEmpty()) return;

		this.ctrl.ajouterStereotypeClasse(this.indiceClasse, stereotype);

		this.cmbNomClasseStereotype.removeAllItems();
		for (String s : this.ctrl.getStereotypesClasse(this.indiceClasse))
			this.cmbNomClasseStereotype.addItem(s);

	}

	private void ajouterPredefini()
	{
		if (this.indiceClasse < 0 || this.indiceClasse >= this.ctrl.getNbClasses())
		{
			JOptionPane.showMessageDialog(this, "Sélectionne d’abord une classe.");
			return;
		}

		String predefini = JOptionPane.showInputDialog(this, "Nom du predefini :");

		if (predefini == null || predefini.trim().isEmpty()) return;

		this.ctrl.ajouterPredefiniClasse(this.indiceClasse, predefini);

		this.cmbClassePredefini.removeAllItems();
		for (String s : this.ctrl.getPredefinisClasse(this.indiceClasse))
			this.cmbClassePredefini.addItem(s);

	}

	public void setText(int indiceClasseSelectionne)
	{
		/* Un ajout de classe non validé est annulé */
		if (this.txtNouveauNomClasse.getParent() == this.panelGestionClasse)
		{
			this.txtNouveauNomClasse.setText("");
			this.afficherGestionNomClasse();
		}

		this.indiceClasse = indiceClasseSelectionne;
		if (indiceClasseSelectionne < 0 || indiceClasseSelectionne >= this.ctrl.getNbClasses())
		{
			this.panelChamps.setVisible(false);
			this.btnSupprimerClasse.setEnabled(false);
			this.txtNomClasse.setText("");
			return;
		}

		this.panelChamps.setVisible(true);
		this.btnSupprimerClasse.setEnabled(true);
		this.txtNomClasse.setText(this.ctrl.getNomClasse(indiceClasseSelectionne));

		this.cmbNomClasseStereotype.removeAllItems();
		for (String s : this.ctrl.getStereotypesClasse(indiceClasseSelectionne))
			this.cmbNomClasseStereotype.addItem(s);

		this.cmbClassePredefini.removeAllItems();
		for (String s : this.ctrl.getPredefinisClasse(indiceClasseSelectionne))
			this.cmbClassePredefini.addItem(s);

		this.enRemplissage = true;
		this.cmbVisibilite.setSelectedItem(this.ctrl.getVisibiliteClasse(indiceClasseSelectionne));
		this.enRemplissage = false;

		this.chkAttributs.setSelected(this.ctrl.getAfficheAttributsClasse(indiceClasseSelectionne));
		this.chkMethodes .setSelected(this.ctrl.getAfficheMethodesClasse (indiceClasseSelectionne));
	}

	public void supprimerClasse()
	{
		if (this.indiceClasse < 0 || this.indiceClasse >= this.ctrl.getNbClasses()) return;

		int choix = JOptionPane.showConfirmDialog(
			this,
			"Supprimer la classe " + this.ctrl.getNomClasse(this.indiceClasse) + " ?",
			"Confirmation",
			JOptionPane.YES_NO_OPTION
		);
		if (choix == JOptionPane.YES_OPTION)
			this.ctrl.supprimerClasse(this.indiceClasse);
	}
}
