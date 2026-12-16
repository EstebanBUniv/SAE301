package source.ihm.panel;

import javax.swing.*;

import source.Controleur;
import source.ihm.panel.edition.PanelAttribut;
import source.ihm.panel.edition.PanelClasse;
import source.ihm.panel.edition.PanelMethode;
import source.ihm.panel.edition.PanelRelation;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Insets;
import java.awt.Rectangle;

import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class PanelModif extends JPanel
{
	private PanelClasse     panelClasse;
	private PanelAttribut   panelAttribut;
	private PanelMethode    panelMethode;
	private PanelRelation   panelRelation;

	private PanelDefilable  panelContenu;
	private JScrollPane     scrollPane;
	private PanelSection sectionClasse;
	private PanelSection sectionRelation;
	private PanelSection sectionAttribut;
	private PanelSection sectionMethode;

	private String  texteInitial;
	private boolean enSaisie = false;

	private Controleur ctrl;

	public PanelModif(Controleur ctrl)
	{
		this.ctrl = ctrl;

		this.setPreferredSize(new Dimension(400, 200));
		this.setLayout(new BorderLayout());

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelContenu = new PanelDefilable();
		this.panelContenu.setLayout(new BoxLayout(this.panelContenu, BoxLayout.Y_AXIS));

		this.panelClasse     = new PanelClasse(this.ctrl);
		this.panelAttribut   = new PanelAttribut(this.ctrl);
		this.panelMethode    = new PanelMethode(this.ctrl);
		this.panelRelation   = new PanelRelation(this.ctrl);
		this.sectionClasse   = new PanelSection("Classe", this.panelClasse);
		this.sectionRelation = new PanelSection("Lien", this.panelRelation);
		this.sectionAttribut = new PanelSection("Attributs", this.panelAttribut);
		this.sectionMethode  = new PanelSection("Méthodes", this.panelMethode);

		this.scrollPane = new JScrollPane(this.panelContenu,
		                                  JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
		                                  JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		this.scrollPane.setBorder(null);
		this.scrollPane.getVerticalScrollBar().setUnitIncrement(16);

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.panelContenu.add(this.sectionClasse);
		this.panelContenu.add(this.sectionRelation);
		this.panelContenu.add(this.sectionAttribut);
		this.panelContenu.add(this.sectionMethode);

		this.add(this.scrollPane, BorderLayout.CENTER);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.setVisible(true);
		this.deselectionner();

		this.modifierTailleTexte(this.panelContenu, 12f);
		this.modifierTailleComposants(this.panelContenu, 0.9f);

		this.annulerSaisies(this.panelContenu);
	}

	public void supprimerClasse()
	{
		this.panelClasse.supprimerClasse();
	}

	public void setText(int indiceClasseSelectionne)
	{
		this.afficherMembres(true);
		this.panelClasse.setText(indiceClasseSelectionne);
		this.panelRelation.setText(indiceClasseSelectionne);
		this.panelMethode.setText(indiceClasseSelectionne);
		this.panelAttribut.setText(indiceClasseSelectionne);

		boolean selection = indiceClasseSelectionne >= 0;
		this.setPanelEnabled(this.panelAttribut, selection);
		this.setPanelEnabled(this.panelMethode, selection);
		this.enSaisie = false;
		this.revalidate();
		this.repaint();
	}

	public void selectionnerRelation(int numRel)
	{
		this.panelRelation.selectionnerRelation(numRel);
		this.afficherMembres(false);
	}

	/* Un lien sélectionné ne montre que les caractéristiques du lien */
	private void afficherMembres(boolean visible)
	{
		this.sectionClasse  .bouton.setSelected(visible);
		this.sectionRelation.bouton.setSelected(true);
		this.sectionAttribut.bouton.setSelected(visible);
		this.sectionMethode .bouton.setSelected(visible);
	}

	public void deselectionner()
	{
		this.setText(-1);
	}

	/* Une saisie non validée par Entrée est annulée quand on quitte le champ */
	private void annulerSaisies(Container panel)
	{
		for (Component c : panel.getComponents())
		{
			if (c instanceof JTextField)
			{
				JTextField champ = (JTextField) c;

				champ.setToolTipText("Entrée pour valider");
				champ.addActionListener(e -> this.enSaisie = false);
				champ.addKeyListener(new KeyAdapter()
				{
					public void keyPressed(KeyEvent e)
					{
						if (!enSaisie) texteInitial = champ.getText();
						enSaisie = e.getKeyCode() != KeyEvent.VK_ENTER;
					}
				});
				champ.addFocusListener(new FocusAdapter()
				{
					public void focusLost(FocusEvent e)
					{
						if (enSaisie && !e.isTemporary()) champ.setText(texteInitial);
						if (!e.isTemporary()) enSaisie = false;
					}
				});
			}
			else if (c instanceof Container) this.annulerSaisies((Container) c);
		}
	}

	public void selectionnerMembre(int type, int num)
	{
		if (type == 0) this.panelAttribut.selectionner(num);
		else           this.panelMethode .selectionner(num);
	
		this.sectionClasse  .bouton.setSelected(false);
		this.sectionRelation.bouton.setSelected(false);
		this.sectionAttribut.bouton.setSelected(type == 0);
		this.sectionMethode .bouton.setSelected(type == 1);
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
			else if (!(c instanceof JSeparator))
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

	/*-----------------------------------------------------------*/
	/* Panel dont la largeur suit toujours celle de la zone      */
	/* visible du JScrollPane (donc jamais de barre horizontale) */
	/*-----------------------------------------------------------*/
	private static class PanelDefilable extends JPanel implements Scrollable
	{
		@Override
		public Dimension getPreferredScrollableViewportSize()
		{
			return this.getPreferredSize();
		}

		@Override
		public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction)
		{
			return 16;
		}

		@Override
		public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction)
		{
			return orientation == SwingConstants.VERTICAL ? visibleRect.height : visibleRect.width;
		}

		@Override
		public boolean getScrollableTracksViewportWidth()
		{
			return true;   // la largeur s'adapte à la fenêtre
		}

		@Override
		public boolean getScrollableTracksViewportHeight()
		{
			return false;  // la hauteur reste libre, d'où le scroll vertical
		}
	}

	private static class PanelSection extends JPanel
	{
		private final JToggleButton bouton;
		private final Component contenu;
		

		private PanelSection(String titre, Component contenu)
		{
			this.setLayout(new BorderLayout());
			this.bouton = new JToggleButton("▾ " + titre, true);
			this.bouton.setHorizontalAlignment(SwingConstants.LEFT);
			this.bouton.setFocusPainted(false);
			this.contenu = contenu;
			this.add(this.bouton, BorderLayout.NORTH);
			this.add(this.contenu, BorderLayout.CENTER);
			this.bouton.addActionListener(e -> this.setOuverte(this.bouton.isSelected(), titre));
			this.bouton.addItemListener(e -> this.setOuverte(this.bouton.isSelected(), titre));
		}

		private void setOuverte(boolean ouverte, String titre)
		{
			this.contenu.setVisible(ouverte);
			this.bouton.setText((ouverte ? "▾ " : "▸ ") + titre);
			this.revalidate();
			this.repaint();
			Container parent = this.getParent();
			if (parent != null)
			{
				parent.revalidate();
				parent.repaint();
			}
		}
	}
}
