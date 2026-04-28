package JavaClassandObjects;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Objects dog1 = new Objects();
		
		dog1.breed = "Bulldog";
		dog1.size = "Large";		
		dog1.color = "Light Gray"; 
		dog1.age = "5 years";
		
		System.out.println("The dog is a " + dog1.breed + 
							"\nSize is " + dog1.size + 
							"\nColor is " + dog1.color +
							"\nIt is " + dog1.age + " in age");
		
		System.out.println();
		
		dog1.Name("Peter");
		dog1.eat("Peanut Butter");
		dog1.run("2km");
		dog1.sleep(6);
		
		System.out.println();
		Objects dog2 = new Objects();
		
		dog2.breed = "Beagle";
		dog2.size = "Large";		
		dog2.color = "Orange"; 
		dog2.age = "6 years";
		
		System.out.println("The dog is a " + dog2.breed + 
				"\nSize is " + dog2.size + 
				"\nColor is " + dog2.color +
				"\nIt is " + dog2.age + " in age");

		
		System.out.println();
		
		dog2.Name("Elkin");
		dog2.eat("Apples");
		dog2.run("3km");
		dog2.sleep(7);
		
		System.out.println();
		
		Objects dog3 = new Objects();
		
		dog3.breed = "German Sheperd";
		dog3.size = "Large";		
		dog3.color = "White and Orange"; 
		dog3.age = "6 years";
		
		System.out.println("The dog is a " + dog3.breed + 
				"\nSize is " + dog3.size + 
				"\nColor is " + dog3.color +
				"\nIt is " + dog3.age + " in age");
		
		System.out.println();
		
		dog3.Name("Ava");
		dog3.eat("Chicken");
		dog3.run("5km");
		dog3.sleep(6);
		
		

	}

}
