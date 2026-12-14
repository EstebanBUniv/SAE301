package source.ihm;

import source.Controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.Path;
import java.util.Locale;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.InputEvent;

public class ToolBar extends JMenuBar implements ActionListener
{
	private Controleur ctrl;
	private FramePrincipale frame;

	private JMenu menuFichier;
	private JMenu menuAffichage;
	private JMenu menuEditer;
	private JMenu menuAide;

	private JMenuItem itemOuvrir;
	private JMenuItem itemEnregistrer;
	private JMenuItem itemEnregistrerSous;
	private JMenu     sousMenuExporter;
	private JMenuItem itemExporterPDF;
	private JMenuItem itemExporterXML;

	private JMenuItem itemZoomPlus;
	private JMenuItem itemZoomMoins;
	private JMenuItem itemRechercher;
	private JMenuItem itemVueXML;

	private JMenuItem itemCreer;
	private JMenuItem itemSupprimer;
	private JMenuItem itemCopier;
	private JMenuItem itemColler;
	private JMenuItem itemCouper;
	private JMenuItem itemDispositionAuto;
	private JMenuItem itemAnnuler;
	private JMenuItem itemRetablir;

	private JMenuItem itemManuelUtilisateur;
	private JMenuItem itemManuelRaccourcis;


	private String nomFichier;

