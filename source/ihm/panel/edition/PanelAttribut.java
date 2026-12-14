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

	private JComboBox<String> cmbNomAttribut;
	private JButton btnAjouterAttribut;
	private JButton btnSupprimerAttribut;
	private JButton btnAfficherAttribut;
	private JButton btnAfficherTout;
	private JTextField txtAjoutNomAttribut;

	private JComboBox<String> cmbAttributStereotype;
	private JButton btnAjouterStereotype;
	private JButton btnSupprimerStereotype;

	private JPanel panelAttributStereotype;
	private JPanel panelModifAttribut;
	private JPanel panelChamps;
	private int indiceClasse;
	
	private boolean enRemplissage;

	private String[] visibilites = {"public", "protected", "private", "package"};

	private Controleur ctrl;

	public PanelAttribut(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.indiceClasse = -1;
		this.setLayout(new BorderLayout(0, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelChamps             = new JPanel(new GridLayout(0, 2, 5, 5));
		this.panelModifAttribut      = new JPanel();
		this.panelAttributStereotype = new JPanel();

		this.cmbVisibilite       = new JComboBox<String>(this.visibilites);
		this.txtNomModifAttribut = new JTextField();
		this.txtTypeAttribut     = new JTextField();

		this.cmbNomAttribut       = new JComboBox<String>();
		this.btnAjouterAttribut   = new JButton("+");
		this.btnSupprimerAttribut = new JButton("-");
		this.btnAfficherAttribut  = new JButton("o");
		this.btnAfficherTout      = new JButton("T");

		this.txtAjoutNomAttribut  = new JTextField(10);

		this.cmbAttributStereotype  = new JComboBox<String>();
		this.btnAjouterStereotype   = new JButton("+");
		this.btnSupprimerStereotype = new JButton("-");

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelModifAttribut.add(this.cmbNomAttribut);
		this.panelModifAttribut.add(this.btnAjouterAttribut);
		this.panelModifAttribut.add(this.btnSupprimerAttribut);
		this.panelModifAttribut.add(this.btnAfficherAttribut);
		this.panelModifAttribut.add(this.btnAfficherTout);

		this.panelAttributStereotype.add(this.cmbAttributStereotype);
		this.panelAttributStereotype.add(this.btnAjouterStereotype);
		this.panelAttributStereotype.add(this.btnSupprimerStereotype);

		this.panelChamps.add(new JLabel("Attribut :"));
		this.panelChamps.add(this.panelModifAttribut);
		this.panelChamps.add(new JLabel("Visibilité :"));
		this.panelChamps.add(this.cmbVisibilite);
		this.panelChamps.add(new JLabel("Nom :"));
		this.panelChamps.add(this.txtNomModifAttribut);
		this.panelChamps.add(new JLabel("Type :"));
		this.panelChamps.add(this.txtTypeAttribut);
		this.panelChamps.add(new JLabel("Stéréotype :"));
		this.panelChamps.add(this.panelAttributStereotype);

		this.add(this.panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.cmbVisibilite.addActionListener(this);
		this.txtNomModifAttribut.addActionListener(this);
		this.txtTypeAttribut.addActionListener(this);

		this.cmbNomAttribut.addActionListener(this);
		this.btnAjouterAttribut.addActionListener(this);
		this.btnSupprimerAttribut.addActionListener(this);
		this.btnAfficherAttribut.addActionListener(this);
		this.btnAfficherTout.addActionListener(this);
		this.txtAjoutNomAttribut.addActionListener(this);
		this.btnAjouterStereotype.addActionListener(this);
		this.btnSupprimerStereotype.addActionListener(this);
	}

	public void actionPerformed( ActionEvent e )
	{
		int numAttribut = this.cmbNomAttribut.getSelectedIndex();
		if (e.getSource() == this.cmbVisibilite)
		{
			if (this.enRemplissage || this.indiceClasse == -1 || numAttribut == -1) return;
			this.ctrl.setVisibiliteAttributClasse(this.indiceClasse, numAttribut, visibilites[this.cmbVisibilite.getSelectedIndex()]);
		}
		else if (e.getSource() == this.btnAfficherAttribut)
		{
			if (this.indiceClasse == -1 || numAttribut == -1) return;

			boolean visible = this.ctrl.getEstVisibleAttributClasse(this.indiceClasse, numAttribut);
			this.ctrl.setEstVisibleAttributClasse(!visible, this.indiceClasse, numAttribut);
			this.btnAfficherAttribut.setText(visible ? "-" : "o");
		}
		else if ( e.getSource() == this.btnAfficherTout )
		{
			boolean mettreToutATrue = false;
			for ( int i = 0; i < this.ctrl.getNbAttributsClasse(this.indiceClasse); i++)
			{
				if ( !this.ctrl.getEstVisibleAttributClasse(this.indiceClasse, i ) )
				{
					mettreToutATrue = true;
					break;
				}
				this.ctrl.setEstVisibleAttributClasse(false, this.indiceClasse, i);
			}
			
			if ( mettreToutATrue )
			{
				for ( int i = 0; i < this.ctrl.getNbAttributsClasse(this.indiceClasse); i++)
				{
					this.ctrl.setEstVisibleAttributClasse(true, this.indiceClasse, i);
				}
			}
		}
		else if (e.getSource() == this.txtNomModifAttribut)
		{
			if (this.indiceClasse == -1 || numAttribut == -1) return;

			String nom = this.txtNomModifAttribut.getText();
			String erreur = this.ctrl.validerNomAttributClasse(this.indiceClasse, numAttribut, nom);
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				this.txtNomModifAttribut.setText(this.ctrl.getNomAttributClasse(this.indiceClasse, numAttribut));
				return;
			}
			this.ctrl.setNomAttributClasse(this.indiceClasse, numAttribut, nom);
			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.txtTypeAttribut)
		{
			if (this.indiceClasse == -1 || numAttribut == -1) return;
			
			this.ctrl.setTypeAttributClasse(this.indiceClasse, numAttribut, this.txtTypeAttribut.getText());
		}
		else if (e.getSource() == this.cmbNomAttribut)
		{
			if (this.cmbNomAttribut.getSelectedIndex() == -1) return;

			this.afficherAttribut(this.cmbNomAttribut.getSelectedIndex());
		}
		else if (e.getSource() == this.btnAjouterAttribut)
		{
			this.panelModifAttribut.removeAll();
			this.panelModifAttribut.add(this.txtAjoutNomAttribut);
			this.panelModifAttribut.add(this.btnAjouterAttribut);
			this.panelModifAttribut.add(this.btnSupprimerAttribut);
			this.panelModifAttribut.add(this.btnAfficherAttribut);
			this.panelModifAttribut.add(this.btnAfficherTout);
			this.panelModifAttribut.revalidate();
			this.panelModifAttribut.repaint();
		}
		else if (e.getSource() == this.btnSupprimerAttribut)
		{
			if (numAttribut == -1 || this.indiceClasse == -1) return;
			
			this.ctrl.supprimerAttributClasse(this.indiceClasse, numAttribut);
			this.setText(this.indiceClasse);
		}
		else if (e.getSource() == this.txtAjoutNomAttribut)
		{
			if (this.indiceClasse == -1) return;

			String nomAttribut = this.txtAjoutNomAttribut.getText();
			String erreur = this.ctrl.validerNomAttributClasse(this.indiceClasse, -1, nomAttribut);
			if (erreur != null)
			{
				JOptionPane.showMessageDialog(this, erreur);
				return;
			}

			this.ctrl.ajouterAttributClasse(this.indiceClasse, nomAttribut);

			this.txtAjoutNomAttribut.setText("");
			this.panelModifAttribut.removeAll();
			this.panelModifAttribut.add(this.cmbNomAttribut);
			this.panelModifAttribut.add(this.btnAjouterAttribut);
			this.panelModifAttribut.add(this.btnSupprimerAttribut);
			this.panelModifAttribut.add(this.btnAfficherAttribut);
			this.panelModifAttribut.add(this.btnAfficherTout);
			this.panelModifAttribut.revalidate();
			this.panelModifAttribut.repaint();

			if (this.indiceClasse != -1)
			{
				this.setText(this.indiceClasse);
				this.cmbNomAttribut.setSelectedIndex(this.cmbNomAttribut.getItemCount() - 1);
			}
		}
		else if ( e.getSource() == this.btnAjouterStereotype )
		{
			if (this.indiceClasse == -1 || numAttribut == -1) return;
			this.ajouterStereotype(numAttribut);
		}
		else if ( e.getSource() ==this.btnSupprimerStereotype )
		{
			if (this.indiceClasse ==-1 || numAttribut == -1) return;
			if (this.cmbAttributStereotype.getSelectedIndex() == -1) return;
			this.ctrl.supprimerStereotypeAttributClasse(this.indiceClasse, numAttribut, this.cmbAttributStereotype.getSelectedIndex());
			
			this.cmbAttributStereotype.removeAllItems();
			for (String s : this.ctrl.getStereotypesAttributClasse(this.indiceClasse, numAttribut))
				this.cmbAttributStereotype.addItem(s);
		}
	}

	public void setText(int indiceClasseSelectionne)
	{
		this.indiceClasse = indiceClasseSelectionne;

		this.cmbNomAttribut.removeAllItems();
		if (indiceClasseSelectionne < 0 || indiceClasseSelectionne >= this.ctrl.getNbClasses())
		{
			this.cmbAttributStereotype.removeAllItems();
			this.txtNomModifAttribut.setText("");
			this.txtTypeAttribut.setText("");
			return;
		}

		for (String s : this.ctrl.getNomAttributsClasse(indiceClasseSelectionne))
			this.cmbNomAttribut.addItem(s);

		this.afficherAttribut(this.cmbNomAttribut.getSelectedIndex());
	}
	
	private void ajouterStereotype(int numAttribut)
	{
		if (this.indiceClasse < 0 || this.indiceClasse >= this.ctrl.getNbClasses())
		{
			JOptionPane.showMessageDialog(this, "Sélectionne d’abord une classe.");
			return;
		}

		String stereotype = JOptionPane.showInputDialog(this, "Nom du stéréotype :");

		if (stereotype == null || stereotype.trim().isEmpty()) return;

		this.ctrl.ajouterStereotypeAttributClasse(this.indiceClasse,numAttribut, stereotype);
		
		this.cmbAttributStereotype.removeAllItems();
		for (String s : this.ctrl.getStereotypesAttributClasse(this.indiceClasse, numAttribut))
			this.cmbAttributStereotype.addItem(s);

	}

	public void afficherAttribut(int numAttribut)
	{
		this.enRemplissage = true;
		
		if (numAttribut == -1)
		{
			this.txtNomModifAttribut.setText("");
			this.txtTypeAttribut.setText("");
			this.btnAfficherAttribut.setText("o");
		}
		else
		{
			this.cmbVisibilite.setSelectedItem(this.ctrl.getVisibiliteAttributClasse(this.indiceClasse, numAttribut));
			this.txtNomModifAttribut.setText(this.ctrl.getNomAttributClasse(this.indiceClasse, numAttribut));
			this.txtTypeAttribut.setText(this.ctrl.getTypeAttributClasse(this.indiceClasse, numAttribut));
			this.btnAfficherAttribut.setText(this.ctrl.getEstVisibleAttributClasse(this.indiceClasse, numAttribut) ? "o" : "-");
		}
		
		this.cmbAttributStereotype.removeAllItems();
		
		if(this.indiceClasse != -1 && numAttribut != -1)
			for(String s : this.ctrl.getStereotypesAttributClasse(this.indiceClasse, numAttribut))
				this.cmbAttributStereotype.addItem(s);
		
		this.enRemplissage = false;
	}
}
