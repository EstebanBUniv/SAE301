package source.ihm;

import source.Controleur;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseWheelEvent;
import java.awt.event.MouseWheelListener;
import java.io.File;
import java.nio.file.Path;
import java.util.Locale;

import javax.swing.*;

import source.ihm.panel.*;


public class FramePrincipale extends JFrame implements ActionListener, MouseWheelListener
{
	private Controleur ctrl;

	private PanelDiagramme panelDiagramme;
	private PanelInfos     panelInfos;
	private PanelModif     panelModif;
	private PanelStyle     panelStyle;
	private PanelXML       panelXML;

	private JMenuBar menuBar;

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

	private JMenuItem itemCentrer;
	private JMenuItem itemZoomPlus;
	private JMenuItem itemZoomMoins;
	private JMenuItem itemDeplacer;
	private JMenuItem itemRechercher;
	private JMenuItem itemVueXML;

	private JMenuItem itemRemplacer;
	private JMenuItem itemDeplacerObjet;
	private JMenuItem itemSelectionner;
	private JMenuItem itemCreer;
	private JMenuItem itemSupprimer;
	private JMenuItem itemModifier;
	private JMenuItem itemCopier;
	private JMenuItem itemColler;
	private JMenuItem itemCouper;

	private JMenuItem itemManuelUtilisateur;
	private JMenuItem itemManuelRaccourci;

	private JScrollPane scroll;

	public FramePrincipale(Controleur ctrl)
	{
		this.ctrl = ctrl;
		this.setLayout(new BorderLayout());


		this.setTitle("Générateur de diagrammes de classes UML");
		this.setSize(1250, 750);


		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.panelDiagramme = new PanelDiagramme(this.ctrl, this);
		this.scroll         = new JScrollPane(this.panelDiagramme);
		this.panelInfos     = new PanelInfos(this);

		this.panelModif     = new PanelModif(this.ctrl);
		this.panelStyle     = new PanelStyle();
		this.panelXML       = new PanelXML();

		this.menuBar = new JMenuBar();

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

		this.itemCentrer    = new JMenuItem("Centrer");
		this.itemZoomPlus   = new JMenuItem("Zoom +");
		this.itemZoomMoins  = new JMenuItem("Zoom -");
		this.itemDeplacer   = new JMenuItem("Déplacer");
		this.itemRechercher = new JMenuItem("Rechercher");
		this.itemVueXML     = new JMenuItem("Vue XML");

		this.itemRemplacer     = new JMenuItem("Remplacer");
		this.itemDeplacerObjet = new JMenuItem("Déplacer l'objet");
		this.itemSelectionner  = new JMenuItem("Sélectionner");
		this.itemCreer         = new JMenuItem("Créer");
		this.itemSupprimer     = new JMenuItem("Supprimer");
		this.itemModifier      = new JMenuItem("Modifier");
		this.itemCopier        = new JMenuItem("Copier");
		this.itemColler        = new JMenuItem("Coller");
		this.itemCouper        = new JMenuItem("Couper");

		this.itemManuelUtilisateur = new JMenuItem("Manuel Utilisateur");
		this.itemManuelRaccourci   = new JMenuItem("Manuel Raccourci");

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.sousMenuExporter.add(this.itemExporterPDF);
		this.sousMenuExporter.add(this.itemExporterXML);

		this.menuFichier.add(this.itemOuvrir);
		this.menuFichier.add(this.itemEnregistrer);
		this.menuFichier.add(this.itemEnregistrerSous);
		this.menuFichier.add(this.sousMenuExporter);

		this.menuAffichage.add(this.itemCentrer);
		this.menuAffichage.add(this.itemZoomPlus);
		this.menuAffichage.add(this.itemZoomMoins);
		this.menuAffichage.add(this.itemDeplacer);
		this.menuAffichage.add(this.itemRechercher);
		this.menuAffichage.add(this.itemVueXML);

		this.menuEditer.add(this.itemRemplacer);
		this.menuEditer.add(this.itemDeplacerObjet);
		this.menuEditer.add(this.itemSelectionner);
		this.menuEditer.add(this.itemCreer);
		this.menuEditer.add(this.itemSupprimer);
		this.menuEditer.add(this.itemModifier);
		this.menuEditer.add(this.itemCopier);
		this.menuEditer.add(this.itemColler);
		this.menuEditer.add(this.itemCouper);

		this.menuAide.add(this.itemManuelUtilisateur);
		this.menuAide.add(this.itemManuelRaccourci);

		this.menuBar.add(menuFichier);
		this.menuBar.add(menuAffichage);
		this.menuBar.add(menuEditer);
		this.menuBar.add(menuAide);

		this.setJMenuBar(menuBar);

		this.add(scroll, BorderLayout.CENTER);
		this.add(this.panelInfos    , BorderLayout.SOUTH );
		this.add(this.panelModif    , BorderLayout.EAST  );
		this.add(this.panelStyle    , BorderLayout.NORTH );
		this.add(this.panelXML      , BorderLayout.WEST  );

		/*---------------------------*/
		/* Activation des composants */
		/*---------------------------*/

		this.itemOuvrir.addActionListener(this);
		this.itemEnregistrer.addActionListener(this);
		this.itemEnregistrerSous.addActionListener(this);

		this.itemExporterPDF.addActionListener(this);
		this.itemExporterXML.addActionListener(this);

		this.itemCentrer   .addActionListener(this);
		this.itemZoomPlus  .addActionListener(this);
		this.itemZoomMoins .addActionListener(this);
		this.itemDeplacer  .addActionListener(this);
		this.itemRechercher.addActionListener(this);
		this.itemVueXML    .addActionListener(this);

		this.itemRemplacer    .addActionListener(this);
		this.itemDeplacerObjet.addActionListener(this);
		this.itemSelectionner .addActionListener(this);
		this.itemCreer        .addActionListener(this);
		this.itemSupprimer    .addActionListener(this);
		this.itemModifier     .addActionListener(this);
		this.itemCopier       .addActionListener(this);
		this.itemColler       .addActionListener(this);
		this.itemCouper       .addActionListener(this);

		this.itemManuelUtilisateur.addActionListener(this);
		this.itemManuelRaccourci.addActionListener(this);

		this.scroll.setWheelScrollingEnabled(false);
		this.scroll.addMouseWheelListener(this);

		this.setVisible(true);
	}

	public void mouseWheelMoved(MouseWheelEvent e)
	{
		this.panelInfos.modifierZoom(-10 * e.getWheelRotation());
		e.consume();
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == this.itemOuvrir)
		{
			JFileChooser.setDefaultLocale( Locale.FRANCE );
			JFileChooser explorateur = new JFileChooser( new File(".") );

			int resultat = explorateur.showOpenDialog(null);

			if (resultat == JFileChooser.APPROVE_OPTION)
			{
				File fichier = explorateur.getSelectedFile();

				Path chemin = Path.of("").toAbsolutePath().relativize(fichier.toPath().toAbsolutePath());

				this.ctrl.ouvrirFichier(fichier.getName());
				System.out.println(chemin.toString());
			}
		}
		else if (e.getSource() == this.itemZoomPlus)
			this.panelInfos.modifierZoom(25);
		else if (e.getSource() == this.itemZoomMoins)
			this.panelInfos.modifierZoom(-25);
	}

	public void setInfoClasse(int indiceClasseSelectionne)
	{
		this.panelInfos.setCoord(this.ctrl.getPosXClasse(indiceClasseSelectionne), this.ctrl.getPosYClasse(indiceClasseSelectionne));
	}

	public void setZoom(int zoom)
	{
		this.panelDiagramme.setZoom(zoom);
	}
}
