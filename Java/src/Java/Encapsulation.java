package Java;

public class Encapsulation {

	    // Private fields - encapsulated data
	    private String name;
	    private int age;

	    // Public setter method for name
	    public void setName(String name) {
	        this.name = name;
	    }
	    
	    // Public getter method for name
	    public String getName() {
	        return name;
	    }

	    // Public getter method for age
	    public int getAge() {
	        return age;
	    }

	    // Public setter method for age
	    public void setAge(int age) {
	        if (age > 0) {
	            this.age = age;
	        } else {
	            System.out.println("Age must be positive.");
	        }
	    }
	    

	    public static void main(String[] args) {
	    Encapsulation emp = new Encapsulation();
        emp.setName("Sowmya");
        emp.setAge(25);

        System.out.println("Employee Name: " + emp.getName());
        System.out.println("Employee Age: " + emp.getAge());
    

	}
}

