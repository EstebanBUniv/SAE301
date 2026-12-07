public class Methode
{
	/* ATTRIBUTS */
	private String nom;
	private String accessibilite;
	private boolean estConstructeur, estStatique;
	private String typeRenvoi;
	private ArrayList<Attribut> arguments;
	
	/* METHODES  */
	public Methode( String nom, String accessibilite, boolean estConstructeur, boolean estStatique, String typeRenvoi, ArrayList<Attribut> arguements)
	{
		this.nom             = nom;
		this.accessibilite   = accessibilite;
		this.estConstructeur = estConstructeur;
		this.estStatique     = estStatique;
		this.typeRenvoi      = typeRenvoi;
		this.arguements      = arguements;
		
		
		public String              getNom()             { return this.nom;             }
		public String              getAccessibilite()   { return this.accessibilite;   }
		public boolean             getEstConstructeur() { return this.estConstructeur; }
		public boolean             getEstStatique()     { return this.estStatique;     }
		public String              getTypeRenvoi()      { return this.typeRenvoi;      }
		public ArrayList<Attribut> getArguments         { return this.arguments;       }
		
		public String toString()
		{
			return "";
		}
	}
}
