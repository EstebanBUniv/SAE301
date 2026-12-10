package source.ihm;

import java.awt.GridLayout;
import java.awt.event.KeyEvent;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.KeyStroke;

public class FrameRaccourcis extends JFrame
{

	public FrameRaccourcis(JMenuItem[] items, String[] libelles)
	{
		this.setTitle("Manuel des raccourcis");
		this.setSize(1000, 650);
		this.setLayout(new GridLayout(0, 1));
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

		for (int i = 0; i < items.length; i++)
		{
			String raccourci = formaterRaccourci(items[i].getAccelerator());
			this.add(new JLabel(libelles[i] + " : " + raccourci));
		}

		this.setLocationRelativeTo(null);
		this.setVisible(true);
  }

	private static String formaterRaccourci(KeyStroke raccourci)
	{
		if (raccourci == null) return "";

		String mod    = KeyEvent.getModifiersExText(raccourci.getModifiers());
		String touche = KeyEvent.getKeyText(raccourci.getKeyCode());
		return mod.isEmpty() ? touche : mod + "+" + touche;
	}
}
