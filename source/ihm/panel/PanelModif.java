package source.ihm.panel;

import javax.swing.*;

import source.Controleur;
import source.ihm.panel.edition.PanelAttribut;
import source.ihm.panel.edition.PanelClasse;
import source.ihm.panel.edition.PanelMethode;
import source.ihm.panel.edition.PanelRelation;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Insets;


public class PanelModif extends JPanel
{
	private PanelClasse     panelClasse;
	private PanelAttribut   panelAttribut;
	private PanelMethode    panelMethode;
	private PanelRelation   panelRelation;

	private Controleur ctrl;

	public PanelModif(Controleur ctrl)
	{

		this.setPreferredSize(new Dimension(400, 200));
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

		this.ctrl = ctrl;

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelClasse     = new PanelClasse(this.ctrl);
		this.panelAttribut   = new PanelAttribut(this.ctrl);
		this.panelMethode    = new PanelMethode(this.ctrl);
		this.panelRelation   = new PanelRelation(this.ctrl);

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.add(this.panelClasse);
		this.add(this.panelRelation);
		this.add(this.panelAttribut);
		this.add(this.panelMethode);


		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.setVisible(true);
		this.deselectionner();

		this.modifierTailleTexte(this, 12f);
		this.modifierTailleComposants(this, 0.9f);
	}

	public void supprimerClasse()
	{
		this.panelClasse.supprimerClasse();
	}

	public void setText(int indiceClasseSelectionne)
	{
		this.panelClasse.setText(indiceClasseSelectionne);
		this.panelRelation.setText(indiceClasseSelectionne);
		this.panelMethode.setText(indiceClasseSelectionne);
		this.panelAttribut.setText(indiceClasseSelectionne);

		boolean selection = indiceClasseSelectionne >= 0;
		this.setPanelEnabled(this.panelAttribut, selection);
		this.setPanelEnabled(this.panelMethode, selection);
		this.revalidate();
		this.repaint();
	}
	
	public void selectionnerRelation(String nomAutreClasse)
	{
		this.panelRelation.selectionnerRelation(nomAutreClasse);
	}

	public void deselectionner()
	{
		this.setText(-1);
	}
	
	public void selectionnerMembre(int type, int num)
	{
		if (type == 0) this.panelAttribut.selectionner(num);
		else           this.panelMethode .selectionner(num);
	}

	private void setPanelEnabled(Container conteneur, boolean actif)
	{
		conteneur.setEnabled(actif);
		for (Component composant : conteneur.getComponents())
		{
			composant.setEnabled(actif);
			if (composant instanceof Container)
				this.setPanelEnabled((Container) composant, actif);
		}
	}

	public void modifierTailleTexte(Container panel, float taille)
	{
		for (Component c : panel.getComponents())
		{
			c.setFont(c.getFont().deriveFont(taille));

			if (c instanceof Container)
				this.modifierTailleTexte((Container) c, taille);
		}
	}

	public void modifierTailleComposants(Container panel, float zoom)
	{
		if (panel.getLayout() instanceof FlowLayout)
		{
			panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));
		}

		for (Component c : panel.getComponents())
		{
			if (c instanceof JPanel)
			{
				this.modifierTailleComposants((Container) c, zoom);
			}
			else if (false == (c instanceof JSeparator))
			{
				c.setFont(c.getFont().deriveFont(12f * zoom));

				if (c instanceof JButton)
				{
					JButton btn = (JButton) c;

					btn.setMargin(new Insets(0, 0, 0, 0));
					btn.setPreferredSize(new Dimension(25, 25));
					btn.setMinimumSize(new Dimension(25, 25));
					btn.setMaximumSize(new Dimension(25, 25));
				}
				else if (c instanceof JComboBox || c instanceof JTextField)
				{
					c.setPreferredSize(new Dimension(130, 25));
					c.setMinimumSize(new Dimension(40, 25));
					c.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
				}
				else if (c instanceof JLabel && panel.getLayout() instanceof BoxLayout)
				{
					int largeur = this.getPreferredSize().width / 2;

					c.setPreferredSize(new Dimension(largeur, 25));
					c.setMinimumSize(new Dimension(largeur, 25));
					c.setMaximumSize(new Dimension(largeur, 25));
				}
			}
		}
	}
}
