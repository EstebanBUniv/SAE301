package source.ihm.panel;

import source.Controleur;
import source.ihm.FramePrincipale;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.BorderLayout;
import java.awt.Label;
import java.awt.event.ActionEvent;
import javax.swing.JTextArea;
import javax.swing.JScrollPane;

import java.awt.Font;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;


public class PanelXML extends JPanel implements ActionListener
{
	private boolean visibiliteViaRaccourcis = false;

	private JButton btnOuvrirXML;
	private JTextArea txtFichier;
	private boolean afficher;
	private Controleur ctrl;
	private FramePrincipale frameMere;
	private JScrollPane scrollFichier;

	public PanelXML(FramePrincipale frameMere, Controleur ctrl)
	{
		this.setLayout(new BorderLayout());
		this.ctrl = ctrl;
		this.frameMere = frameMere;



		/*-------------------------*/
		/* Création des composants */
		/*-------------------------*/

		this.btnOuvrirXML = new JButton(">");
		this.txtFichier = new JTextArea();
		this.afficher = false;



		/*-------------------------*/
		/* Ajout des composants    */
		/*-------------------------*/


		this.scrollFichier = new JScrollPane(this.txtFichier);
		
		this.add(this.scrollFichier, BorderLayout.CENTER);
		
		this.add(this.btnOuvrirXML, BorderLayout.EAST);

		this.btnOuvrirXML.addActionListener(this);

		this.setVisible(true);
	}

	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == this.btnOuvrirXML)
		{
			if (this.frameMere.getFichier() == null) return;

			if (this.afficher)
			{
				this.scrollFichier.setPreferredSize(new java.awt.Dimension(0, 0));
				this.btnOuvrirXML.setText(">");
			}
			else
			{
				try
				{
					this.txtFichier.setText(Files.readString(Path.of(this.frameMere.getFichier())));
				}
				catch(IOException ex){ this.txtFichier.setText("Erreur"); }

				this.txtFichier.setCaretPosition(0);
				this.btnOuvrirXML.setText("<");
				this.scrollFichier.setPreferredSize(new java.awt.Dimension(350, 0));
			}

			this.afficher = !this.afficher;
			this.revalidate();
			this.repaint();
			this.frameMere.majTaillePanelXML();
		}
	}

	public void basculerVueXML()
	{
		if (this.visibiliteViaRaccourcis == false)
		{
			this.btnOuvrirXML.doClick(0);
			this.visibiliteViaRaccourcis = true;
		}
		else
		{
			this.btnOuvrirXML.doClick(1);
			this.visibiliteViaRaccourcis = false;
		}
	}

	/*
public String getFichier()
	{
		if (this.toolBar != null)
			return this.toolBar.getFichier();
		return null;
	}
	*/
}
