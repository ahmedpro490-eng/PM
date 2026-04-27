import java.util.Stack;

public class AnalyseurExpression {
	
	static boolean verifier(String expr){
		Stack<Character> p=new Stack<>();
		for(int i=0;i<expr.length();i++){
			char c=expr.charAt(i);
			if(c=='('||c=='['||c=='{'){
				p.push(c);
			}else if(c==')'||c==']'||c=='}'){
				if(p.isEmpty()) return false;
				char top=p.pop();
				if(c==')'&&top!='(') return false;
				if(c==']'&&top!='[') return false;
				if(c=='}'&&top!='{') return false;
			}
		}
		return p.isEmpty();
	}
	
	static int posErreur(String expr){
		Stack<int[]> p=new Stack<>();
		for(int i=0;i<expr.length();i++){
			char c=expr.charAt(i);
			if(c=='('||c=='['||c=='{'){
				p.push(new int[]{c,i+1});
			}else if(c==')'||c==']'||c=='}'){
				if(p.isEmpty()) return i+1;
				char top=(char)p.peek()[0];
				boolean ok=(c==')'&&top=='(')||(c==']'&&top=='[')||(c=='}'&&top=='{');
				if(!ok) return i+1;
				p.pop();
			}
		}
		if(!p.isEmpty()) return p.firstElement()[1];
		return -1;
	}
}