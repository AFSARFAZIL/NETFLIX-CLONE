package garbagecollection;

public class GarbageColDemo {
	public void finalize() 
	{
		System.out.println("Garbage is collection performed by jvm");
	}

	public static void main(String args[]) 
	{
		GarbageColDemo s1 =new GarbageColDemo();
		GarbageColDemo s2 =new GarbageColDemo();
		s1=null;
		s2=null;
		System.gc();
		// TODO Auto-generated method stub

	}

}