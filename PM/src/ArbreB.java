public class ArbreB {
	String val;
	ArbreB gauche;
	ArbreB droite;
	
	ArbreB(String v){
		val=v;
		gauche=null;
		droite=null;
	}
	
	static ArbreB convertir(Sommet s){
		if(s==null) return null;
		ArbreB ab=new ArbreB(s.donnee);
		ab.gauche=convertir(s.fils);
		ab.droite=convertir(s.voisin);
		return ab;
	}
	
	static int niveau(ArbreB ab,String cible,int n){
		if(ab==null) return -1;
		if(ab.val.equalsIgnoreCase(cible)) return n;
		int g=niveau(ab.gauche,cible,n+1);
		if(g!=-1) return g;
		return niveau(ab.droite,cible,n+1);
	}
	
	static int hauteur(ArbreB ab){
		if(ab==null) return -1;
		int g=hauteur(ab.gauche);
		int d=hauteur(ab.droite);
		if(g>d) return g+1;
		return d+1;
	}
	
	static int nbNoeuds(ArbreB ab){
		if(ab==null) return 0;
		return 1+nbNoeuds(ab.gauche)+nbNoeuds(ab.droite);
	}
	
	static void afficherFeuilles(ArbreB ab){
		if(ab==null) return;
		if(ab.gauche==null&&ab.droite==null){
			System.out.println("  feuille -> "+ab.val);
			return;
		}
		afficherFeuilles(ab.gauche);
		afficherFeuilles(ab.droite);
	}
	
	static void afficher(ArbreB ab,int niv){
		if(ab==null) return;
		afficher(ab.droite,niv+1);
		for(int i=0;i<niv;i++) System.out.print("    ");
		System.out.println("["+ab.val+"]");
		afficher(ab.gauche,niv+1);
	}
}