	public ToolBar(Controleur ctrl, FramePrincipale frame)
	{
		this.ctrl  = ctrl;
		this.frame = frame;

		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.menuFichier   = new JMenu("Fichier");
		this.menuAffichage = new JMenu("Affichage");
		this.menuEditer    = new JMenu("Éditer");
		this.menuAide      = new JMenu("Aide");

		this.itemOuvrir          = new JMenuItem("Ouvrir");
		this.itemEnregistrer     = new JMenuItem("Enregistrer");
		this.itemEnregistrerSous = new JMenuItem("Enregistrer sous");

		this.sousMenuExporter = new JMenu("Exporter");
		this.itemExporterPDF  = new JMenuItem("PDF");
		this.itemExporterXML  = new JMenuItem("XML");

		this.itemZoomPlus   = new JMenuItem("Zoom +");
		this.itemZoomMoins  = new JMenuItem("Zoom -");
		this.itemRechercher = new JMenuItem("Rechercher");
		this.itemVueXML     = new JMenuItem("Vue XML");
		this.itemAnnuler  = new JMenuItem("Annuler");
		this.itemRetablir = new JMenuItem("Rétablir");

		this.itemCreer         = new JMenuItem("Créer une classe");
		this.itemSupprimer     = new JMenuItem("Supprimer");
		this.itemCopier        = new JMenuItem("Copier");
		this.itemColler        = new JMenuItem("Coller");
		this.itemCouper        = new JMenuItem("Couper");
		this.itemDispositionAuto = new JMenuItem("Disposition automatique");



		this.itemManuelUtilisateur = new JMenuItem("Manuel Utilisateur");
		this.itemManuelRaccourcis    = new JMenuItem("Manuel Raccourcis");

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.sousMenuExporter.add(this.itemExporterPDF);
		this.sousMenuExporter.add(this.itemExporterXML);

		this.menuFichier.add(this.itemOuvrir);
		this.menuFichier.add(this.itemEnregistrer);
		this.menuFichier.add(this.itemEnregistrerSous);
		this.menuFichier.add(this.sousMenuExporter);

		this.menuAffichage.add(this.itemZoomPlus);
		this.menuAffichage.add(this.itemZoomMoins);
		this.menuAffichage.add(this.itemRechercher);
		this.menuAffichage.add(this.itemVueXML);
		this.menuAffichage.add(this.itemDispositionAuto);
		this.menuEditer.add(this.itemAnnuler);
		this.menuEditer.add(this.itemRetablir);

		this.menuEditer.add(this.itemCreer);
		this.menuEditer.add(this.itemSupprimer);
		this.menuEditer.add(this.itemCopier);
		this.menuEditer.add(this.itemColler);
		this.menuEditer.add(this.itemCouper);

		this.menuAide.add(this.itemManuelUtilisateur);
		this.menuAide.add(this.itemManuelRaccourcis);

		this.add(this.menuFichier);
		this.add(this.menuAffichage);
		this.add(this.menuEditer);
		this.add(this.menuAide);

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.itemOuvrir         .addActionListener(this);
		this.itemEnregistrer    .addActionListener(this);
		this.itemEnregistrerSous.addActionListener(this);

		this.itemExporterPDF.addActionListener(this);
		this.itemExporterXML.addActionListener(this);

		this.itemZoomPlus  .addActionListener(this);
		this.itemZoomMoins .addActionListener(this);
		this.itemRechercher.addActionListener(this);
		this.itemVueXML    .addActionListener(this);
		

		this.itemCreer        .addActionListener(this);
		this.itemSupprimer    .addActionListener(this);
		this.itemCopier       .addActionListener(this);
		this.itemColler       .addActionListener(this);
		this.itemCouper       .addActionListener(this);
		this.itemDispositionAuto.addActionListener(this);
		this.itemAnnuler .addActionListener(this);
		this.itemRetablir.addActionListener(this);
		
		this.itemManuelUtilisateur.addActionListener(this);
		this.itemManuelRaccourcis  .addActionListener(this);


		// Espace fichier
		this.itemOuvrir         .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemEnregistrer    .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemEnregistrerSous.setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK ) );

		// Espace Affichage
		this.itemZoomPlus  .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_ADD     , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemZoomMoins .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_SUBTRACT, InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemRechercher.setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_F       , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemVueXML    .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_V       , InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK ) );

		// Espace Éditer
		this.itemCreer    .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_N       , InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK ) );
		this.itemSupprimer.setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_DELETE  , 0                                                      ) );
		this.itemCopier   .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_C       , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemColler   .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_V       , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemCouper   .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_X       , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemDispositionAuto.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK));
		this.itemAnnuler .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_Z, InputEvent.CTRL_DOWN_MASK ) );
		this.itemRetablir.setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_Y, InputEvent.CTRL_DOWN_MASK ) );
	
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == this.itemOuvrir)
		{
			JFileChooser.setDefaultLocale(Locale.FRANCE);
			JFileChooser explorateur = new JFileChooser(new File("./../"));

			explorateur.setAcceptAllFileFilterUsed(false);
			explorateur.setFileFilter(new FileNameExtensionFilter("Fichier XML", "xml"));

			int resultat = explorateur.showOpenDialog(this.frame);

			if (resultat == JFileChooser.APPROVE_OPTION)
			{
				File fichier = explorateur.getSelectedFile();

				Path chemin = Path.of("").toAbsolutePath().relativize(fichier.toPath().toAbsolutePath());

				String nouveauNomFichier = chemin.toString();
				if (!this.ctrl.ouvrirFichier(nouveauNomFichier))
				{
					JOptionPane.showMessageDialog(this.frame, "Impossible de lire ce fichier XML.");
					return;
				}

				this.nomFichier = nouveauNomFichier;

				// Lorsque qu'on change de diagramme donc fichier
				// le panel de modification deviens plus visible
				this.frame.reinitialiserTailles();
				this.frame.deselectionnerClasse();
			}
		}
		else if (e.getSource() == this.itemCreer)
		{
			String nom = JOptionPane.showInputDialog(this.frame, "Nom de la nouvelle classe :");
			if (nom == null) return;

			String erreur = this.ctrl.ajouterClasse(nom.strip());
			if (erreur != null)
				JOptionPane.showMessageDialog(this.frame, erreur);
		}
		else if (e.getSource() == this.itemZoomPlus)
		{
			this.frame.modifierZoom(25);
		}
		else if (e.getSource() == this.itemZoomMoins)
		{
			this.frame.modifierZoom(-25);
		}
		else if(e.getSource() == this.itemEnregistrer)
		{
			if (nomFichier != null)
				this.ctrl.Enregistrer(nomFichier);
		}
		else if (e.getSource() == this.itemEnregistrerSous)
		{
			JFileChooser explorateur = new JFileChooser(new File("./../"));
			explorateur.setFileFilter(new FileNameExtensionFilter("Fichier XML", "xml"));

			if (explorateur.showSaveDialog(this.frame) == JFileChooser.APPROVE_OPTION)
			{
				String chemin = explorateur.getSelectedFile().getPath();

				if (!chemin.endsWith(".xml"))
					chemin += ".xml";

				this.nomFichier = chemin;
				this.ctrl.Enregistrer(this.nomFichier);
			}
		}
		else if (e.getSource() == this.itemRechercher)
		{
			String nom = JOptionPane.showInputDialog(this.frame, "Nom de la classe :");
			if (nom == null || nom.isBlank()) return;

			nom = nom.strip();
			for (int i = 0; i < this.ctrl.getNbClasses(); i++)
			{
				if (this.ctrl.getNomClasse(i).equalsIgnoreCase(nom))
				{
					this.frame.selectionnerClasse(i);
					return;
				}
			}

			JOptionPane.showMessageDialog(this.frame, "Aucune classe trouvée.");
		}
		else if (e.getSource() == this.itemVueXML)
		{
			this.frame.basculerVueXML();
		}
		else if (e.getSource() == this.itemManuelRaccourcis)
		{
			new FrameRaccourcis(new JMenuItem[] {
				this.itemOuvrir,
				this.itemEnregistrer,
				this.itemEnregistrerSous,
				this.itemZoomPlus,
				this.itemZoomMoins,
				this.itemRechercher,
				this.itemVueXML,
				this.itemCreer,
				this.itemSupprimer,
				this.itemCopier,
				this.itemColler,
				this.itemCouper
			},
			new String[] {
				"Ouvrir un fichier UML",
				"Enregistrer le diagramme actuel",
				"Enregistrer le diagramme sous un autre nom",
				"Zoomer Plus",
				"Zoomer Moins",
				"Faire une recherche",
				"Accéder à la vue XML",
				"Créer une classe",
				"Supprimer une classe",
				"Copier une classe",
				"Coller une classe",
				"Couper une classe"
			});
		}
		else if (e.getSource() == this.itemDispositionAuto)
		{
			this.frame.positionnerAutomatiquement();
		}
		else if (e.getSource() == this.itemExporterPDF)
		{
			this.exporterPDF();
		}
		else if (e.getSource() == this.itemAnnuler)
		{
			this.ctrl.retour();
		}
		else if (e.getSource() == this.itemRetablir)
		{
			this.ctrl.avance();
		}
		else if (e.getSource() == this.itemSupprimer)
		{
			this.frame.supprimerClasse();
		}
	}

	public String getFichier()
	{
		return this.nomFichier;
	}
	
	private void exporterPDF()
	{
		if (this.ctrl.getNbClasses() == 0)
		{
			JOptionPane.showMessageDialog(this.frame, "Aucun diagramme à exporter.");
			return;
		}

		JFileChooser explorateur = new JFileChooser(new File("./../"));
		explorateur.setAcceptAllFileFilterUsed(false);
		explorateur.setFileFilter(new FileNameExtensionFilter("Fichier PDF", "pdf"));

		if (explorateur.showSaveDialog(this.frame) != JFileChooser.APPROVE_OPTION) return;

		String chemin = explorateur.getSelectedFile().getAbsolutePath();

		if (!chemin.toLowerCase(Locale.ROOT).endsWith(".pdf"))
			chemin += ".pdf";

		File fichier = new File(chemin);

		if (fichier.exists())
		{
			int reponse = JOptionPane.showConfirmDialog(this.frame,
			                                            fichier.getName() + " existe déjà. Voulez-vous le remplacer ?",
			                                            "Exporter en PDF",
			                                            JOptionPane.YES_NO_OPTION);
			if (reponse != JOptionPane.YES_OPTION) return;
		}

		String erreur = this.frame.exporterPDF(chemin);

		if (erreur == null)
			JOptionPane.showMessageDialog(this.frame, "Diagramme exporté dans " + fichier.getName());
		else
			JOptionPane.showMessageDialog(this.frame, erreur, "Exporter en PDF", JOptionPane.ERROR_MESSAGE);
	}
}
