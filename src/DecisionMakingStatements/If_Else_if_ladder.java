package DecisionMakingStatements;

public class If_Else_if_ladder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
            String city = "Meerut";
            
            if(city == "Meerut") {
            	System.out.println("city is meerut");
            }
            else if (city == "noida") {
            	System.out.println("city is noida");
            }
            else if (city == "agra") {
            	System.out.println("city is Agra");
            } else {
            	System.out.println(city);
            }
	}
}
