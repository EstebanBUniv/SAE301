package source.ihm.panel.edition;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelAttribut extends JPanel implements ActionListener
{
	private JComboBox<String> cmbVisibilite;
	private JTextField txtNomModifAttribut;
	private JTextField txtTypeAttribut;
	private JTextField txtPorteeAttribut;

	private JComboBox<String> cmbNomAttribut;
	private JButton btnAjouterAttribut;
	private JButton btnSupprimerAttribut;
	private JTextField txtAjoutNomAttribut;

	private JPanel panelModifAttribut;
	private JPanel panelChamps;

	private Controleur ctrl;

	public PanelAttribut(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout(0, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelChamps        = new JPanel(new GridLayout(0, 2, 5, 5));
		this.panelModifAttribut = new JPanel();

		this.cmbVisibilite       = new JComboBox<String>();
		this.txtNomModifAttribut = new JTextField();
		this.txtTypeAttribut     = new JTextField();
		this.txtPorteeAttribut   = new JTextField();

		this.cmbNomAttribut       = new JComboBox<String>();
		this.btnAjouterAttribut   = new JButton("+");
		this.btnSupprimerAttribut = new JButton("-");
		this.txtAjoutNomAttribut  = new JTextField(10);

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelModifAttribut.add(this.cmbNomAttribut);
		this.panelModifAttribut.add(this.btnAjouterAttribut);
		this.panelModifAttribut.add(this.btnSupprimerAttribut);

		this.panelChamps.add(new JLabel("Attribut :"));
		this.panelChamps.add(this.panelModifAttribut);
		this.panelChamps.add(new JLabel("Visibilité :"));
		this.panelChamps.add(this.cmbVisibilite);
		this.panelChamps.add(new JLabel("Nom :"));
		this.panelChamps.add(this.txtNomModifAttribut);
		this.panelChamps.add(new JLabel("Type :"));
		this.panelChamps.add(this.txtTypeAttribut);
		this.panelChamps.add(new JLabel("Portée :"));
		this.panelChamps.add(this.txtPorteeAttribut);

		this.add(this.panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.cmbVisibilite       .addActionListener(this);
		this.txtNomModifAttribut .addActionListener(this);
		this.txtTypeAttribut     .addActionListener(this);
		this.txtPorteeAttribut   .addActionListener(this);

		this.cmbNomAttribut      .addActionListener(this);
		this.btnAjouterAttribut  .addActionListener(this);
		this.btnSupprimerAttribut.addActionListener(this);
		this.txtAjoutNomAttribut .addActionListener(this);
	}

	public void actionPerformed( ActionEvent e )
	{
		if (e.getSource() == this.cmbVisibilite)
		{
		}
		else if (e.getSource() == this.txtNomModifAttribut)
		{
		}
		else if (e.getSource() == this.txtTypeAttribut)
		{
		}
		else if (e.getSource() == this.txtPorteeAttribut)
		{
		}
		else if (e.getSource() == this.cmbNomAttribut)
		{
		}
		else if (e.getSource() == this.btnAjouterAttribut)
		{
			this.panelModifAttribut.removeAll();
			this.panelModifAttribut.add(this.txtAjoutNomAttribut);
			this.panelModifAttribut.add(this.btnAjouterAttribut);
			this.panelModifAttribut.add(this.btnSupprimerAttribut);
			this.panelModifAttribut.repaint();
		}
		else if (e.getSource() == this.btnSupprimerAttribut)
		{
			System.out.println("Bouton 'Supprimer' cliqué");
		}
		else if (e.getSource() == this.txtAjoutNomAttribut)
		{
			String nomAttribut = this.txtAjoutNomAttribut.getText();
			//this.cmbNomAttribut.addItem(nomAttribut);
			this.txtAjoutNomAttribut.setText("");
			this.panelModifAttribut.removeAll();
			this.panelModifAttribut.add(this.cmbNomAttribut);
			this.panelModifAttribut.add(this.btnAjouterAttribut);
			this.panelModifAttribut.add(this.btnSupprimerAttribut);
			this.panelModifAttribut.repaint();
		}
	}

	public void setText (int indiceClasseSelectionne)
	{
		this.cmbNomAttribut.removeAllItems();

		for (String s : this.ctrl.getNomAttributsClasse(indiceClasseSelectionne))
			this.cmbNomAttribut.addItem(s);

		this.txtNomModifAttribut.setText(this.ctrl.getNomAttributClasse(indiceClasseSelectionne, 0));
		this.txtTypeAttribut.setText(this.ctrl.getTypeAttributClasse(indiceClasseSelectionne, 0));
		this.txtPorteeAttribut.setText(this.ctrl.getAccessibiliteAttributsClasse(indiceClasseSelectionne, 0));
	}
}
