package source.ihm;

import source.Controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.Locale;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.InputEvent;
import java.util.ArrayList;
import java.util.Arrays;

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

	private JMenuItem itemZoomPlus;
	private JMenuItem itemZoomMoins;
	private JMenuItem itemRechercher;
	private JMenuItem itemVueXML;

	private JMenuItem itemCreer;
	private JMenuItem itemSupprimer;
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

		this.itemZoomPlus   = new JMenuItem("Zoom +");
		this.itemZoomMoins  = new JMenuItem("Zoom -");
		this.itemRechercher = new JMenuItem("Rechercher");
		this.itemVueXML     = new JMenuItem("Vue XML");
		this.itemAnnuler    = new JMenuItem("Annuler");
		this.itemRetablir   = new JMenuItem("Rétablir");

		this.itemCreer           = new JMenuItem("Créer une classe");
		this.itemSupprimer       = new JMenuItem("Supprimer");
		this.itemDispositionAuto = new JMenuItem("Disposition automatique");



		this.itemManuelUtilisateur = new JMenuItem("Manuel Utilisateur");
		this.itemManuelRaccourcis  = new JMenuItem("Manuel Raccourcis");

		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/

		this.sousMenuExporter.add(this.itemExporterPDF);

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

		this.itemZoomPlus  .addActionListener(this);
		this.itemZoomMoins .addActionListener(this);
		this.itemRechercher.addActionListener(this);
		this.itemVueXML    .addActionListener(this);


		this.itemCreer        .addActionListener(this);
		this.itemSupprimer    .addActionListener(this);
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
		this.itemCreer          .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_N     , InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK ) );
		this.itemSupprimer      .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_DELETE, 0                                                      ) );
		this.itemDispositionAuto.setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_L     , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemAnnuler        .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_Z     , InputEvent.CTRL_DOWN_MASK                              ) );
		this.itemRetablir       .setAccelerator( KeyStroke.getKeyStroke( KeyEvent.VK_Y     , InputEvent.CTRL_DOWN_MASK                              ) );

	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == this.itemOuvrir)
		{
			if (!this.confirmerAbandon()) return;
			JFileChooser.setDefaultLocale(Locale.FRANCE);
			JFileChooser explorateur = new JFileChooser(new File("./../"));

			explorateur.setAcceptAllFileFilterUsed(false);
			explorateur.setFileFilter(new FileNameExtensionFilter("Fichier XML", "xml"));

			int resultat = explorateur.showOpenDialog(this.frame);

			if (resultat == JFileChooser.APPROVE_OPTION)
			{
				File fichier = explorateur.getSelectedFile();

				String nouveauNomFichier = fichier.getAbsolutePath();
				if (!this.ctrl.ouvrirFichier(nouveauNomFichier))
				{
					JOptionPane.showMessageDialog(this.frame, "Impossible de lire ce fichier XML : " + this.ctrl.getErreurOuverture());
					return;
				}

				this.nomFichier = nouveauNomFichier;
				this.frame.majTitre();

				// Lorsque qu'on change de diagramme donc fichier
				// le panel de modification deviens plus visible
				this.frame.reinitialiserVue();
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
			if (this.nomFichier == null) this.itemEnregistrerSous.doClick();
			else                         this.enregistrer(this.nomFichier);
		}
		else if (e.getSource() == this.itemEnregistrerSous)
		{
			JFileChooser explorateur = new JFileChooser(new File("./../"));
			explorateur.setFileFilter(new FileNameExtensionFilter("Fichier XML", "xml"));

			if (explorateur.showSaveDialog(this.frame) == JFileChooser.APPROVE_OPTION)
			{
				String chemin = explorateur.getSelectedFile().getPath();

				if (!chemin.toLowerCase().endsWith(".xml"))
					chemin += ".xml";

				if (new File(chemin).exists() && JOptionPane.showConfirmDialog(this.frame,
					"Ce fichier existe déjà. Voulez-vous le remplacer ?",
					"Enregistrer sous", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;

				if (this.enregistrer(chemin) && this.ctrl.estDtdManquante(chemin))
					this.proposerDtd(chemin);
			}
		}
		else if (e.getSource() == this.itemRechercher)
		{
			this.rechercher();
		}
		else if (e.getSource() == this.itemVueXML)
		{
			this.frame.basculerVueXML();
		}
		else if (e.getSource() == this.itemManuelRaccourcis)
		{
			new FrameRaccourcis(this);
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

	/* Renvoie true si le fichier a été enregistré */
	private boolean enregistrer(String chemin)
	{
		if (this.frame.aUnBrouillon() && JOptionPane.showConfirmDialog(this.frame,
			"Le texte XML modifié n'a pas été appliqué : il ne sera pas enregistré. Continuer ?",
			"Enregistrer", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return false;

		String erreur = this.ctrl.enregistrer(chemin);
		if (erreur != null)
		{
			JOptionPane.showMessageDialog(this.frame, erreur);
			return false;
		}

		this.nomFichier = chemin;
		this.frame.majTitre();
		return true;
	}

	private void proposerDtd(String chemin)
	{
		if (JOptionPane.showConfirmDialog(this.frame,
			"Le fichier diagramme.dtd n'est pas dans ce dossier. Voulez-vous l'y copier ?",
			"Enregistrer sous", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;

		String erreur = this.ctrl.copierDtd(chemin);
		if (erreur != null) JOptionPane.showMessageDialog(this.frame, erreur);
	}

	/* true si on peut continuer : rien à perdre, ou l'utilisateur accepte */
	public boolean confirmerAbandon()
	{
		return !this.ctrl.getEstModifie() && !this.frame.aUnBrouillon() || JOptionPane.showConfirmDialog(this.frame,
			"Des modifications ne sont pas enregistrées. Continuer sans enregistrer ?",
			"Modifications non enregistrées", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
	}

	/* Cherche une classe, un attribut, une méthode ou un paramètre, puis le sélectionne */
	private void rechercher()
	{
		String texte = JOptionPane.showInputDialog(this.frame, "Classe, attribut, méthode ou paramètre :");
		if (texte == null || texte.isBlank()) return;

		ArrayList<int[]> resultats = this.ctrl.rechercher(texte.strip());
		if (resultats.isEmpty())
		{
			JOptionPane.showMessageDialog(this.frame, "Aucun résultat.");
			return;
		}

		int num = 0;
		if (resultats.size() > 1)
		{
			String[] libelles = new String[resultats.size()];
			for (int i = 0; i < libelles.length; i++)
				libelles[i] = (i + 1) + ". " + this.ctrl.getLibelleResultat(resultats.get(i));

			Object choix = JOptionPane.showInputDialog(this.frame, libelles.length + " résultats :", "Rechercher",
			                                           JOptionPane.QUESTION_MESSAGE, null, libelles, libelles[0]);
			if (choix == null) return;

			num = Arrays.asList(libelles).indexOf(choix);
		}

		int[] resultat = resultats.get(num);
		this.frame.selectionnerClasse(resultat[0]);
		if (resultat[1] != -1) this.frame.selectionnerMembre(resultat[1], resultat[2]);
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
