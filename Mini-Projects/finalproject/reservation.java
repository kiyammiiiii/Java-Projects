package finalproject;

public class reservation {
	
	private String name;
    private String date;
    private String time;
    private int adults;
    private int children;

    public reservation(String name, String date, String time, int adults, int children) {
        this.name = name;
        this.date = date;
        this.time = time;
        this.adults = adults;
        this.children = children;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public int getAdults() {
        return adults;
    }

    public int getChildren() {
        return children;
    }

    public double getSubtotal() {
        return (adults * 500) + (children * 300);
    }
}
    
    
