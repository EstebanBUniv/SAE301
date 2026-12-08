package source.ihm.panel.edition;

import source.Controleur;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelMethode extends JPanel implements ActionListener
{
	private JTextField txtVisibiliteMethode;
	private JTextField txtNomModifMethode;
	private JTextField txtNomParametre;
	private JTextField txtNomModifParametre;
	private JTextField txtTypeParametre;

	private JComboBox<String> cmbTypeRetour;

	private JComboBox<String> cmbMethode;
	private JButton           btnAjouterMethode;
	private JButton           btnSupprimerMethode;
	private JTextField        txtAjoutNomMethode;

	private  JComboBox<String> cmbParametre;
	private JButton            btnAjouterParametre;
	private JButton            btnSupprimerParametre;
	private JTextField         txtAjoutNomParametre;

	private JPanel panelModifMethode;
	private JPanel panelModifParametre;

	private Controleur ctrl;

	public PanelMethode(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new GridLayout(0, 2, 5, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelModifMethode    = new JPanel();
		this.panelModifParametre  = new JPanel();

		this.txtVisibiliteMethode = new JTextField();
		this.txtNomModifMethode   = new JTextField();
		this.txtNomParametre      = new JTextField();
		this.txtNomModifParametre = new JTextField();
		this.txtTypeParametre     = new JTextField();

		this.cmbMethode          = new JComboBox<String>();
		this.btnAjouterMethode   = new JButton("+");
		this.btnSupprimerMethode = new JButton("-");
		this.txtAjoutNomMethode  = new JTextField(10);

		this.txtAjoutNomParametre = new JTextField(10);
		this.cmbParametre		   = new JComboBox<String>();
		this.btnAjouterParametre   = new JButton("+");
		this.btnSupprimerParametre = new JButton("-");
		
		this.cmbTypeRetour = new JComboBox<String>();

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelModifMethode.add(this.cmbMethode);
		this.panelModifMethode.add(this.btnAjouterMethode);
		this.panelModifMethode.add(this.btnSupprimerMethode);

		this.panelModifParametre.add(this.cmbParametre);
		this.panelModifParametre.add(this.btnAjouterParametre);
		this.panelModifParametre.add(this.btnSupprimerParametre);

		this.add( new JLabel("Méthodes :"));
		this.add( this.panelModifMethode );
		this.add( new JLabel("Visibilité :"));
		this.add( this.txtVisibiliteMethode );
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

		this.txtVisibiliteMethode.addActionListener(this);
		this.txtNomModifMethode  .addActionListener(this);
		this.txtNomParametre     .addActionListener(this);
		this.txtNomModifParametre.addActionListener(this);
		this.txtTypeParametre    .addActionListener(this);

		this.cmbMethode         .addActionListener(this);
		this.btnAjouterMethode  .addActionListener(this);
		this.btnSupprimerMethode.addActionListener(this);
		this.txtAjoutNomMethode .addActionListener(this);

		this.cmbParametre         .addActionListener(this);
		this.btnAjouterParametre  .addActionListener(this);
		this.btnSupprimerParametre.addActionListener(this);
		this.txtAjoutNomParametre .addActionListener(this);

		this.cmbTypeRetour.addActionListener(this);
		
	}

	public void actionPerformed( ActionEvent e )
	{
		if (e.getSource() == this.txtVisibiliteMethode)
		{
			System.out.println("Visibilité de la méthode : " + this.txtVisibiliteMethode.getText());
		}
		else if (e.getSource() == this.txtNomModifMethode)
		{
			System.out.println("Nom modifié de la méthode : " + this.txtNomModifMethode.getText());
		}
		else if (e.getSource() == this.txtNomParametre)
		{
			System.out.println("Nom du paramètre : " + this.txtNomParametre.getText());
		}
		else if (e.getSource() == this.txtNomModifParametre)
		{
			System.out.println("Nom modifié du paramètre : " + this.txtNomModifParametre.getText());
		}
		else if (e.getSource() == this.txtTypeParametre)
		{
			System.out.println("Type du paramètre : " + this.txtTypeParametre.getText());
		}
		else if (e.getSource() == this.cmbMethode)
		{
			System.out.println("Nom de la méthode : " + this.cmbMethode.getSelectedItem());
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
			System.out.println("Nom de la méthode à ajouter : " + nomMethode);

			this.panelModifMethode.removeAll();
			this.panelModifMethode.add(this.cmbMethode);
			this.panelModifMethode.add(this.btnAjouterMethode);
			this.panelModifMethode.add(this.btnSupprimerMethode);
			this.panelModifMethode.repaint();
		}
		else if (e.getSource() == this.cmbParametre)
		{
			System.out.println("Nom du paramètre : " + this.cmbParametre.getSelectedItem());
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
			System.out.println("Bouton 'Supprimer' cliqué");
		}
		else if (e.getSource() == this.txtAjoutNomParametre)
		{
			String nomParametre = this.txtAjoutNomParametre.getText();
			System.out.println("Nom du paramètre à ajouter : " + nomParametre);

			this.panelModifParametre.removeAll();
			this.panelModifParametre.add(this.cmbParametre);
			this.panelModifParametre.add(this.btnAjouterParametre);
			this.panelModifParametre.add(this.btnSupprimerParametre);
			this.panelModifParametre.repaint();
		}
		else if (e.getSource() == this.cmbTypeRetour)
		{
			System.out.println("Type de retour sélectionné : " + this.cmbTypeRetour.getSelectedItem());
		}
	}

	public void setText(int indiceClasseSelectionne)
	{
		/*this.txtNomMethode.setText();
		this.txtVisibiliteMethode.setText();
		this.txtNomModifMethode.setText();
		this.txtNomParametre.setText();
		this.txtNomModifParametre.setText();
		this.txtTypeParametre.setText();*/
	}
}
