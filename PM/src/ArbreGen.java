import java.util.Scanner;

public class ArbreGen {
	static Scanner sc=new Scanner(System.in);
	
	static Sommet construire(){
		System.out.print("noeud : ");
		String s=sc.nextLine().trim();
		if(s.isEmpty()||s.equals("/")){
			return null;
		}
		Sommet nd=new Sommet(s);
		System.out.print("nb fils de "+s+" : ");
		int n=0;
		try{ n=Integer.parseInt(sc.nextLine().trim()); }
		catch(Exception e){ n=0; }
		if(n<=0) return nd;
		System.out.println("fils 1 de "+s+" :");
		nd.fils=construire();
		Sommet tmp=nd.fils;
		for(int i=2;i<=n;i++){
			System.out.println("fils "+i+" de "+s+" :");
			tmp.voisin=construire();
			tmp=tmp.voisin;
		}
		return nd;
	}
	
	static void afficher(Sommet nd,int niv){
		if(nd==null) return;
		for(int i=0;i<niv;i++) System.out.print("  ");
		System.out.println("- "+nd.donnee);
		Sommet f=nd.fils;
		while(f!=null){
			afficher(f,niv+1);
			f=f.voisin;
		}
	}
}