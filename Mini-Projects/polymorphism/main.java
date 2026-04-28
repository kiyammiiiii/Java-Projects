package polymorphism;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Country c = new Country();
		
		c.sayHi();
		c.welcome();
		
		System.out.println();
		
		Country p = new Philippines();
		
		p.sayHi();
		p.welcome();
		
		System.out.println();
		
		p.printInfo();
		
		System.out.println();
		
		p.sayHi("Kumusta");
		
		System.out.println();
		
		Country j = new Japan();
		
		j.sayHi();
		j.welcome();
		
		System.out.println();
		
		j.printInfo();
		
		System.out.println();
		
		j.sayHi("Konnichiwa");
		
		System.out.println();
		
		Country sk = new South_korea();
		
		sk.sayHi();
		sk.welcome();
		
		System.out.println();
		
		sk.printInfo();
		
		System.out.println();
		
		sk.sayHi("Annyeonghaseyo");
		

	}

}
