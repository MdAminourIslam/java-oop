public class Pizza {
   
    private String size;
    private int cheeseToppings;
    private int pepperoniToppings;
    private int hamToppings;
   
    public Pizza(String sz, int a, int b, int c) {
        size = sz;
        cheeseToppings = a;
        pepperoniToppings = b;
        hamToppings = c;
    }

    public String getSize() {
        return size;
    }

    public int getCheeseToppings() {
        return cheeseToppings;
    }

    public int getPepperoniToppings() {
        return pepperoniToppings;
    }

    public int getHamToppings() {
        return hamToppings;
    }

    public void setSize(String sz) {
        size = sz;
    }

    public void setCheeseToppings(int num) {
        cheeseToppings = num;
    }

    public void setPepperoniToppings(int num) {
        pepperoniToppings = num;
    }

    public void setHamToppings(int num) {
        hamToppings = num;
    }

    public double calcCost() {
        int numToppings = cheeseToppings + pepperoniToppings + hamToppings;
        if(size.equals("Small")) {
            return 10 + (numToppings * 2.0);
        } else if(size.equals("Medium")) {
            return 12 + (numToppings * 2.0);
        } else if(size.equals("Large")) {
            return 14 + (numToppings * 2.0);
        } else {
            return 0;
        }
    }
    
    public String getDescription() {
        return "A " + size + " pizza with " + cheeseToppings + " cheese, " +
                pepperoniToppings + " pepperoni, and " + hamToppings +
                " ham toppings costs " + calcCost() + " BDT.";
    }

    // Test code
    
}


