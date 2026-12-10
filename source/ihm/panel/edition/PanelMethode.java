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

	private JPanel panelMethodeStereotype;
	private JPanel panelModifMethode;
	private JPanel panelModifParametre;

	private String[] visibilites = {"public", "protected", "private", "package"};
	private String[] types       = {"void", "int", "double", "boolean", "char", "String"};

	private Controleur ctrl;

	private int indiceClasse;
	private int indiceMethode;

	public PanelMethode(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.indiceClasse = -1;
		this.setLayout(new GridLayout(0, 2, 20, 20));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelModifMethode   = new JPanel();
		this.panelModifParametre = new JPanel();
		this.panelMethodeStereotype = new JPanel();

		this.cmbVisibilite        = new JComboBox<String>(this.visibilites);
		this.txtNomModifMethode   = new JTextField();
		this.txtNomModifParametre = new JTextField();
		this.txtTypeParametre     = new JTextField();

		this.cmbMethode          = new JComboBox<String>();
		this.btnAjouterMethode   = new JButton("+");
		this.btnSupprimerMethode = new JButton("-");
		this.btnAfficherMethode  = new JButton("o");
		this.btnAfficherTout     = new JButton("T");
		this.txtAjoutNomMethode  = new JTextField(10);

		this.cmbParametre          = new JComboBox<String>();
		this.btnAjouterParametre   = new JButton("+");
		this.btnSupprimerParametre = new JButton("-");
		this.btnAfficherParametre  = new JButton("o");
		this.txtAjoutNomParametre  = new JTextField(10);

		this.cmbMethodeStereotype          = new JComboBox<String>();
		this.btnAjouterMethodeStereotype   = new JButton ("+");
		this.btnSupprimerMethodeStereotype = new JButton("-");

		this.cmbTypeRetour = new JComboBox<String>(this.types);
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

		this.add( new JLabel("Méthodes :"));
		this.add( this.panelModifMethode );
		this.add( new JLabel("Visibilité :"));
		this.add( this.cmbVisibilite );
		this.add( new JLabel("Nom :"));
		this.add( this.txtNomModifMethode );
		this.add( new JLabel("Paramètres :"));
		this.add( this.panelModifParametre );
		this.add( new JLabel("Nom :"));
		this.add( this.txtNomModifParametre );
		this.add( new JLabel("Type :"));
		this.add( this.txtTypeParametre );
		this.add( new JLabel("Type de retour :"));
		this.add( this.cmbTypeRetour );
		this.add(new JLabel("Stéréotype :"));
		this.add( this.panelMethodeStereotype );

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

		this.cmbTypeRetour.addActionListener(this);
	}

	public void actionPerformed( ActionEvent e )
	{
		int numMethode   = this.cmbMethode.getSelectedIndex();
		int numParametre = this.cmbParametre.getSelectedIndex();

		if (e.getSource() == this.cmbVisibilite)
		{

		}
		else if (e.getSource() == this.btnAfficherMethode)
		{
			if (this.indiceClasse == -1 || numMethode == -1) return;

			boolean visible = this.ctrl.getEstVisibleMethode(this.indiceClasse, numMethode);
			this.ctrl.setEstVisibleMethode(!visible, this.indiceClasse, numMethode);
			this.btnAfficherMethode.setText(visible ? "-" : "o");
		}
		else if ( e.getSource() == this.btnAfficherTout )
		{
			boolean mettreToutATrue = false;
			for ( int i = 0; i < this.ctrl.getNbMethodesClasse(this.indiceClasse); i++)
			{
				if ( !this.ctrl.getEstVisibleMethode(this.indiceClasse, i ) )
				{
					mettreToutATrue = true;
					break;
				}
				this.ctrl.setEstVisibleMethode(false, this.indiceClasse, i);
			}
			
			if ( mettreToutATrue )
			{
				for ( int i = 0; i < this.ctrl.getNbMethodesClasse(this.indiceClasse); i++)
				{
					this.ctrl.setEstVisibleMethode(true, this.indiceClasse, i);
				}
			}
		}
		else if (e.getSource() == this.btnAfficherParametre)
		{
			if (this.indiceClasse == -1 || numMethode == -1 || numParametre == -1) return;

			boolean visible = this.ctrl.getEstVisibleAttributMethode(this.indiceClasse, numMethode, numParametre);
			this.ctrl.setEstVisibleAttributMethode(!visible, this.indiceClasse, numMethode, numParametre);
			this.btnAfficherParametre.setText(visible ? "-" : "o");
		}
		else if (e.getSource() == this.txtNomModifMethode)
		{
			if (this.indiceClasse == -1 || numMethode == -1) return;
			
			this.ctrl.setNomMethode(this.indiceClasse, numMethode, this.txtNomModifMethode.getText());
			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.txtNomModifParametre)
		{
			if (this.indiceClasse == -1 || numMethode == -1 || numParametre == -1) return;
			
			this.ctrl.setNomAttributMethode(this.indiceClasse, numMethode, numParametre, this.txtNomModifParametre.getText());
			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.txtTypeParametre)
		{
			if (this.indiceClasse == -1 || numMethode == -1 || numParametre == -1) return;
			
			this.ctrl.setTypeAttributMethode(this.indiceClasse, numMethode, numParametre, this.txtTypeParametre.getText());
		}
		else if (e.getSource() == this.cmbMethode)
		{
			if (numMethode == -1) return;

			this.afficherMethode(numMethode);
		}
		else if (e.getSource() == this.btnAjouterMethode)
		{
			this.panelModifMethode.removeAll();
			this.panelModifMethode.add(this.txtAjoutNomMethode);
			this.panelModifMethode.add(this.btnAjouterMethode);
			this.panelModifMethode.add(this.btnSupprimerMethode);
			this.panelModifMethode.add(this.btnAfficherMethode);
			this.panelModifMethode.revalidate();
			this.panelModifMethode.repaint();
		}
		else if (e.getSource() == this.btnSupprimerMethode)
		{
			System.out.println("Bouton 'Supprimer' cliqué");
		}
		else if (e.getSource() == this.txtAjoutNomMethode)
		{
			String nomMethode = this.txtAjoutNomMethode.getText();

			this.txtAjoutNomMethode.setText("");
			this.panelModifMethode.removeAll();
			this.panelModifMethode.add(this.cmbMethode);
			this.panelModifMethode.add(this.btnAjouterMethode);
			this.panelModifMethode.add(this.btnSupprimerMethode);
			this.panelModifMethode.add(this.btnAfficherMethode);
			this.panelModifMethode.revalidate();
			this.panelModifMethode.repaint();
		}
		else if (e.getSource() == this.cmbParametre)
		{
			if (numMethode == -1) return;

			this.afficherParametre(numMethode, numParametre);
		}
		else if (e.getSource() == this.btnAjouterParametre)
		{
			this.panelModifParametre.removeAll();
			this.panelModifParametre.add(this.txtAjoutNomParametre);
			this.panelModifParametre.add(this.btnAjouterParametre);
			this.panelModifParametre.add(this.btnSupprimerParametre);
			this.panelModifParametre.add(this.btnAfficherParametre);
			this.panelModifParametre.revalidate();
			this.panelModifParametre.repaint();
		}
		else if (e.getSource() == this.btnSupprimerParametre)
		{

		}
		else if (e.getSource() == this.txtAjoutNomParametre)
		{
			String nomParametre = this.txtAjoutNomParametre.getText();

			this.txtAjoutNomParametre.setText("");
			this.panelModifParametre.removeAll();
			this.panelModifParametre.add(this.cmbParametre);
			this.panelModifParametre.add(this.btnAjouterParametre);
			this.panelModifParametre.add(this.btnSupprimerParametre);
			this.panelModifParametre.add(this.btnAfficherParametre);
			this.panelModifParametre.revalidate();
			this.panelModifParametre.repaint();
		}
		else if (e.getSource() == this.cmbTypeRetour)
		{

		}
		else if ( e.getSource() == this.cmbMethodeStereotype )
		{
			
		}
		else if ( e.getSource() == this.btnAjouterMethodeStereotype )
		{
			this.ajouterStereotype(numMethode);
		}
		else if ( e.getSource() ==this.btnSupprimerMethodeStereotype )
		{
			if (this.cmbMethodeStereotype.getSelectedIndex() == -1) return;
			this.ctrl.supprimerStereotypeMethode(this.indiceClasse, numMethode, this.cmbMethodeStereotype.getSelectedIndex());
			
			this.cmbMethodeStereotype.removeAllItems();
			for (String s : this.ctrl.getStereotypesMethode(this.indiceClasse,numMethode))
				this.cmbMethodeStereotype.addItem(s);
		}
	}

	public void setText(int indiceClasseSelectionne)
	{
		this.indiceClasse = indiceClasseSelectionne;

		this.cmbMethode.removeAllItems();
		for (String s : this.ctrl.getNomMethodes(indiceClasseSelectionne))
			this.cmbMethode.addItem(s);

		this.afficherMethode(this.cmbMethode.getSelectedIndex());
	}

	public void afficherMethode(int numMethode)
	{
		if (numMethode == -1)
		{
			this.txtNomModifMethode.setText("");
			this.cmbTypeRetour.setSelectedItem("");
			this.cmbParametre.removeAllItems();
			this.btnAfficherMethode.setText("o");
			this.afficherParametre(-1, -1);
		}
		else
		{
			this.cmbVisibilite     .setSelectedItem(this.ctrl.getVisibiliteMethode(this.indiceClasse, numMethode));
			this.txtNomModifMethode.setText(this.ctrl.getNomMethode(this.indiceClasse, numMethode));
			this.cmbTypeRetour     .setSelectedItem(this.ctrl.getTypeRenvoiMethode(this.indiceClasse, numMethode));
			this.btnAfficherMethode.setText(this.ctrl.getEstVisibleMethode(this.indiceClasse, numMethode) ? "o" : "-");

			this.cmbParametre.removeAllItems();
			for (String s : this.ctrl.getNomsAttributsMethode(this.indiceClasse, numMethode))
				this.cmbParametre.addItem(s);

			this.afficherParametre(numMethode, this.cmbParametre.getSelectedIndex());
		}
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

		this.ctrl.ajouterStereotypeMethode(this.indiceClasse,numMethode, stereotype);
		
		this.cmbMethodeStereotype.removeAllItems();
		for (String s : this.ctrl.getStereotypesMethode(this.indiceClasse, numMethode))
			this.cmbMethodeStereotype.addItem(s);

	}

	public void afficherParametre(int numMethode, int numParametre)
	{
		if (numMethode == -1 || numParametre == -1)
		{
			this.txtNomModifParametre.setText("");
			this.txtTypeParametre.setText("");
			this.btnAfficherParametre.setText("o");
		}
		else
		{
			this.txtNomModifParametre.setText(this.ctrl.getNomAttributMethode(this.indiceClasse, numMethode, numParametre));
			this.txtTypeParametre    .setText(this.ctrl.getTypeAttributMethode(this.indiceClasse, numMethode, numParametre));
			this.btnAfficherParametre.setText(this.ctrl.getEstVisibleAttributMethode(this.indiceClasse, numMethode, numParametre) ? "o" : "-");
		}
	}
}
