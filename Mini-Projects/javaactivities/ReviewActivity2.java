package javaactivities;
import java.util.ArrayList;
import java.util.Scanner;

public class ReviewActivity2 {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		    ArrayList<String> orderList = new ArrayList<String>(); 
		    ArrayList<Integer> prices = new ArrayList<Integer>(); 
		    Scanner scan = new Scanner(System.in);
			
	        String order="" , choice = "yes";
	        

	        while(choice.equals("yes")) {
	        System.out.println("Beverages Available: Coke=20, Royal=23, Sprite=19, Sarsi=25");

	        System.out.println();

	        System.out.println("Purchase Beverage");
	        order=scan.nextLine();

	        switch(order) {
	            case "coke" :
	                orderList.add("Coke");
	                prices.add(20);
	                addMore();
	                break;
	            case "royal" :
	                orderList.add("Royal");
	                prices.add(23);
	                addMore();
	                break;

	            case "sprite" :
	                orderList.add("Sprite");
	                prices.add(19);
	                addMore();
	                break;

	            case "sarsi" :
	                orderList.add("Sarsi");
	                prices.add(25);
	                addMore();
	                break;

	            default:
	                System.out.println("Beverage not available!");
	                addMore();
	                break;
	        }
	        
	        System.out.println();
	        }
	   }
	   
	   public static void addMore() {
	        String  choice;
	        int totalAmount=0;

	        System.out.println("Do you want to add more? Yes or No?");
	        choice = scan.nextLine().toLowerCase();

	        switch(choice) {
	            case "yes":
	                System.out.println();
	                addOrder();
	                System.out.println();

	                break;

	            case "no":
	                System.out.println();
	                System.out.println("Please pay your beverage");

	                for(int i=0; i< orderList.size(); i++) {

	                    System.out.println(orderList.get(i) + " Php " + prices.get(i));

	                    totalAmount+=prices.get(i);

	                }
	                System.out.println("Total amount:" + totalAmount);
	                break;

	            default:
	                System.out.println("Invalid input! Try Again!");
	                addOrder();

	                break;

	        }
	        }
	}

