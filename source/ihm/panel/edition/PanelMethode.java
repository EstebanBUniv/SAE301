package source.ihm.panel.edition;

import source.Controleur;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelMethode extends JPanel implements ActionListener
{
	private JComboBox<String> cmbVisibilite;
	private JTextField txtNomModifMethode;
	private JTextField txtNomParametre;
	private JTextField txtNomModifParametre;
	private JTextField txtTypeParametre;

	private JComboBox<String> cmbTypeRetour;

	private JComboBox<String> cmbMethode;
	private JButton           btnAjouterMethode;
	private JButton           btnSupprimerMethode;
	private JButton           btnAfficherMethode;
	private JTextField        txtAjoutNomMethode;

	private  JComboBox<String> cmbParametre;
	private JButton            btnAjouterParametre;
	private JButton            btnSupprimerParametre;
	private JButton            btnAfficherParametre;
	private JTextField         txtAjoutNomParametre;

	private JPanel panelModifMethode;
	private JPanel panelModifParametre;

	private String[] visibilites = {"public", "protected", "private", "package"};

	private Controleur ctrl;
	
	private int indiceClasse;

	public PanelMethode(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.indiceClasse = -1;
		this.setLayout(new GridLayout(0, 2, 10, 10));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelModifMethode    = new JPanel();
		this.panelModifParametre  = new JPanel();

		this.cmbVisibilite = new JComboBox<String>();
		this.txtNomModifMethode   = new JTextField();
		this.txtNomParametre      = new JTextField();
		this.txtNomModifParametre = new JTextField();
		this.txtTypeParametre     = new JTextField();

		this.cmbMethode          = new JComboBox<String>();
		this.btnAjouterMethode   = new JButton("+");
		this.btnSupprimerMethode = new JButton("-");
		this.btnAfficherMethode  = new JButton("o");
		this.txtAjoutNomMethode  = new JTextField(10);

		this.txtAjoutNomParametre = new JTextField(10);
		this.cmbParametre		   = new JComboBox<String>();
		this.btnAjouterParametre   = new JButton("+");
		this.btnSupprimerParametre = new JButton("-");
		this.btnAfficherParametre  = new JButton("o");

		this.cmbTypeRetour = new JComboBox<String>();

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelModifMethode.add(this.cmbMethode);
		this.panelModifMethode.add(this.btnAjouterMethode);
		this.panelModifMethode.add(this.btnSupprimerMethode);
		this.panelModifMethode.add(this.btnAfficherMethode);

		this.panelModifParametre.add(this.cmbParametre);
		this.panelModifParametre.add(this.btnAjouterParametre);
		this.panelModifParametre.add(this.btnSupprimerParametre);
		this.panelModifParametre.add(this.btnAfficherParametre);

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

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.cmbVisibilite       .addActionListener(this);
		this.txtNomModifMethode  .addActionListener(this);
		this.txtNomParametre     .addActionListener(this);
		this.txtNomModifParametre.addActionListener(this);
		this.txtTypeParametre    .addActionListener(this);

		this.cmbMethode         .addActionListener(this);
		this.btnAjouterMethode  .addActionListener(this);
		this.btnSupprimerMethode.addActionListener(this);
		this.btnAfficherMethode .addActionListener(this);
		this.txtAjoutNomMethode .addActionListener(this);

		this.cmbParametre         .addActionListener(this);
		this.btnAjouterParametre  .addActionListener(this);
		this.btnSupprimerParametre.addActionListener(this);
		this.btnAfficherParametre .addActionListener(this);
		this.txtAjoutNomParametre .addActionListener(this);

		this.cmbTypeRetour.addActionListener(this);

		for (String s : this.visibilites)
			this.cmbVisibilite.addItem(s);

	}

	public void actionPerformed( ActionEvent e )
	{
		if (e.getSource() == this.cmbVisibilite)
		{

		}
		else if (e.getSource() == this.btnAfficherMethode)
		{
			if (this.indiceClasse == -1) return;
			if (this.ctrl.getEstVisibleMethode(this.indiceClasse,this.cmbMethode.getSelectedIndex()))
			{
				this.btnAfficherMethode.setText("-");
				this.ctrl.setEstVisibleMethode(false,this.indiceClasse, this.cmbMethode.getSelectedIndex());
			}
			else
			{
				this.btnAfficherMethode.setText("o");
				this.ctrl.setEstVisibleMethode(true,this.indiceClasse, this.cmbMethode.getSelectedIndex());
			}
		}
		else if (e.getSource() == this.btnAfficherParametre)
		{
			if (this.indiceClasse == -1) return;
			if (this.ctrl.getEstVisibleAttributMethode(this.indiceClasse,this.cmbMethode.getSelectedIndex(), this.cmbParametre.getSelectedIndex()))
			{
				this.btnAfficherParametre.setText("-");
				this.ctrl.setEstVisibleAttributMethode(false,this.indiceClasse, this.cmbMethode.getSelectedIndex(), this.cmbParametre.getSelectedIndex());
			}
			else
			{
				this.btnAfficherParametre.setText("o");
				this.ctrl.setEstVisibleAttributMethode(true, this.indiceClasse,this.cmbMethode.getSelectedIndex(), this.cmbParametre.getSelectedIndex());
			}
		}
		else if (e.getSource() == this.txtNomModifMethode)
		{

		}
		else if (e.getSource() == this.txtNomParametre)
		{

		}
		else if (e.getSource() == this.txtNomModifParametre)
		{

		}
		else if (e.getSource() == this.txtTypeParametre)
		{

		}
		else if (e.getSource() == this.cmbMethode)
		{
			if (this.cmbMethode.getSelectedIndex() == -1)
				return;
			this.afficherMethode(this.cmbMethode.getSelectedIndex());
			this.cmbVisibilite.setSelectedItem(this.ctrl.getAccessibiliteMethode(this.indiceClasse , this.cmbMethode.getSelectedIndex() ));
		}
		else if (e.getSource() == this.btnAjouterMethode)
		{
			this.panelModifMethode.removeAll();
			this.panelModifMethode.add(this.txtAjoutNomMethode);
			this.panelModifMethode.add(this.btnAjouterMethode);
			this.panelModifMethode.add(this.btnSupprimerMethode);
			this.panelModifMethode.repaint();
		}
		else if (e.getSource() == this.btnSupprimerMethode)
		{
			System.out.println("Bouton 'Supprimer' cliqué");
		}
		else if (e.getSource() == this.txtAjoutNomMethode)
		{
			String nomMethode = this.txtAjoutNomMethode.getText();

			this.panelModifMethode.removeAll();
			this.panelModifMethode.add(this.cmbMethode);
			this.panelModifMethode.add(this.btnAjouterMethode);
			this.panelModifMethode.add(this.btnSupprimerMethode);
			this.panelModifMethode.repaint();
		}
		else if (e.getSource() == this.cmbParametre)
		{
			this.afficherParametre(this.cmbMethode.getSelectedIndex(), this.cmbParametre.getSelectedIndex());
		}
		else if (e.getSource() == this.btnAjouterParametre)
		{
			this.panelModifParametre.removeAll();
			this.panelModifParametre.add(this.txtAjoutNomParametre);
			this.panelModifParametre.add(this.btnAjouterParametre);
			this.panelModifParametre.add(this.btnSupprimerParametre);
			this.panelModifParametre.repaint();
		}
		else if (e.getSource() == this.btnSupprimerParametre)
		{
		}
		else if (e.getSource() == this.txtAjoutNomParametre)
		{
			String nomParametre = this.txtAjoutNomParametre.getText();

			this.panelModifParametre.removeAll();
			this.panelModifParametre.add(this.cmbParametre);
			this.panelModifParametre.add(this.btnAjouterParametre);
			this.panelModifParametre.add(this.btnSupprimerParametre);
			this.panelModifParametre.repaint();
		}
		else if (e.getSource() == this.cmbTypeRetour)
		{
		}
	}

	public void setText(int indiceClasseSelectionne)
	{
		this.indiceClasse = indiceClasseSelectionne;
		this.cmbMethode.removeAllItems();
		for (String s : this.ctrl.getNomMethodes(indiceClasseSelectionne))
			this.cmbMethode.addItem(s);
		
		int numMethode = this.cmbMethode.getSelectedIndex();
		if (numMethode != -1)
		{

			for(String s : this.ctrl.getNomsAttributsMethode(indiceClasseSelectionne, numMethode))
				this.cmbParametre.addItem(s);

			if(this.ctrl.getNbArgumentsMethode(indiceClasseSelectionne, numMethode) > 0)
			{
				this.afficherMethode(numMethode);
			}
			else
			{
				this.txtNomModifParametre.setText("");
				this.txtNomParametre.setText("");
			}
		}
	}
	
	public void afficherMethode(int numMethode)
	{
		if (numMethode == -1)
		{
			this.txtNomModifMethode.setText("");
			this.cmbTypeRetour.setSelectedItem("");
			this.cmbParametre.removeAllItems();
			this.txtNomModifParametre.setText("");
			this.txtTypeParametre.setText("");
		}
		else
		{
			this.txtNomModifMethode.setText(this.ctrl.getNomMethode(this.indiceClasse, numMethode));
			this.cmbTypeRetour.setSelectedItem(this.ctrl.getTypeRenvoiMethode(this.indiceClasse, numMethode));
			
			this.cmbParametre.removeAllItems();
			for(String s : this.ctrl.getNomsAttributsMethode(this.indiceClasse, numMethode))
				this.cmbParametre.addItem(s);
			
			this.btnAfficherMethode.setText(this.ctrl.getEstVisibleMethode(this.indiceClasse, numMethode) ? "o" : "-");
			this.afficherParametre(numMethode, this.cmbParametre.getSelectedIndex());
		}
	}
	
	public void afficherParametre(int numMethode, int numParametre)
	{
		if (numParametre == -1)
		{
			this.txtNomModifParametre.setText("");
			this.txtTypeParametre.setText("");
		}
		else
		{
			this.txtNomModifParametre.setText(this.ctrl.getNomAttributMethode(this.indiceClasse, numMethode, numParametre));
			this.txtNomModifParametre.setText(this.ctrl.getTypeAttributMethode(this.indiceClasse, numMethode, numParametre));
			this.btnAfficherParametre.setText(this.ctrl.getEstVisibleAttributMethode(this.indiceClasse, numMethode, numParametre) ? "o" : "-");
		}
	}
}
