package source.metier.lectureEcriture;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.zip.DeflaterOutputStream;

/*-----------------------------------------------------------------------*/
/* Ecriture d'un fichier PDF d'une page qui contient l'image du diagramme */
/* Le PDF est construit à la main (PDF 1.4), sans bibliothèque.          */
/*-----------------------------------------------------------------------*/

public class EcriturePDF
{
	/* Renvoie null si tout s'est bien passé, sinon le message d'erreur */
	public static String ecrirePDF(String nomFichier, int largeurImage, int hauteurImage, int[] pixels,
	                               int largeurPage, int hauteurPage)
	{
		if (pixels == null || largeurImage <= 0 || hauteurImage <= 0 || pixels.length != largeurImage * hauteurImage)
			return "L'image du diagramme est invalide.";

		try
		{
			byte[] image  = EcriturePDF.compresserPixels(pixels, largeurImage, hauteurImage);
			String dessin = "q " + largeurPage + " 0 0 " + hauteurPage + " 0 0 cm /Im0 Do Q";

			ByteArrayOutputStream pdf      = new ByteArrayOutputStream();
			long[]                position = new long[6];

			EcriturePDF.ecrire(pdf, "%PDF-1.4\n%\u00E2\u00E3\u00CF\u00D3\n");

			position[1] = pdf.size();
			EcriturePDF.ecrire(pdf, "1 0 obj\n<< /Type /Catalog /Pages 2 0 R >>\nendobj\n");

			position[2] = pdf.size();
			EcriturePDF.ecrire(pdf, "2 0 obj\n<< /Type /Pages /Kids [3 0 R] /Count 1 >>\nendobj\n");

			position[3] = pdf.size();
			EcriturePDF.ecrire(pdf, "3 0 obj\n<< /Type /Page /Parent 2 0 R"
			                      + " /MediaBox [0 0 " + largeurPage + " " + hauteurPage + "]"
			                      + " /Resources << /XObject << /Im0 4 0 R >> >>"
			                      + " /Contents 5 0 R >>\nendobj\n");

			position[4] = pdf.size();
			EcriturePDF.ecrire(pdf, "4 0 obj\n<< /Type /XObject /Subtype /Image"
			                      + " /Width " + largeurImage + " /Height " + hauteurImage
			                      + " /ColorSpace /DeviceRGB /BitsPerComponent 8"
			                      + " /Filter /FlateDecode /Length " + image.length + " >>\nstream\n");
			pdf.write(image);
			EcriturePDF.ecrire(pdf, "\nendstream\nendobj\n");

			position[5] = pdf.size();
			EcriturePDF.ecrire(pdf, "5 0 obj\n<< /Length " + dessin.length() + " >>\nstream\n"
			                      + dessin + "\nendstream\nendobj\n");

			// Table des positions des objets puis fin du fichier
			long debutTable = pdf.size();
			EcriturePDF.ecrire(pdf, "xref\n0 6\n0000000000 65535 f \n");

			for (int i = 1; i <= 5; i++)
				EcriturePDF.ecrire(pdf, String.format("%010d 00000 n \n", position[i]));

			EcriturePDF.ecrire(pdf, "trailer\n<< /Size 6 /Root 1 0 R >>\nstartxref\n" + debutTable + "\n%%EOF\n");

			try (FileOutputStream fichier = new FileOutputStream(nomFichier))
			{
				pdf.writeTo(fichier);
			}

			return null;
		}
		catch (IOException e)
		{
			return "Impossible d'écrire le fichier PDF : " + e.getMessage();
		}
	}

	/* Transforme les pixels 0xRRGGBB en octets R, V, B et les compresse */
	private static byte[] compresserPixels(int[] pixels, int largeur, int hauteur) throws IOException
	{
		ByteArrayOutputStream resultat = new ByteArrayOutputStream();
		byte[]                ligne    = new byte[largeur * 3];

		try (DeflaterOutputStream compression = new DeflaterOutputStream(resultat))
		{
			for (int y = 0; y < hauteur; y++)
			{
				for (int x = 0; x < largeur; x++)
				{
					int rvb = pixels[y * largeur + x];

					ligne[x * 3    ] = (byte) (rvb >> 16);
					ligne[x * 3 + 1] = (byte) (rvb >> 8 );
					ligne[x * 3 + 2] = (byte)  rvb;
				}

				compression.write(ligne);
			}
		}

		return resultat.toByteArray();
	}

	private static void ecrire(ByteArrayOutputStream pdf, String texte)
	{
		pdf.writeBytes(texte.getBytes(StandardCharsets.ISO_8859_1));
	}
}
