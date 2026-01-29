package loopsStatements;

public class ForEachLoop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] names = {"Java", "C", "C++", "Selenium", "Javascript"};
		System.out.println("Printing the content of the array names: \n");
		for(String name: names) {
			System.out.println(name);
		}
	}
}