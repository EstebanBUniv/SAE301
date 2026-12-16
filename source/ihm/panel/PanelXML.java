package source.ihm.panel;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.Objects;
import javax.swing.*;

import java.awt.event.ActionEvent;
import javax.swing.undo.UndoManager;

import source.Controleur;
import source.ihm.FramePrincipale;

public class PanelXML extends JPanel
{
	private final Controleur ctrl;
	private final FramePrincipale frameMere;
	private final JTextArea txtFichier = new JTextArea();
	private final JTextArea txtArbo = new JTextArea();
	private final JPanel contenu = new JPanel(new BorderLayout());
	private final JScrollPane scrollFichier = new JScrollPane(this.txtFichier);
	private final JScrollPane scrollArbo = new JScrollPane(this.txtArbo);
	private final JButton btnOuvrir = new JButton(">");
	private final JButton btnVue = new JButton("Vue arbo");
	private final JButton btnAppliquer = new JButton("Appliquer");
	private String xmlBase;
	private boolean modeArbre;
	
	private final UndoManager frappes = new UndoManager();

	public PanelXML(FramePrincipale frameMere, Controleur ctrl)
	{
		super(new BorderLayout());
		this.ctrl = ctrl;
		this.frameMere = frameMere;
		this.txtArbo.setEditable(false);

		JButton btnRecharger = new JButton("Recharger");
		JPanel boutons = new JPanel(new GridLayout(1, 3));
		boutons.add(this.btnVue);
		boutons.add(this.btnAppliquer);
		boutons.add(btnRecharger);

		this.contenu.setPreferredSize(new Dimension(350, 0));
		this.contenu.add(boutons, BorderLayout.NORTH);
		this.contenu.add(this.scrollFichier, BorderLayout.CENTER);
		this.contenu.setVisible(false);

		this.add(this.contenu, BorderLayout.CENTER);
		this.add(this.btnOuvrir, BorderLayout.EAST);

		this.btnOuvrir.addActionListener(e -> this.basculerVueXML());
		this.btnVue.addActionListener(e -> this.changerVue());
		this.btnAppliquer.addActionListener(e -> this.appliquer());
		
		/* Ctrl+Z dans le texte annule la frappe, pas le diagramme */
		this.txtFichier.getDocument().addUndoableEditListener(this.frappes);
		this.txtFichier.getInputMap().put(KeyStroke.getKeyStroke("ctrl Z"), "annuler");
		this.txtFichier.getActionMap().put("annuler", new AbstractAction()
		{
			public void actionPerformed(ActionEvent e) { if (frappes.canUndo()) frappes.undo(); }
		});
		
		this.txtFichier.getInputMap().put(KeyStroke.getKeyStroke("ctrl Y"), "retablir");
		this.txtFichier.getActionMap().put("retablir", new AbstractAction()
		{
			public void actionPerformed(ActionEvent e) { if (frappes.canRedo()) frappes.redo(); }
		});
		
		btnRecharger.addActionListener(e ->
		{
			if (!this.aUnBrouillon() || JOptionPane.showConfirmDialog(this,
				"Abandonner le brouillon XML ?", "Recharger",
				JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION)
			{
				this.chargerTexte(this.ctrl.getXmlEdition());
			}
		});
	}

	public boolean aUnBrouillon()
	{
		return this.xmlBase != null && !this.xmlBase.equals(this.txtFichier.getText());
	}

	private void chargerTexte(String xml)
	{
		this.txtFichier.setText(xml == null ? "" : xml);
		this.frappes.discardAllEdits();
		this.txtFichier.setCaretPosition(0);
		this.xmlBase = xml == null ? null : this.txtFichier.getText();
		this.btnAppliquer.setEnabled(xml != null && !this.modeArbre);
	}

	public void rafraichir()
	{
		if (!this.contenu.isVisible()) return;

		if (!this.aUnBrouillon())
		{
			String xml = this.ctrl.getXmlEdition();
			if (!Objects.equals(xml, this.xmlBase))
				this.chargerTexte(xml);
		}

		if (this.modeArbre)
			this.txtArbo.setText(this.ctrl.getArbo());
	}

	private void appliquer()
	{
		if (!Objects.equals(this.xmlBase, this.ctrl.getXmlEdition()))
		{
			JOptionPane.showMessageDialog(this,
				"Le diagramme a changé depuis le chargement du brouillon. "
				+ "Copie tes modifications avant de cliquer sur Recharger.");
			return;
		}

		if (!this.aUnBrouillon()) return;

		String erreur = this.ctrl.appliquerXml(this.txtFichier.getText());
		if (erreur != null)
			JOptionPane.showMessageDialog(this, erreur);
		else
			this.chargerTexte(this.ctrl.getXmlEdition());
	}

	private void changerVue()
	{
			this.contenu.remove(this.modeArbre ? this.scrollArbo : this.scrollFichier);
			this.modeArbre = !this.modeArbre;
			this.contenu.add(this.modeArbre ? this.scrollArbo : this.scrollFichier,
							 BorderLayout.CENTER);
			this.btnVue.setText(this.modeArbre ? "Vue XML" : "Vue arbo");
			this.btnAppliquer.setEnabled(!this.modeArbre && this.xmlBase != null);

			this.rafraichir();
			this.contenu.revalidate();
			this.contenu.repaint();
	}

	public void recharger() { this.chargerTexte(this.ctrl.getXmlEdition()); }

	public void basculerVueXML()
	{
			if (!this.contenu.isVisible() && this.ctrl.getXmlEdition() == null) return;

			boolean ouvrir = !this.contenu.isVisible();
			this.contenu.setVisible(ouvrir);
			this.btnOuvrir.setText(ouvrir ? "<" : ">");
			this.rafraichir();
			this.revalidate();
			this.repaint();
			this.frameMere.majTaillePanelXML();
	}
}
