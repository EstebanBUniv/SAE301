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

	private JMenuItem itemRemplacer;
	private JMenuItem itemCreer;
	private JMenuItem itemSupprimer;
	private JMenuItem itemCopier;
	private JMenuItem itemColler;
	private JMenuItem itemCouper;

	private JMenuItem itemManuelUtilisateur;
	private JMenuItem itemManuelRaccourci;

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

		this.itemRemplacer     = new JMenuItem("Remplacer");
		this.itemCreer         = new JMenuItem("Créer");
		this.itemSupprimer     = new JMenuItem("Supprimer");
		this.itemCopier        = new JMenuItem("Copier");
		this.itemColler        = new JMenuItem("Coller");
		this.itemCouper        = new JMenuItem("Couper");

		this.itemManuelUtilisateur = new JMenuItem("Manuel Utilisateur");
		this.itemManuelRaccourci    = new JMenuItem("Manuel Raccourci");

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

		this.menuEditer.add(this.itemRemplacer);
		this.menuEditer.add(this.itemCreer);
		this.menuEditer.add(this.itemSupprimer);
		this.menuEditer.add(this.itemCopier);
		this.menuEditer.add(this.itemColler);
		this.menuEditer.add(this.itemCouper);

		this.menuAide.add(this.itemManuelUtilisateur);
		this.menuAide.add(this.itemManuelRaccourci);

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

		this.itemRemplacer    .addActionListener(this);
		this.itemCreer        .addActionListener(this);
		this.itemSupprimer    .addActionListener(this);
		this.itemCopier       .addActionListener(this);
		this.itemColler       .addActionListener(this);
		this.itemCouper       .addActionListener(this);

		this.itemManuelUtilisateur.addActionListener(this);
		this.itemManuelRaccourci  .addActionListener(this);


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
		this.itemRemplacer.setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_R       , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemCreer    .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_N       , InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK ) );
		this.itemSupprimer.setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_DELETE  , 0                                                      ) );
		this.itemCopier   .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_C       , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemColler   .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_V       , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemCouper   .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_X       , InputEvent.CTRL_DOWN_MASK                              ) );

	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == this.itemOuvrir)
		{
			JFileChooser.setDefaultLocale(Locale.FRANCE);
			JFileChooser explorateur = new JFileChooser(new File("./../"));

			int resultat = explorateur.showOpenDialog(this.frame);

			if (resultat == JFileChooser.APPROVE_OPTION)
			{
				File fichier = explorateur.getSelectedFile();

				Path chemin = Path.of("").toAbsolutePath().relativize(fichier.toPath().toAbsolutePath());

				this.nomFichier = chemin.toString();
				this.ctrl.ouvrirFichier(nomFichier);
			}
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
	}

	public String getFichier()
	{
		return this.nomFichier;
	}
}
