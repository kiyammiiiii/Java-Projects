package polymorphism;

public class Country {
	
	String capital;
	String language;
	String currency ;
	
	void welcome(){
		System.out.println("Welcome to Asia!");
	}
	
	void sayHi(){
		System.out.println("Hi!");
	}
	
	void sayHi(String hi){
		System.out.println("Hi!");
	}
	
	void printInfo() {
		System.out.println("Capital: " + capital);
		System.out.println("National Language: " + language);
		System.out.println("Currency: " + currency);
	}
		
	

}
