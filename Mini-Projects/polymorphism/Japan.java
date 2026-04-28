package polymorphism;

public class Japan extends Country{
	
	void welcome(){
		
		System.out.println("Welcome to the Land of the Rising Sun, Japan!");
		
	}
	
	void sayHi(String hi){
		System.out.println("Hi in " + language + " is " + hi);
	}
	
	Japan(){
		capital = "Tokyo";
		language = "Nihongo";
		currency = "Japanese Yen";
	}

}
