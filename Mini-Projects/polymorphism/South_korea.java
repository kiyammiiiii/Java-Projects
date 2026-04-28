package polymorphism;

public class South_korea extends Country{
	
	void welcome(){
		
		System.out.println("Welcome to the Land of the Morning Calm, South Korea!");
		
	}

	void sayHi(String hi){
		System.out.println("Hi in " + language + " is " + hi);
	}

	South_korea(){
		capital = "Seoul";
		language = "Hangul";
		currency = "Korean Won";
	}
}
