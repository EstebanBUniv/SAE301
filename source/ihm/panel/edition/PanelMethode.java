package source.ihm.panel.edition;

import source.Controleur;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelMethode extends JPanel implements ActionListener
{
	private JComboBox<String> cmbVisibilite;
	private JTextField        txtNomModifMethode;
	private JTextField        txtNomModifParametre;
	private JTextField        txtTypeParametre;

	private JComboBox<String> cmbTypeRetour;

	private JComboBox<String> cmbMethode;
	private JButton           btnAjouterMethode;
	private JButton           btnSupprimerMethode;
	private JButton           btnAfficherMethode;
	private JButton           btnAfficherTout;
	private JTextField        txtAjoutNomMethode;

	private JComboBox<String> cmbParametre;
	private JButton           btnAjouterParametre;
	private JButton           btnSupprimerParametre;
	private JButton           btnAfficherParametre;
	private JTextField        txtAjoutNomParametre;

	private JComboBox<String> cmbMethodeStereotype;
	private JButton btnAjouterMethodeStereotype;
	private JButton btnSupprimerMethodeStereotype;

	private JComboBox<String> cmbMethodePredefini;
	private JButton btnAjouterPredefini;
	private JButton btnSupprimerPredefini;

	private JRadioButton rbStatique;
	private JRadioButton rbInstance;

	private ButtonGroup  bGroupe;

	private JPanel panelMethodeStereotype;
	private JPanel panelModifMethode;
	private JPanel panelModifParametre;
	private JPanel panelPredefini;
	private JPanel panelPortee;

	private JPanel panelPartieMethode;
	private JPanel panelPartieParametre;
	private JPanel panelPartieRetour;

	private Controleur ctrl;

	private int     indiceClasse;
	private boolean enRemplissage;

	public PanelMethode(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.indiceClasse  = -1;
		this.enRemplissage = false;
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelModifMethode   = new JPanel();
		this.panelModifParametre = new JPanel();
		this.panelMethodeStereotype = new JPanel();
		this.panelPredefini = new JPanel();
		this.panelPortee             = new JPanel();

		this.panelPartieMethode   = new JPanel(new GridLayout(0, 2, 20, 20));
		this.panelPartieParametre = new JPanel(new GridLayout(0, 2, 20, 20));
		this.panelPartieRetour    = new JPanel(new GridLayout(0, 2, 20, 20));

		this.cmbVisibilite        = new JComboBox<String>(this.ctrl.getVisibilites());
		this.txtNomModifMethode   = new JTextField();
		this.txtNomModifParametre = new JTextField();
		this.txtTypeParametre     = new JTextField();

		this.cmbMethode          = new JComboBox<String>();

		this.btnAjouterMethode = new JButton(Icones.PLUS);

		this.btnSupprimerMethode = new JButton(Icones.MOINS);
		this.btnAfficherMethode  = new JButton(Icones.OEIL);
		this.btnAfficherTout     = new JButton(Icones.OEIL_DOUBLE_BARRE);
		this.txtAjoutNomMethode  = new JTextField(10);

		this.cmbParametre          = new JComboBox<String>();
		this.btnAjouterParametre   = new JButton(Icones.PLUS);
		this.btnSupprimerParametre = new JButton(Icones.MOINS);
		this.btnAfficherParametre  = new JButton(Icones.OEIL);
		this.txtAjoutNomParametre  = new JTextField(10);

		this.cmbMethodeStereotype          = new JComboBox<String>();
		this.btnAjouterMethodeStereotype   = new JButton(Icones.PLUS);
		this.btnSupprimerMethodeStereotype = new JButton(Icones.MOINS);

		this.cmbMethodePredefini = new JComboBox<String>();
		this.btnAjouterPredefini = new JButton(Icones.PLUS);
		this.btnSupprimerPredefini = new JButton(Icones.MOINS);

		this.rbStatique = new JRadioButton("statique");
		this.rbInstance = new JRadioButton("instance");

		this.cmbTypeRetour = new JComboBox<String>(this.ctrl.getTypesRetour());
		this.cmbTypeRetour.setEditable(true);

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelModifMethode.add(this.cmbMethode);
		this.panelModifMethode.add(this.btnAjouterMethode);
		this.panelModifMethode.add(this.btnSupprimerMethode);
		this.panelModifMethode.add(this.btnAfficherMethode);
		this.panelModifMethode.add(this.btnAfficherTout);

		this.panelModifParametre.add(this.cmbParametre);
		this.panelModifParametre.add(this.btnAjouterParametre);
		this.panelModifParametre.add(this.btnSupprimerParametre);
		this.panelModifParametre.add(this.btnAfficherParametre);

		this.panelMethodeStereotype.add(this.cmbMethodeStereotype);
		this.panelMethodeStereotype.add(this.btnAjouterMethodeStereotype);
		this.panelMethodeStereotype.add(this.btnSupprimerMethodeStereotype);

		this.bGroupe = new ButtonGroup();
		this.bGroupe.add(this.rbStatique);
		this.bGroupe.add(this.rbInstance);

		this.panelPortee.add(this.rbStatique);
		this.panelPortee.add(this.rbInstance);

		this.panelPredefini.add(this.cmbMethodePredefini);
		this.panelPredefini.add(this.btnAjouterPredefini);
		this.panelPredefini.add(this.btnSupprimerPredefini);

		this.panelPartieMethode.add( new JLabel("Méthodes :"));
		this.panelPartieMethode.add( this.panelModifMethode );
		this.panelPartieMethode.add( new JLabel("Visibilité :"));
		this.panelPartieMethode.add( this.cmbVisibilite );
		this.panelPartieMethode.add( new JLabel("Nom :"));
		this.panelPartieMethode.add( this.txtNomModifMethode );

		this.panelPartieParametre.add( new JLabel("Paramètres :"));
		this.panelPartieParametre.add( this.panelModifParametre );
		this.panelPartieParametre.add( new JLabel("Nom :"));
		this.panelPartieParametre.add( this.txtNomModifParametre );
		this.panelPartieParametre.add( new JLabel("Type :"));
		this.panelPartieParametre.add( this.txtTypeParametre );

		this.panelPartieRetour.add( new JLabel("Type de retour :"));
		this.panelPartieRetour.add( this.cmbTypeRetour );
		this.panelPartieRetour.add( new JLabel("Stéréotype :"));
		this.panelPartieRetour.add( this.panelMethodeStereotype );
		this.panelPartieRetour.add( new JLabel("Prédéfini :"));
		this.panelPartieRetour.add( this.panelPredefini);
		this.panelPartieRetour.add(new JLabel("Portée :"));
		this.panelPartieRetour.add(this.panelPortee);

		this.add(this.panelPartieMethode);
		this.ajouterSeparateur();
		this.add(this.panelPartieParametre);
		this.ajouterSeparateur();
		this.add(this.panelPartieRetour);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.cmbVisibilite       .addActionListener(this);
		this.txtNomModifMethode  .addActionListener(this);
		this.txtNomModifParametre.addActionListener(this);
		this.txtTypeParametre    .addActionListener(this);

		this.cmbMethode         .addActionListener(this);
		this.btnAjouterMethode  .addActionListener(this);
		this.btnSupprimerMethode.addActionListener(this);
		this.btnAfficherMethode .addActionListener(this);
		this.btnAfficherTout    .addActionListener(this);
		this.txtAjoutNomMethode .addActionListener(this);

		this.cmbParametre         .addActionListener(this);
		this.btnAjouterParametre  .addActionListener(this);
		this.btnSupprimerParametre.addActionListener(this);
		this.btnAfficherParametre .addActionListener(this);
		this.txtAjoutNomParametre .addActionListener(this);

		this.cmbMethodeStereotype         .addActionListener(this);
		this.btnAjouterMethodeStereotype  .addActionListener(this);
		this.btnSupprimerMethodeStereotype.addActionListener(this);

		this.cmbMethodePredefini.addActionListener(this);
		this.btnAjouterPredefini.addActionListener(this);
		this.btnSupprimerPredefini.addActionListener(this);

		this.rbStatique.addActionListener(this);
		this.rbInstance.addActionListener(this);

		this.cmbTypeRetour.addActionListener(this);
	}

	/* Ligne horizontale entre deux parties du panel */
	private void ajouterSeparateur()
	{
		this.add(Box.createVerticalStrut(10));
		this.add(new JSeparator(SwingConstants.HORIZONTAL));
		this.add(Box.createVerticalStrut(10));
	}

	public void actionPerformed( ActionEvent e )
	{
		int numMethode   = this.cmbMethode.getSelectedIndex();
		int numParametre = this.cmbParametre.getSelectedIndex();

		if (e.getSource() == this.cmbVisibilite)
		{
			if (this.enRemplissage || this.indiceClasse == -1 || numMethode == -1) return;

			this.ctrl.setVisibiliteMethode(this.indiceClasse, numMethode, (String) this.cmbVisibilite.getSelectedItem());
		}
		else if (e.getSource() == this.btnAfficherMethode)
		{
			if (this.indiceClasse == -1 || numMethode == -1) return;

			boolean visible = this.ctrl.getEstVisibleMethode(this.indiceClasse, numMethode);
			this.ctrl.setEstVisibleMethode(!visible, this.indiceClasse, numMethode);
			this.btnAfficherMethode.setIcon(visible ? Icones.OEIL_BARRE : Icones.OEIL);
			this.actualiserIconeAfficherTout();
		}
		else if ( e.getSource() == this.btnAfficherTout )
		{
			if (this.indiceClasse == -1) return;
			this.ctrl.basculerMethodesClasse(this.indiceClasse);
			this.afficherMethode(numMethode);
		}
		else if (e.getSource() == this.btnAfficherParametre)
		{
			if (this.indiceClasse == -1 || numMethode == -1 || numParametre == -1) return;

			boolean visible = this.ctrl.getEstVisibleAttributMethode(this.indiceClasse, numMethode, numParametre);
			this.ctrl.setEstVisibleAttributMethode(!visible, this.indiceClasse, numMethode, numParametre);
			this.btnAfficherParametre.setIcon(visible ? Icones.OEIL_BARRE : Icones.OEIL);
		}
		else if (e.getSource() == this.txtNomModifMethode)
		{
			if (this.indiceClasse == -1 || numMethode == -1) return;

			String nom = this.txtNomModifMethode.getText();
			String erreur = this.ctrl.validerNomMethode(this.indiceClasse, numMethode, nom);
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				this.txtNomModifMethode.setText(this.ctrl.getNomMethode(this.indiceClasse, numMethode));
				return;
			}

			this.ctrl.setNomMethode(this.indiceClasse, numMethode, nom);
			this.setText(this.indiceClasse);
			this.cmbMethode.setSelectedIndex(numMethode);
		}
		else if (e.getSource() == this.txtNomModifParametre)
		{
			if (this.indiceClasse == -1 || numMethode == -1 || numParametre == -1) return;

			String nom = this.txtNomModifParametre.getText();
			String erreur = this.ctrl.validerNomParametreMethode(this.indiceClasse, numMethode, numParametre, nom);
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				this.txtNomModifParametre.setText(this.ctrl.getNomAttributMethode(this.indiceClasse, numMethode, numParametre));
				return;
			}

			this.ctrl.setNomAttributMethode(this.indiceClasse, numMethode, numParametre, nom);
			this.afficherMethode(numMethode);
			this.cmbParametre.setSelectedIndex(numParametre);
		}
		else if (e.getSource() == this.txtTypeParametre)
		{
			if (this.indiceClasse == -1 || numMethode == -1 || numParametre == -1) return;

			String type = this.txtTypeParametre.getText().trim();
			String erreur = this.ctrl.validerTypeParametreMethode(this.indiceClasse, numMethode, numParametre, type);
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				this.txtTypeParametre.setText(this.ctrl.getTypeAttributMethode(this.indiceClasse, numMethode, numParametre));
				return;
			}

			this.ctrl.setTypeAttributMethode(this.indiceClasse, numMethode, numParametre, type);
		}
		else if (e.getSource() == this.cmbMethode)
		{
			if (numMethode == -1) return;

			this.afficherAjoutParametre(false);
			this.afficherMethode(numMethode);
			this.ctrl.montrerMembre(1, numMethode);
		}
		else if (e.getSource() == this.btnAjouterMethode)
		{
			this.afficherAjoutMethode(this.txtAjoutNomMethode.getParent() == null);
		}
		else if (e.getSource() == this.btnSupprimerMethode)
		{
			if (this.indiceClasse == -1 || numMethode == -1) return;

			this.ctrl.supprimerMethode(this.indiceClasse, numMethode);
			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.txtAjoutNomMethode)
		{
			if (this.indiceClasse == -1) return;

			String nomMethode = this.txtAjoutNomMethode.getText();
			String erreur = this.ctrl.validerNomMethode(this.indiceClasse, -1, nomMethode);
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				return;
			}

			this.ctrl.ajouterMethode(this.indiceClasse, nomMethode);

			this.afficherAjoutMethode(false);

			if (this.indiceClasse != -1)
			{
				this.setText(this.indiceClasse);
				this.cmbMethode.setSelectedIndex(this.cmbMethode.getItemCount() - 1);
			}
		}
		else if (e.getSource() == this.cmbParametre)
		{
			if (numMethode == -1) return;

			this.afficherParametre(numMethode, numParametre);
		}
		else if (e.getSource() == this.btnAjouterParametre)
		{
			this.afficherAjoutParametre(this.txtAjoutNomParametre.getParent() == null);
		}
		else if (e.getSource() == this.btnSupprimerParametre)
		{
				if (this.indiceClasse == -1 || numMethode == -1 || numParametre == -1) return;

			String erreur = this.ctrl.validerSuppressionParametreMethode(this.indiceClasse, numMethode, numParametre);
			if (erreur != null) JOptionPane.showMessageDialog(this, erreur);
			else                this.ctrl.supprimerAttributMethode(this.indiceClasse, numMethode, numParametre);
			this.afficherMethode(numMethode);
		}
		else if (e.getSource() == this.txtAjoutNomParametre)
		{
			if (this.indiceClasse == -1 || numMethode == -1) return;

			String nomParametre = this.txtAjoutNomParametre.getText();
			String erreurNom = this.ctrl.validerNomParametreMethode(this.indiceClasse, numMethode, -1, nomParametre);
			if (erreurNom != null)
			{
				JOptionPane.showMessageDialog(this, erreurNom);
				return;
			}

			String erreur = this.ctrl.validerAjoutParametreMethode(this.indiceClasse, numMethode);
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				return;
			}

			this.ctrl.ajouterAttributMethode(this.indiceClasse, numMethode, nomParametre);

			this.afficherAjoutParametre(false);

			if (numMethode != -1)
			{
				this.afficherMethode(numMethode);
				this.cmbParametre.setSelectedIndex(this.cmbParametre.getItemCount() - 1);
			}
		}
		else if (e.getSource() == this.cmbTypeRetour)
		{
			if (this.enRemplissage || this.indiceClasse == -1 || numMethode == -1) return;

			Object type = this.cmbTypeRetour.getSelectedItem();
			if (type == null || type.toString().trim().isEmpty()) return;

			this.ctrl.setTypeRenvoiMethode(this.indiceClasse, numMethode, type.toString().trim());
		}
		else if ( e.getSource() == this.btnAjouterMethodeStereotype )
		{
			if (numMethode == -1) return;

			this.ajouterStereotype(numMethode);
		}
		else if ( e.getSource() == this.btnSupprimerMethodeStereotype )
		{
			if (this.indiceClasse == -1 || numMethode == -1) return;
			if (this.cmbMethodeStereotype.getSelectedIndex() == -1) return;

			this.ctrl.supprimerStereotypeMethode(this.indiceClasse, numMethode, this.cmbMethodeStereotype.getSelectedIndex());
			this.afficherStereotypes(numMethode);
		}
		else if ( e.getSource() == this.btnAjouterPredefini )
		{
			if (numMethode == -1) return;

			this.ajouterPredefini(numMethode);
		}
		else if ( e.getSource() == this.btnSupprimerPredefini )
		{
			if (this.indiceClasse == -1 || numMethode == -1) return;
			if (this.cmbMethodePredefini.getSelectedIndex() == -1) return;

			this.ctrl.supprimerPredefiniMethode(this.indiceClasse, numMethode, this.cmbMethodePredefini.getSelectedIndex());
			this.afficherPredefinis(numMethode);

		}
		else if ( e.getSource() == this.rbStatique )
		{
			if (this.indiceClasse == -1 || numMethode == -1 ) return;
			this.ctrl.setPorteeMethode(this.indiceClasse, numMethode, "classe");
		}
		else if ( e.getSource() == this.rbInstance )
		{
			if (this.indiceClasse == -1 || numMethode == -1 ) return;
			this.ctrl.setPorteeMethode(this.indiceClasse, numMethode, "instance");
		}
	}

	public void setText(int indiceClasseSelectionne)
	{
		this.afficherAjoutMethode(false);
		this.afficherAjoutParametre(false);
		this.indiceClasse = indiceClasseSelectionne;

		this.cmbMethode.removeAllItems();
		if (indiceClasseSelectionne < 0 || indiceClasseSelectionne >= this.ctrl.getNbClasses())
		{
			this.afficherMethode(-1);
			return;
		}

		for (String s : this.ctrl.getNomMethodes(indiceClasseSelectionne))
			this.cmbMethode.addItem(s);

		this.afficherMethode(this.cmbMethode.getSelectedIndex());
	}

	public void afficherMethode(int numMethode)
	{
		this.enRemplissage = true;

		if (numMethode == -1)
		{
			this.txtNomModifMethode.setText("");
			this.cmbTypeRetour.setSelectedItem("");
			this.cmbParametre.removeAllItems();
			this.btnAfficherMethode.setIcon(Icones.OEIL);
			this.afficherParametre(-1, -1);
			this.bGroupe.clearSelection();
		}
		else
		{
			this.cmbVisibilite     .setSelectedItem(this.ctrl.getVisibiliteMethode(this.indiceClasse, numMethode));
			this.txtNomModifMethode.setText(this.ctrl.getNomMethode(this.indiceClasse, numMethode));
			this.cmbTypeRetour     .setSelectedItem(this.ctrl.getTypeRenvoiMethode(this.indiceClasse, numMethode));
			this.btnAfficherMethode.setIcon(this.ctrl.getEstVisibleMethode(this.indiceClasse, numMethode) ? Icones.OEIL : Icones.OEIL_BARRE);

			this.cmbParametre.removeAllItems();
			for (String s : this.ctrl.getNomsAttributsMethode(this.indiceClasse, numMethode))
				this.cmbParametre.addItem(s);

			this.afficherParametre(numMethode, this.cmbParametre.getSelectedIndex());

			if (this.ctrl.getEstStatiqueMethode(this.indiceClasse, numMethode)) this.rbStatique.setSelected(true);
			else                                                                this.rbInstance.setSelected(true);
		}

		this.afficherStereotypes(numMethode);
		this.afficherPredefinis(numMethode);

		this.enRemplissage = false;
		this.actualiserIconeAfficherTout();
	}

	private void afficherAjoutMethode(boolean ajout)
	{
		this.txtAjoutNomMethode.setText("");
		this.panelModifMethode.remove(0);
		this.panelModifMethode.add(ajout ? this.txtAjoutNomMethode : this.cmbMethode, 0);
		this.btnSupprimerMethode.setEnabled(!ajout);
		this.panelModifMethode.revalidate();
		this.panelModifMethode.repaint();
	}

	private void afficherAjoutParametre(boolean ajout)
	{
		this.txtAjoutNomParametre.setText("");
		this.panelModifParametre.remove(0);
		this.panelModifParametre.add(ajout ? this.txtAjoutNomParametre : this.cmbParametre, 0);
		this.btnSupprimerParametre.setEnabled(!ajout);
		this.panelModifParametre.revalidate();
		this.panelModifParametre.repaint();
	}

	private void afficherStereotypes(int numMethode)
	{
		this.cmbMethodeStereotype.removeAllItems();

		if (this.indiceClasse == -1 || numMethode == -1) return;

		for (String s : this.ctrl.getStereotypesMethode(this.indiceClasse, numMethode))
			this.cmbMethodeStereotype.addItem(s);
	}

	private void ajouterStereotype(int numMethode)
	{
		if (this.indiceClasse < 0 || this.indiceClasse >= this.ctrl.getNbClasses())
		{
			JOptionPane.showMessageDialog(this, "Sélectionne d’abord une classe.");
			return;
		}

		String stereotype = JOptionPane.showInputDialog(this, "Nom du stéréotype :");

		if (stereotype == null || stereotype.trim().isEmpty()) return;

		this.ctrl.ajouterStereotypeMethode(this.indiceClasse, numMethode, stereotype.trim());
		this.afficherStereotypes(numMethode);
	}

	private void afficherPredefinis(int numMethode)
	{
		this.cmbMethodePredefini.removeAllItems();

		if (this.indiceClasse == -1 || numMethode == -1) return;

		for (String s : this.ctrl.getPredefinisMethode(this.indiceClasse, numMethode))
			this.cmbMethodePredefini.addItem(s);
	}

	private void ajouterPredefini(int numMethode)
	{
		if (this.indiceClasse < 0 || this.indiceClasse >= this.ctrl.getNbClasses())
		{
			JOptionPane.showMessageDialog(this, "Sélectionne d’abord une classe.");
			return;
		}

		String predefini = JOptionPane.showInputDialog(this, "Nom du prédéfini :");

		if (predefini == null || predefini.trim().isEmpty()) return;

		this.ctrl.ajouterPredefiniMethode(this.indiceClasse, numMethode, predefini.trim());
		this.afficherPredefinis(numMethode);
	}


	public void afficherParametre(int numMethode, int numParametre)
	{
		if (numMethode == -1 || numParametre == -1)
		{
			this.txtNomModifParametre.setText("");
			this.txtTypeParametre.setText("");
			this.btnAfficherParametre.setIcon(Icones.OEIL);
		}
		else
		{
			this.txtNomModifParametre.setText(this.ctrl.getNomAttributMethode(this.indiceClasse, numMethode, numParametre));
			this.txtTypeParametre    .setText(this.ctrl.getTypeAttributMethode(this.indiceClasse, numMethode, numParametre));
			this.btnAfficherParametre.setIcon(this.ctrl.getEstVisibleAttributMethode(this.indiceClasse, numMethode, numParametre) ? Icones.OEIL : Icones.OEIL_BARRE);
		}
	}

	public void selectionner(int num)
	{
		if (num < this.cmbMethode.getItemCount())
			this.cmbMethode.setSelectedIndex(num);
	}

	private void actualiserIconeAfficherTout()
	{
		int nbMethodes = this.indiceClasse >= 0 && this.indiceClasse < this.ctrl.getNbClasses()
			? this.ctrl.getNbMethodesClasse(this.indiceClasse)
			: 0;

		boolean auMoinsUneVisible = false;
		for (int i = 0; i < nbMethodes && !auMoinsUneVisible; i++)
			auMoinsUneVisible = this.ctrl.getEstVisibleMethode(this.indiceClasse, i);

		this.btnAfficherTout.setIcon(auMoinsUneVisible ? Icones.OEIL_DOUBLE : Icones.OEIL_DOUBLE_BARRE);
	}
}
