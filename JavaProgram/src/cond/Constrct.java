package cond;

public class Constrct {
		  int x;

		  public Constrct(int x) {
		    this.x = x; // refers to the class variable x
		  }

		  public static void main(String[] args) {
			  Constrct myObj = new Constrct(5);
		    System.out.println("Value of x = " + myObj.x);
		  }
		}
