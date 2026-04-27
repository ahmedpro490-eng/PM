import java.util.Scanner;
public class App {
	static Scanner sc=new Scanner(System.in);
	static Sommet racine=null;
	static ArbreB ab=null;
	
	public static void main(String[] args){
		int choix=-1;
		while(choix!=0){
			System.out.println("\n--- MENU ---");
			System.out.println("1- saisir arbre");
			System.out.println("2- convertir en arbre binaire");
			System.out.println("3- niveau d un noeud");
			System.out.println("4- hauteur arbre binaire");
			System.out.println("5- expression equilibree");
			System.out.println("6- position erreur");
			System.out.println("0- quitter");
			System.out.print("choix : ");
			try{ choix=Integer.parseInt(sc.nextLine().trim()); }
			catch(Exception e){ choix=-1; }
			switch(choix){
				case 1: saisir(); break;
				case 2: convertir(); break;
				case 3: niveauNoeud(); break;
				case 4: hauteur(); break;
				case 5: equilibre(); break;
				case 6: erreur(); break;
				case 0: System.out.println("au revoir"); break;
				default: System.out.println("choix invalide");
			}
		}
	}
	
	static void saisir(){
		System.out.println("saisir arbre (/ pour vide) :");
		racine=ArbreGen.construire();
		ab=null;
		if(racine!=null){
			System.out.println("arbre :");
			ArbreGen.afficher(racine,0);
		}else{
			System.out.println("arbre vide");
		}
	}
	
	static void convertir(){
		if(racine==null){
			System.out.println("saisir d abord un arbre");
			return;
		}
		ab=ArbreB.convertir(racine);
		System.out.println("arbre binaire :");
		ArbreB.afficher(ab,0);
		System.out.println("nb noeuds : "+ArbreB.nbNoeuds(ab));
		System.out.println("feuilles :");
		ArbreB.afficherFeuilles(ab);
	}
	
	static void niveauNoeud(){
		if(ab==null){
			System.out.println("convertir d abord l arbre");
			return;
		}
		System.out.print("noeud : ");
		String s=sc.nextLine().trim();
		int niv=ArbreB.niveau(ab,s,0);
		if(niv==-1)
			System.out.println(s+" non trouve");
		else
			System.out.println("niveau de "+s+" = "+niv);
	}
	
	static void hauteur(){
		if(ab==null){
			System.out.println("convertir d abord l arbre");
			return;
		}
		System.out.println("hauteur = "+ArbreB.hauteur(ab));
	}
	static void equilibre(){
		System.out.print("expression : ");
		String expr=sc.nextLine();
		if(AnalyseurExpression.verifier(expr))
			System.out.println("equilibree");
		else
			System.out.println("non equilibree");
	}
	static void erreur(){
		System.out.print("expression : ");
		String expr=sc.nextLine();
		int pos=AnalyseurExpression.posErreur(expr);
		if(pos==-1){
			System.out.println("pas d erreur");
		}
		else{
			System.out.println("erreur a la position "+pos);
			System.out.println(expr);
			for(int i=0;i<pos-1;i++) System.out.print(" ");
			System.out.println("^");
		}
	}
}