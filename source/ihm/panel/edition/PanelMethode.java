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

	private JComboBox<String> cmbMethode;
	private JButton btnAjouterMethode;
	private JButton btnSupprimerMethode;
	private JTextField txtAjoutNomMethode;

	private JPanel panelModifMethode;

	private Controleur ctrl;

	public PanelMethode(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new GridLayout(0, 2, 5, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelModifMethode    = new JPanel();

		this.txtVisibiliteMethode = new JTextField();
		this.txtNomModifMethode   = new JTextField();
		this.txtNomParametre      = new JTextField();
		this.txtNomModifParametre = new JTextField();
		this.txtTypeParametre     = new JTextField();

		this.cmbMethode          = new JComboBox<String>();
		this.btnAjouterMethode   = new JButton("+");
		this.btnSupprimerMethode = new JButton("-");
		this.txtAjoutNomMethode  = new JTextField(10);

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelModifMethode.add(this.cmbMethode);
		this.panelModifMethode.add(this.btnAjouterMethode);
		this.panelModifMethode.add(this.btnSupprimerMethode);

		this.add( new JLabel("Méthodes :"));
		this.add( this.panelModifMethode );
		this.add( new JLabel("Visibilité :"));
		this.add( this.txtVisibiliteMethode );
		this.add( new JLabel("Nom :"));
		this.add( this.txtNomModifMethode );
		this.add( new JLabel("Paramètres :"));
		this.add( this.txtNomParametre );
		this.add( new JLabel("Nom :"));
		this.add( this.txtNomModifParametre );
		this.add( new JLabel("Type :"));
		this.add( this.txtTypeParametre );
		this.add( new JLabel("Type de retour :"));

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
