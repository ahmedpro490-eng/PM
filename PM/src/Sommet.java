public class Sommet {
	String donnee;
	Sommet fils;
	Sommet voisin;
	
	Sommet(String d){
		donnee=d;
		fils=null;
		voisin=null;
	}
}