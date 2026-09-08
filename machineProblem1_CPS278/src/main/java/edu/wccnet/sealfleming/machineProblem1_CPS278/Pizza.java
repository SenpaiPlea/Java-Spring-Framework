package edu.wccnet.sealfleming.machineProblem1_CPS278;


// Pizza class should have attributes: size, array of toppings, number of toppings
public class Pizza {
    public static final String[] AVAILABLE_TOPPINGS = {
            "Mushroom", "Pineapple", "Zucchini",
            "Tomato", "Spinach", "Artichoke"
        };
    private String size;               // S, M, L
    private String[] toppings;         // chosen toppings
    private int numberOfToppings;
    
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	public String[] getToppings() {
		return toppings;
	}
	public void setToppings(String[] toppings) {
		this.toppings = toppings;
	}
	public int getNumberOfToppings() {
		return numberOfToppings;
	}
	public void setNumberOfToppings(int numberOfToppings) {
		this.numberOfToppings = numberOfToppings;
	}
	
	
	@Override
	public String toString() {
		return size + " " + String.join(" ", toppings);
	}
	

	

	
	
}