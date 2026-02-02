package reviwoop;

public class Person {
//Attribute
	int age;
	String name;
	
	//methods
	void printInfo() {
		System.out.println(" age "+ age);
		System.out.println(" name "+ name);
	}

	@Override
	protected void finalize() throws Throwable {
		System.out.println(" delet ");
		super.finalize();
	}
	
}
