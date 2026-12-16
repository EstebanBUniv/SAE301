package source.ihm.panel.edition;

import java.awt.Image;
import java.net.URL;
import javax.swing.Icon;
import javax.swing.ImageIcon;

final class Icones
{
	static final Icon PLUS = charger("plus.png", 16);
	static final Icon MOINS = charger("minus.png", 16);
	static final Icon OEIL = charger("eye.png", 16);
	static final Icon OEIL_BARRE = charger("eye-off.png", 16);
	static final Icon OEIL_DOUBLE = charger("eye-double.png", 24);
	static final Icon OEIL_DOUBLE_BARRE = charger("eye-off-double.png", 24);

	private Icones() {}

	private static Icon charger(String fichier, int largeur)
	{
		URL url = Icones.class.getResource("/icons/" + fichier);
		if (url == null) return null;

		Image image = new ImageIcon(url).getImage();
		return new ImageIcon(image.getScaledInstance(largeur, -1, Image.SCALE_SMOOTH));
	}
}
