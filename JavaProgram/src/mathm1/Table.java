package mathm1;

public class Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sno = 1;
		for (int i = 1; i <= 10; i++) {
			System.out.println("Table of " + i);
			System.out.println("-----------");
			
			for (int j = 1; j <= 10; j++) {
				System.out.println(sno + ". " + i + " x " + j + " = " + (i * j));
				sno++;
			}
			System.out.println();
		}
	}
}