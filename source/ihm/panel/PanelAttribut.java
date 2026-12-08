package source.ihm.panel;

import javax.swing.*;

import source.Controleur;

import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;

public class PanelAttribut extends JPanel implements ActionListener
{
	private JComboBox<String>  cmbVisibilite;
	private JTextField         txtNomModifAttribut;
	private JTextField         txtTypeAttribut;
	private JTextField         txtPorteeAttribut;
	private PanelModifAttribut panelModifAttribut;

	private JPanel panelChamps;

	private Controleur ctrl;

	public PanelAttribut(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout(0, 5));

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelChamps = new JPanel(new GridLayout(0, 2, 5, 5));

		this.cmbVisibilite          = new JComboBox<String>();
		this.txtNomModifAttribut    = new JTextField();
		this.txtTypeAttribut        = new JTextField();
		this.txtPorteeAttribut      = new JTextField();
		this.panelModifAttribut     = new PanelModifAttribut(this.ctrl);
		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		panelChamps.add(new JLabel("Attribut :"));
		panelChamps.add(this.panelModifAttribut);
		panelChamps.add(new JLabel("Visibilité :"));
		panelChamps.add(this.cmbVisibilite);
		panelChamps.add(new JLabel("Nom :"));
		panelChamps.add(this.txtNomModifAttribut);
		panelChamps.add(new JLabel("Type :"));
		panelChamps.add(this.txtTypeAttribut);
		panelChamps.add(new JLabel("Portée :"));
		panelChamps.add(this.txtPorteeAttribut);

		this.add(panelChamps, BorderLayout.CENTER);
		this.add(new JSeparator(SwingConstants.HORIZONTAL), BorderLayout.SOUTH);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/
		this.cmbVisibilite      .addActionListener(this);
		this.txtNomModifAttribut.addActionListener(this);
		this.txtTypeAttribut    .addActionListener(this);
		this.txtPorteeAttribut  .addActionListener(this);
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
	}
	
	public void setText (int indiceClasseSelectionne)
	{
		this.panelModifAttribut.setText(indiceClasseSelectionne);
		//this.txtNomModifAttribut.setText(indiceClasseSelectionne, 0);
		this.txtTypeAttribut.setText(this.ctrl.getTypeAttribut(indiceClasseSelectionne, 0));
		//this.txtPorteeAttribut.setText(indiceClasseSelectionne, 0);
	}

}
