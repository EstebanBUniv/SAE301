package source.ihm.panel.edition;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelClasse extends JPanel implements ActionListener
{
	private JTextField txtNomClasse;
	private JTextField txtNouveauNomClasse;
	private JButton btnAjouterClasse;
	private JButton btnSupprimerClasse;
	private JPanel panelGestionClasse;
	private JTextField txtClasseHeritee;

	private JComboBox<String> cmbNomClasseInterface;
	private JButton btnAjouterClasseInterface;
	private JButton btnSupprimerClasseInterface;

	private JComboBox<String> cmbNomClasseMultiplicite;
	private JButton btnAjouterClasseMultiplicite;
	private JButton btnSupprimerClasseMultiplicite;

	private JComboBox<String> cmbNomClasseStereotype;
	private JButton btnAjouterStereotype;
	private JButton btnSupprimerStereotype;
	
	private JComboBox<String> cmbClassePredefini;
	private JButton btnAjouterPredefini;
	private JButton btnSupprimerPredefini;

	private JPanel panelInterface;
	private JPanel panelMultiplicite;
	private JPanel panelChamps;
	private JPanel panelStereotype;
	private JPanel panelPredefini;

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
		this.panelInterface    = new JPanel();
		this.panelMultiplicite = new JPanel();
		this.panelStereotype   = new JPanel();
		this.panelPredefini = new JPanel();

		this.txtNomClasse     = new JTextField(10);
		this.txtNouveauNomClasse = new JTextField(10);
		this.btnAjouterClasse = new JButton("+");
		this.btnSupprimerClasse = new JButton("-");
		this.btnSupprimerClasse.setEnabled(false);
		this.txtClasseHeritee = new JTextField();

		this.cmbNomClasseMultiplicite       = new JComboBox<String>();
		this.btnAjouterClasseMultiplicite   = new JButton("+");
		this.btnSupprimerClasseMultiplicite = new JButton("-");

		this.cmbNomClasseInterface       = new JComboBox<String>();
		this.btnAjouterClasseInterface   = new JButton("+");
		this.btnSupprimerClasseInterface = new JButton("-");

		this.cmbNomClasseStereotype = new JComboBox<String>();
		this.btnAjouterStereotype   = new JButton("+");
		this.btnSupprimerStereotype = new JButton("-");
		
		this.cmbClassePredefini = new JComboBox<String>();
		this.btnAjouterPredefini = new JButton("+");
		this.btnSupprimerPredefini = new JButton("-");


		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelGestionClasse.add(new JLabel("Classe :"));
		this.panelGestionClasse.add(this.txtNomClasse);
		this.panelGestionClasse.add(this.btnAjouterClasse);
		this.panelGestionClasse.add(this.btnSupprimerClasse);

		this.panelInterface.add(this.cmbNomClasseInterface);
		this.panelInterface.add(this.btnAjouterClasseInterface);
		this.panelInterface.add(this.btnSupprimerClasseInterface);

		this.panelMultiplicite.add(this.cmbNomClasseMultiplicite);
		this.panelMultiplicite.add(this.btnAjouterClasseMultiplicite);
		this.panelMultiplicite.add(this.btnSupprimerClasseMultiplicite);

		this.panelStereotype.add(this.cmbNomClasseStereotype);
		this.panelStereotype.add(this.btnAjouterStereotype);
		this.panelStereotype.add(this.btnSupprimerStereotype);
		
		this.panelPredefini.add(this.cmbClassePredefini);
		this.panelPredefini.add(this.btnAjouterPredefini);
		this.panelPredefini.add(this.btnSupprimerPredefini);

		this.panelChamps.add(new JLabel("Classe héritée :"));
		this.panelChamps.add(this.txtClasseHeritee);
		this.panelChamps.add(new JLabel("Interfaces implémentées :"));
		this.panelChamps.add(this.panelInterface);
		this.panelChamps.add(new JLabel("Multiplicité :"));
		this.panelChamps.add(this.panelMultiplicite);
		this.panelChamps.add( new JLabel("Stéréotype :"));
		this.panelChamps.add( this.panelStereotype );
		this.panelChamps.add( new JLabel("Predefini :"));
		this.panelChamps.add( this.panelPredefini);

		this.panelChamps.setVisible(false);
		this.add(this.panelGestionClasse, BorderLayout.NORTH);
		this.add(this.panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.txtNomClasse    .addActionListener(this);
		this.txtNouveauNomClasse.addActionListener(this);
		this.txtClasseHeritee.addActionListener(this);
		this.btnAjouterClasse.addActionListener(this);
		this.btnSupprimerClasse.addActionListener(this);

		this.cmbNomClasseInterface      .addActionListener(this);
		this.btnAjouterClasseInterface  .addActionListener(this);
		this.btnSupprimerClasseInterface.addActionListener(this);

		this.cmbNomClasseMultiplicite      .addActionListener(this);
		this.btnAjouterClasseMultiplicite  .addActionListener(this);
		this.btnSupprimerClasseMultiplicite.addActionListener(this);
		
		this.cmbNomClasseStereotype.addActionListener(this);
		this.btnAjouterStereotype  .addActionListener(this);
		this.btnSupprimerStereotype.addActionListener(this);
		
		this.cmbClassePredefini.addActionListener(this);
		this.btnAjouterPredefini.addActionListener(this);
		this.btnSupprimerPredefini.addActionListener(this);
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
			this.panelGestionClasse.add(new JLabel("Nouvelle classe :"));
			this.panelGestionClasse.add(this.txtNouveauNomClasse);
			this.panelGestionClasse.add(this.btnAjouterClasse);
			this.panelGestionClasse.add(this.btnSupprimerClasse);
			this.btnAjouterClasse.setText("Annuler");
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

			this.ctrl.setClasseHeritee(this.indiceClasse, nomMere);

			if (!nomMere.equals(this.ctrl.getNomClasseHeritee(this.indiceClasse)))
				JOptionPane.showMessageDialog(this, "Impossible d'hériter de " + nomMere + " (classe introuvable ou héritage circulaire).");

			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.cmbNomClasseMultiplicite)
		{
			
		}
		else if (e.getSource() == this.btnSupprimerClasseMultiplicite)
		{
			String nom = (String) this.cmbNomClasseMultiplicite.getSelectedItem();
			if (this.indiceClasse == -1 || nom == null) return;

			this.ctrl.supprimerRelation(this.indiceClasse, nom);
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
		else if ( e.getSource() == this.cmbNomClasseStereotype )
		{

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
	}

	private void afficherGestionNomClasse()
	{
		this.panelGestionClasse.removeAll();
		this.panelGestionClasse.add(new JLabel("Classe :"));
		this.panelGestionClasse.add(this.txtNomClasse);
		this.panelGestionClasse.add(this.btnAjouterClasse);
		this.panelGestionClasse.add(this.btnSupprimerClasse);
		this.btnAjouterClasse.setText("+");
		this.panelGestionClasse.revalidate();
		this.panelGestionClasse.repaint();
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
		this.indiceClasse = indiceClasseSelectionne;
		if (indiceClasseSelectionne < 0 || indiceClasseSelectionne >= this.ctrl.getNbClasses())
		{
			this.panelChamps.setVisible(false);
			this.btnSupprimerClasse.setEnabled(false);
			this.txtNomClasse.setText("");
			this.txtClasseHeritee.setText("");
			return;
		}

		this.panelChamps.setVisible(true);
		this.btnSupprimerClasse.setEnabled(true);
		this.txtNomClasse.setText(this.ctrl.getNomClasse(indiceClasseSelectionne));

		String mere = this.ctrl.getNomClasseHeritee(indiceClasseSelectionne);
		this.txtClasseHeritee.setText(mere == null ? "" : mere);

		this.cmbNomClasseInterface.removeAllItems();
		for (String s : this.ctrl.getNomInterface(indiceClasseSelectionne))
			this.cmbNomClasseInterface.addItem(s);

		this.cmbNomClasseMultiplicite.removeAllItems();
		for (String s : this.ctrl.getNomMultiplicite(indiceClasseSelectionne))
			this.cmbNomClasseMultiplicite.addItem(s);
	}
	
	public void selectionnerRelation(String nomAutreClasse)
	{
		this.cmbNomClasseInterface.setSelectedItem(nomAutreClasse);
		this.cmbNomClasseMultiplicite.setSelectedItem(nomAutreClasse);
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
