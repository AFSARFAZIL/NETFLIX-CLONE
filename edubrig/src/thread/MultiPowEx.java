package thread;
class PowerNum{
	 synchronized void displayPower(int num) throws InterruptedException {
		int temp = 1;
		for (int i = 1; i <= 8; i++) {
			System.out.println(num + "^" + i + "=" + num * temp);
			System.out.println(num + "*" + i + "=" + num * i);
			temp = temp * num;
			Thread.sleep(3000);
			
		}
	}
}
class Power1 extends Thread {
	PowerNum p;
	Power1(PowerNum p) {
		this.p = p;
	}
	public void run() {
		try {
			p.displayPower(5);
		} 
		catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}

public class MultiPowEx {
	
	public static void main(String[] args) throws InterruptedException {
		PowerNum p=new PowerNum();
		p.displayPower(2);
		Power1 p1=new Power1(p);
		p1.start();
		
		
	}

}
