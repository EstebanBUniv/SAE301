import java.io.*;
import org.jdom2.*;
import org.jdom2.input.*;
import org.jdom2.input.sax.XMLReaders;

public class Lecture
{
	public static void main(String[] args)
	{
		try
		{
			SAXBuilder builder = new SAXBuilder(XMLReaders.DTDVALIDATING);
			Document doc = builder.build(new File("test.xml"));
			
			Element racine = doc.getRootElement();
			
			for(Element classe : racine.getChildren("classe"))
			{
				System.out.println("Classe : " + classe.getAttributeValue("nom"));
			}
		} catch(JDOMException e){}catch (IOException e) {}
	}
}
