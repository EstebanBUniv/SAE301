package source.ihm.panel.edition;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelRelation extends JPanel implements ActionListener
{
	private JPanel panelChamps;
	private JPanel panelTypeLien;
	private JPanel ligneTypeLien;
	private JPanel ligneClasseHeritee;
	private JPanel ligneInterfaces;
	private JPanel ligneAssociations;
	private JPanel ligneMultiplicites;
	private JPanel ligneRoles;
	private JPanel ligneClasseAssociation;
	private JLabel lblLiens;
	private JTextField txtTypeLien;
	private JComboBox<String> cmbTypeLien;

	private JTextField txtClasseHeritee;

	private JComboBox<String> cmbNomClasseInterface;
	private JButton btnAjouterClasseInterface;
	private JButton btnSupprimerClasseInterface;

	private JComboBox<String> cmbNomClasseMultiplicite;
	private JButton btnAjouterClasseMultiplicite;
	private JButton btnSupprimerClasseMultiplicite;

	private JPanel panelInterface;
	private JPanel panelMultiplicite;
	private JPanel panelInfoMulti;

	private JTextField txtMultiMere;
	private JTextField txtMultiFille;
	private JButton    btnChangerSens;

	private JTextField txtRoleMere;
	private JTextField txtRoleFille;
	private JTextField txtClasseAsso;
	private JPanel     panelRoles;

	private int indiceClasse = -1;
	private int numRelation  = -1;
	private int relationSelectionneeSeule = -1;
	private boolean enRemplissage;

	private Controleur ctrl;

	public PanelRelation(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout(0, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelChamps = new JPanel();
		this.panelChamps.setLayout(new BoxLayout(this.panelChamps, BoxLayout.Y_AXIS));
		this.panelTypeLien = new JPanel(new CardLayout());
		this.txtTypeLien = new JTextField(12);
		this.cmbTypeLien = new JComboBox<String>();
		this.panelTypeLien.add(this.txtTypeLien, "texte");
		this.panelTypeLien.add(this.cmbTypeLien, "liste");

		this.panelInterface    = new JPanel();
		this.panelMultiplicite = new JPanel();
		this.panelInfoMulti    = new JPanel();
		this.panelRoles        = new JPanel();

		this.txtClasseHeritee = new JTextField();

		this.cmbNomClasseMultiplicite       = new JComboBox<String>();
		this.btnAjouterClasseMultiplicite   = new JButton("+");
		this.btnSupprimerClasseMultiplicite = new JButton("-");

		this.cmbNomClasseInterface       = new JComboBox<String>();
		this.btnAjouterClasseInterface   = new JButton("+");
		this.btnSupprimerClasseInterface = new JButton("-");

		this.txtMultiMere   = new JTextField(6);
		this.txtMultiFille  = new JTextField(6);
		this.btnChangerSens = new JButton("<->");

		this.txtRoleMere   = new JTextField(6);
		this.txtRoleFille  = new JTextField(6);
		this.txtClasseAsso = new JTextField();

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelInterface.add(this.cmbNomClasseInterface);
		this.panelInterface.add(this.btnAjouterClasseInterface);
		this.panelInterface.add(this.btnSupprimerClasseInterface);

		this.panelMultiplicite.add(this.cmbNomClasseMultiplicite);
		this.panelMultiplicite.add(this.btnAjouterClasseMultiplicite);
		this.panelMultiplicite.add(this.btnSupprimerClasseMultiplicite);

		this.panelInfoMulti.add(this.txtMultiMere);
		this.panelInfoMulti.add(this.btnChangerSens);
		this.panelInfoMulti.add(this.txtMultiFille);

		this.panelRoles.add(this.txtRoleMere);
		this.panelRoles.add(this.txtRoleFille);

		this.ligneTypeLien         = this.ajouterChamp("Type de lien :", this.panelTypeLien);
		this.ligneClasseHeritee    = this.ajouterChamp("Classe héritée :", this.txtClasseHeritee);
		this.ligneInterfaces       = this.ajouterChamp("Interfaces implémentées :", this.panelInterface);
		this.lblLiens = new JLabel("Liens :");
		this.ligneAssociations     = this.ajouterChamp(this.lblLiens, this.panelMultiplicite);
		this.ligneMultiplicites    = this.ajouterChamp("Multiplicités / sens :", this.panelInfoMulti);
		this.ligneRoles            = this.ajouterChamp("Rôles :", this.panelRoles);
		this.ligneClasseAssociation = this.ajouterChamp("Classe-association :", this.txtClasseAsso);

		this.panelChamps.setVisible(false);
		this.add(this.panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.txtClasseHeritee.addActionListener(this);
		this.txtTypeLien.addActionListener(this);
		this.cmbTypeLien.addActionListener(this);

		this.cmbNomClasseInterface      .addActionListener(this);
		this.btnAjouterClasseInterface  .addActionListener(this);
		this.btnSupprimerClasseInterface.addActionListener(this);

		this.cmbNomClasseMultiplicite      .addActionListener(this);
		this.btnAjouterClasseMultiplicite  .addActionListener(this);
		this.btnSupprimerClasseMultiplicite.addActionListener(this);

		this.txtMultiMere  .addActionListener(this);
		this.txtMultiFille .addActionListener(this);
		this.btnChangerSens.addActionListener(this);

		this.txtRoleMere  .addActionListener(this);
		this.txtRoleFille .addActionListener(this);
		this.txtClasseAsso.addActionListener(this);
	}

	public void actionPerformed( ActionEvent e )
	{
		if ((e.getSource() == this.txtTypeLien || e.getSource() == this.cmbTypeLien)
		 && this.numRelation != -1 && !this.enRemplissage)
		{
			String type = e.getSource() == this.cmbTypeLien
				? (String) this.cmbTypeLien.getSelectedItem()
				: this.txtTypeLien.getText().trim();
			String erreur = this.ctrl.setTypeRel(this.numRelation, type);
			if (erreur != null) JOptionPane.showMessageDialog(this, erreur);
			if (this.relationSelectionneeSeule == -1) this.setText(this.indiceClasse);
			else                                      this.afficherRelation();
		}
		else if (e.getSource() == this.txtClasseHeritee)
		{
			if (this.indiceClasse == -1) return;

			String nomMere = this.txtClasseHeritee.getText().trim();
			if (nomMere.isEmpty())
			{
				this.ctrl.supprimerHeritage(this.indiceClasse);
				this.setText(this.indiceClasse);
				return;
			}
			String erreur = this.ctrl.setClasseHeritee(this.indiceClasse, nomMere);
			if (erreur != null) JOptionPane.showMessageDialog(this, erreur);
			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.cmbNomClasseMultiplicite)
		{
			if (this.indiceClasse == -1) return;

			int indice = this.cmbNomClasseMultiplicite.getSelectedIndex();
			this.numRelation = indice == -1 ? -1
				: this.relationSelectionneeSeule != -1 ? this.relationSelectionneeSeule
				: this.ctrl.getNumRelationsClasse(this.indiceClasse).get(indice);
			this.afficherRelation();
		}
		else if (e.getSource() == this.btnSupprimerClasseMultiplicite)
		{
			if (this.numRelation == -1) return;

			this.ctrl.supprimerRelation(this.numRelation);
			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.btnSupprimerClasseInterface)
		{
			String nom = (String) this.cmbNomClasseInterface.getSelectedItem();
			if (this.indiceClasse == -1 || nom == null) return;

			this.ctrl.supprimerRelation(this.indiceClasse, nom);
			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.btnAjouterClasseMultiplicite)
		{
			this.demanderRelation("multiplicite");
		}
		else if (e.getSource() == this.btnAjouterClasseInterface)
		{
			this.demanderRelation("interface");
		}
		else if (e.getSource() == this.txtMultiMere && this.numRelation != -1)
		{
			if (!this.ctrl.multipliciteValide(this.txtMultiMere.getText()))
				JOptionPane.showMessageDialog(this, "Multiplicité invalide (exemples : 1, 0..1, *, 1..*).");
			else
				this.ctrl.setMultipliciteMereRelation(this.numRelation, this.txtMultiMere.getText());

			this.afficherRelation();
		}
		else if (e.getSource() == this.txtMultiFille && this.numRelation != -1)
		{
			if (!this.ctrl.multipliciteValide(this.txtMultiFille.getText()))
				JOptionPane.showMessageDialog(this, "Multiplicité invalide (exemples : 1, 0..1, *, 1..*).");
			else
				this.ctrl.setMultipliciteFilleRelation(this.numRelation, this.txtMultiFille.getText());

			this.afficherRelation();
		}
		else if (e.getSource() == this.btnChangerSens && this.numRelation != -1)
		{
			this.ctrl.changerSensRelation(this.numRelation);
			this.afficherRelation();
		}
		else if (e.getSource() == this.txtRoleMere && this.numRelation != -1)
		{
			this.ctrl.setRoleMereRelation(this.numRelation, this.txtRoleMere.getText());
		}
		else if (e.getSource() == this.txtRoleFille && this.numRelation != -1)
		{
			this.ctrl.setRoleFilleRelation(this.numRelation, this.txtRoleFille.getText());
		}
		else if (e.getSource() == this.txtClasseAsso && this.numRelation != -1)
		{
			String erreur = this.ctrl.setClasseAssociationRelation(this.numRelation, this.txtClasseAsso.getText());
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				this.afficherRelation();
			}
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

		Object[] noms = this.ctrl.getNomsClasses(implementation.equals("interface")).toArray();
		if (noms.length == 0)
		{
			JOptionPane.showMessageDialog(this, "Aucune interface dans le diagramme.");
			return;
		}

		String nom = (String) JOptionPane.showInputDialog(this,
			implementation.equals("interface") ? "Interface à implémenter :" : "Classe à relier :",
			"Nouveau lien", JOptionPane.QUESTION_MESSAGE, null, noms, noms[0]);

		if (nom == null || nom.trim().isEmpty()) return;

		String multMere = "1", multFille = "1";
		if (!implementation.equals("interface"))
		{
			multMere  = JOptionPane.showInputDialog(this, "Multiplicité côté " + this.ctrl.getNomClasse(indice) + " :", "1");
			if (multMere == null) return;

			multFille = JOptionPane.showInputDialog(this, "Multiplicité côté " + nom.trim() + " :", "1");
			if (multFille == null) return;
		}

		String erreur = this.ctrl.ajouterRelation(indice, nom.trim(), implementation, multMere, multFille);
		if (erreur != null)
		{
			JOptionPane.showMessageDialog(this, erreur);
			return;
		}

		this.setText(indice);
		this.cmbNomClasseMultiplicite.setSelectedIndex(this.cmbNomClasseMultiplicite.getItemCount() - 1);
	}

	public void setText(int indiceClasseSelectionne)
	{
		this.relationSelectionneeSeule = -1;
		this.indiceClasse = indiceClasseSelectionne;
		if (indiceClasseSelectionne < 0 || indiceClasseSelectionne >= this.ctrl.getNbClasses())
		{
			this.panelChamps.setVisible(false);
			this.txtClasseHeritee.setText("");
			this.numRelation = -1;
			this.afficherRelation();
			return;
		}

		this.panelChamps.setVisible(true);
		this.lblLiens.setText(this.ctrl.getNumRelationsClasse(indiceClasseSelectionne).size() == 1
			? "Lien :" : "Liens :");

		String mere = this.ctrl.getNomClasseHeritee(indiceClasseSelectionne);
		this.txtClasseHeritee.setText(mere == null ? "" : mere);

		this.cmbNomClasseInterface.removeAllItems();
		for (String s : this.ctrl.getNomInterface(indiceClasseSelectionne))
			this.cmbNomClasseInterface.addItem(s);

		String ancienne = (String) this.cmbNomClasseMultiplicite.getSelectedItem();

		this.cmbNomClasseMultiplicite.removeAllItems();
		for (String nom : this.ctrl.getNomMultiplicite(indiceClasseSelectionne))
			this.cmbNomClasseMultiplicite.addItem(nom);

		if (ancienne != null) this.cmbNomClasseMultiplicite.setSelectedItem(ancienne);
	}

	public void selectionnerRelation(int numRel)
	{
		this.relationSelectionneeSeule = numRel;
		this.numRelation = numRel;
		int indiceLien = this.ctrl.getNumRelationsClasse(this.indiceClasse).indexOf(numRel);
		String nomLien = this.ctrl.getNomMultiplicite(this.indiceClasse).get(indiceLien);
		this.enRemplissage = true;
		this.cmbNomClasseMultiplicite.removeAllItems();
		this.cmbNomClasseMultiplicite.addItem(nomLien);
		this.cmbNomClasseMultiplicite.setSelectedIndex(0);
		this.lblLiens.setText("Lien :");
		this.enRemplissage = false;
		this.afficherRelation();
	}

	private void afficherRelation()
	{
		boolean ok    = this.numRelation != -1;
		this.enRemplissage = true;
		String type = ok ? this.ctrl.getTypeRel(this.numRelation) : "";
		/* Lignes cachées seulement si on a cliqué sur le lien, pas sur la classe */
		boolean implementation = this.relationSelectionneeSeule != -1 && "implementation".equals(type);
		boolean association = ok && "association".equals(type);
		this.ligneTypeLien.setVisible(ok);
		this.ligneClasseHeritee.setVisible(this.relationSelectionneeSeule == -1);
		this.ligneInterfaces.setVisible(this.relationSelectionneeSeule == -1);
		this.btnAjouterClasseMultiplicite.setVisible(this.relationSelectionneeSeule == -1);
		this.ligneAssociations.setVisible(!implementation);
		this.ligneMultiplicites.setVisible(!implementation);
		this.ligneRoles.setVisible(!implementation);
		this.ligneClasseAssociation.setVisible(!implementation);

		String[] typesPossibles = ok ? this.ctrl.getTypesLien(this.numRelation) : new String[0];
		boolean changementPossible = false;
		for (String typePossible : typesPossibles)
			if (!typePossible.equals(type)) changementPossible = true;

		CardLayout dispositionType = (CardLayout) this.panelTypeLien.getLayout();
		if (changementPossible)
		{
			this.cmbTypeLien.removeAllItems();
			for (String typePossible : typesPossibles)
				this.cmbTypeLien.addItem(typePossible);
			this.cmbTypeLien.setSelectedItem(type);
			dispositionType.show(this.panelTypeLien, "liste");
		}
		else
		{
			this.txtTypeLien.setText(type);
			dispositionType.show(this.panelTypeLien, "texte");
		}

		String aide = typesPossibles.length == 0
			? "Saisis un type de lien."
			: "Types possibles : " + String.join(", ", typesPossibles);
		this.txtTypeLien.setToolTipText(aide);
		this.cmbTypeLien.setToolTipText(aide);
		this.enRemplissage = false;

		String  mere  = ok ? this.ctrl.getMultipliciteMereRelation (this.numRelation) : null;
		String  fille = ok ? this.ctrl.getMultipliciteFilleRelation(this.numRelation) : null;
		String  sens  = ok ? this.ctrl.getSensRelation             (this.numRelation) : "bidirectionnel";

		this.txtMultiMere  .setText(mere  == null ? "" : mere );
		this.txtMultiFille .setText(fille == null ? "" : fille);
		this.btnChangerSens.setText("versMere".equals(sens) ? "<-" : "versFille".equals(sens) ? "->" : "<->");

		String roleMere  = ok ? this.ctrl.getRoleMereRelation            (this.numRelation) : null;
		String roleFille = ok ? this.ctrl.getRoleFilleRelation           (this.numRelation) : null;
		String asso      = ok ? this.ctrl.getNomClasseAssociationRelation(this.numRelation) : null;

		this.txtRoleMere  .setText(roleMere  == null ? "" : roleMere );
		this.txtRoleFille .setText(roleFille == null ? "" : roleFille);
		this.txtClasseAsso.setText(asso      == null ? "" : asso     );

		this.txtMultiMere  .setEnabled(association);
		this.txtMultiFille .setEnabled(association);
		this.btnChangerSens.setEnabled(association);
		this.txtRoleMere   .setEnabled(association);
		this.txtRoleFille  .setEnabled(association);
		this.txtClasseAsso .setEnabled(association);
	}

	private JPanel ajouterChamp(String libelle, JComponent composant)
	{
		return this.ajouterChamp(new JLabel(libelle), composant);
	}

	private JPanel ajouterChamp(JLabel libelle, JComponent composant)
	{
		JPanel ligne = new JPanel(new GridLayout(1, 2, 5, 5));
		ligne.add(libelle);
		ligne.add(composant);
		this.panelChamps.add(ligne);
		return ligne;
	}
}
