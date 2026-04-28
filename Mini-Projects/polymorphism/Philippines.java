package polymorphism;

public class Philippines extends Country {
	
	void welcome(){
		
		System.out.println("Welcome to the Pearl of the Orient, Philippines!");
		
	}
	
	void sayHi(String hi){
		System.out.println("Hi in " + language + " is " + hi);
	}
	
	Philippines(){
		capital = "Manila";
		language = "Filipino";
		currency = "Philippine Peso";
	}

}
