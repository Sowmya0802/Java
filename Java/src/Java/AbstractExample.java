package Java;


abstract class AbstractExample {
	abstract public void shape();
	
	public void name() {
		System.out.println("name is ball");
	}
}

  class ShapeDemo extends AbstractExample {

	public void shape() {
		System.out.println("shape is round");
	}
	
	public static void main (String[] args) {
		AbstractExample shape = new ShapeDemo();
		shape.name();
		shape.shape();
	}

}