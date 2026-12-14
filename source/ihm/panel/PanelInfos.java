package source.ihm.panel;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import source.ihm.FramePrincipale;

import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;


public class PanelInfos extends JPanel implements ActionListener, ChangeListener
{

	private FramePrincipale frame;

	private JPanel panelInformations;

	private JPanel panelX;
	private JPanel panelY;

	private JLabel LabelNbClasses;
	private JLabel LabelNbMethodes;

	private JLabel labelCoordX;
	private JTextField txtCoordX;

	private JLabel labelCoordY;
	private JTextField txtCoordY;

	private JPanel panelZoom;
	private JButton btnMoins;
	private JButton btnPlus;
	private JSlider sliderZoom;
	private JLabel labelZoom;


	public PanelInfos(FramePrincipale frame)
	{
		this.setLayout(new BorderLayout());

		this.frame = frame;

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/


		this.panelInformations = new JPanel(new FlowLayout(FlowLayout.LEFT));

		this.LabelNbClasses = new JLabel("0 classe");
		this.LabelNbMethodes = new JLabel("0 méthode");

		this.panelX = new JPanel();

		this.labelCoordX = new JLabel("X : ");
		this.txtCoordX   = new JTextField(5);

		this.panelY = new JPanel();

		this.labelCoordY = new JLabel("Y : ");
		this.txtCoordY   = new JTextField(5);

		this.panelZoom = new JPanel();

		this.btnMoins = new JButton("-");
		this.btnPlus  = new JButton("+");

		this.sliderZoom = new JSlider(25, 400, 100);
		this.labelZoom = new JLabel("100%");

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelX.add(this.labelCoordX);
		this.panelX.add(this.txtCoordX);

		this.panelY.add(this.labelCoordY);
		this.panelY.add(this.txtCoordY);

		this.panelZoom.add(this.btnMoins);
		this.panelZoom.add(this.sliderZoom);
		this.panelZoom.add(this.btnPlus);
		this.panelZoom.add(this.labelZoom);

		panelInformations.add(this.LabelNbClasses);
		panelInformations.add(this.LabelNbMethodes);
		panelInformations.add(this.panelX);
		panelInformations.add(this.panelY);

		this.add(panelInformations, BorderLayout.CENTER);
		this.add(this.panelZoom, BorderLayout.EAST);

		this.btnMoins.addActionListener(this);
		this.btnPlus.addActionListener(this);
		this.txtCoordX.addActionListener(this);
		this.txtCoordY.addActionListener(this);
		this.sliderZoom.addChangeListener(this);

		this.setVisible(true);
	}

	public void setNbClasses(int nb)
	{
		if (nb < 0) return;

		this.LabelNbClasses.setText( nb > 0 ? (nb + " classes") : ("0 classe") );
	}

	public void setNbMethodes(int nb)
	{
		if (nb < 0) return;

		this.LabelNbMethodes.setText( nb > 0 ? (nb + " méthodes") : ("0 méthode") );
	}

	public void setCoord(int x, int y)
	{
		this.txtCoordX.setText( String.format("%d", x) );
		this.txtCoordY.setText( String.format("%d", y) );
	}

	public void modifierZoom(int delta)
	{
		this.sliderZoom.setValue(this.sliderZoom.getValue() + delta);
	}

	public void actionPerformed( ActionEvent e )
	{
		if (e.getSource() == this.btnMoins)
		{
			this.sliderZoom.setValue(sliderZoom.getValue() - 25);
		}

		if (e.getSource() == this.btnPlus)
		{
			this.sliderZoom.setValue(sliderZoom.getValue() + 25);
		}
		if (e.getSource() == this.txtCoordX || e.getSource() == this.txtCoordY)
		{
			try
			{
				int x = Integer.parseInt(this.txtCoordX.getText().trim());
				int y = Integer.parseInt(this.txtCoordY.getText().trim());
				this.frame.deplacerClasse(x, y);
			}
			catch (NumberFormatException ex)
			{
				JOptionPane.showMessageDialog(this, "Les coordonnées doivent être des nombres entiers.");
			}
		}
	}

	public void stateChanged(ChangeEvent e)
	{
		if (e.getSource() == this.sliderZoom)
		{
			int zoom = this.sliderZoom.getValue();
			this.labelZoom.setText(zoom + "%");
			this.frame.setZoom(zoom);
		}

	}
	
	public void setZoom(int zoom)
	{
		this.sliderZoom.setValue(zoom);
	}


}
