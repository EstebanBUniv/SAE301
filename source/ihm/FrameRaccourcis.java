package source.ihm;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;

public class FrameRaccourcis extends JFrame
{
	public FrameRaccourcis(JMenuBar barreMenus)
	{
		super("Raccourcis clavier");
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		JPanel contenu = new JPanel();

		contenu.setLayout(new BoxLayout(contenu, BoxLayout.Y_AXIS));
		contenu.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

		for (int i = 0; i < barreMenus.getMenuCount(); i++)
		{
			JMenu menu = barreMenus.getMenu(i);
			if (menu == null)
				continue;

			JPanel groupe = new JPanel(new GridLayout(0, 2, 12, 6));
			groupe.setBorder(BorderFactory.createTitledBorder(menu.getText()));

			ajouterRaccourcis(groupe, menu);

			if (groupe.getComponentCount() > 0)
				contenu.add(groupe);
		}

		JScrollPane defilement = new JScrollPane(contenu);
		defilement.setBorder(BorderFactory.createEmptyBorder());
		defilement.setPreferredSize(new Dimension(460, 420));

		this.setContentPane(defilement);
		this.pack();
		this.setLocationRelativeTo(barreMenus);
		this.setVisible(true);
	}

	private void ajouterRaccourcis(JPanel groupe, JMenu menu)
	{
		for (int i = 0; i < menu.getItemCount(); i++)
		{
			JMenuItem item = menu.getItem(i);

			if (item instanceof JMenu)
			{
				this.ajouterRaccourcis(groupe, (JMenu) item);
			}
			else if (item != null && item.getAccelerator() != null)
			{
				JLabel action = new JLabel(item.getText());
				JLabel raccourci = new JLabel(formaterRaccourci(item.getAccelerator()));
				raccourci.setHorizontalAlignment(SwingConstants.RIGHT);

				groupe.add(action);
				groupe.add(raccourci);
			}
		}
	}

	private String formaterRaccourci(KeyStroke raccourci)
	{
		int modificateurs = raccourci.getModifiers();
		String texte = "";

		if ((modificateurs & InputEvent.CTRL_DOWN_MASK) != 0)
			texte += "Ctrl + ";
		if ((modificateurs & InputEvent.ALT_DOWN_MASK) != 0)
			texte += "Alt + ";
		if ((modificateurs & InputEvent.SHIFT_DOWN_MASK) != 0)
			texte += "Maj + ";
		if ((modificateurs & InputEvent.META_DOWN_MASK) != 0)
			texte += "Meta + ";
		if ((modificateurs & InputEvent.ALT_GRAPH_DOWN_MASK) != 0)
			texte += "Alt Gr + ";

		int touche = raccourci.getKeyCode();

		if (touche == KeyEvent.VK_ADD)
			return texte + "Pavé numérique (+)";
		if (touche == KeyEvent.VK_SUBTRACT)
			return texte + "Pavé numérique (−)";
		if (touche == KeyEvent.VK_DELETE)
			return texte + "Suppr";
		if (touche == KeyEvent.VK_UNDEFINED)
			return texte + raccourci.getKeyChar();

		return texte + KeyEvent.getKeyText(touche);
	}
}
