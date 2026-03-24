
public class testAbstract {

	public static void main(String[] args) {
		
		System.out.println("__________________________");
		
		// create an object related to the Circle class 
	 AbstractCircel x1=new AbstractCircel();
	 
		x1.printname();
		x1.AreaCalc();
		x1.AreaCalc(10);
		x1.ParameterCalc();
		x1.ParameterCalc(10);
		
		System.out.println("__________________________");
		// create an object related to the Triangle class
      AbstraTriangle x2 = new AbstraTriangle();
      
      x2.printname();
      x2.AreaCalc();
      x2.AreaCalc(8,10);
      x2.ParameterCalc();
      x2.ParameterCalc(8,10,12);
      
        System.out.println("__________________________");
        // create an object related to the Square class
      AbstractSquare x3 = new AbstractSquare();
      x3.printname();
      x3.AreaCalc();
      x3.AreaCalc(2);
      x3.ParameterCalc();
      x3.ParameterCalc(12);
	}

}
