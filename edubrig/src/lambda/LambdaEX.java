package lambda;

@FunctionalInterface
interface InterfaceEx{
//	int add(int a,int b);
//	int increment(int c);
	String Message();	
}

public class LambdaEX {

	public static void main(String[] args) {
//		InterfaceEx i=(a,b)->a+b;
//		System.out.println("Sum of 2 Values : "+i.add(3, 5));
//		InterfaceEx i=(c)->++c;
//		System.out.println("Increment : "+i.increment(4));
		InterfaceEx i=()->"I AM BATMAN";
		System.out.println("Message : "+i.Message());
	}

}
