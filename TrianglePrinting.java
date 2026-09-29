public class TrianglePrinting{

	public static void main(String[] args) {

		for(int index = 1; index <= 10; index++) {
		
			for(int count = 1; count <= index; count++) {
				System.out.print("*");						
			}
			for(int counter = 10; counter >= index; counter--) {
				System.out.print(" ");
			}
			for(int counter = 10; counter >= index; counter--) {
				System.out.print("*");
			}
	b		for(int counter = 1; counter <= index; counter++) {
				System.out.print(" ");
 			}
 			for(int counter = 1; counter <= index; counter++) {
 				System.out.print(" ");
 			}
 			for(int counter = 10; counter >= index; counter--) {
 				System.out.print("*");
 			}
 			for(int counter = 10; counter >= index; counter--) {
 				System.out.print(" ");
 			}	
 			for(int counter = 1; counter <= index; counter++) {
 				System.out.print("*");
 			}
			System.out.println("");
		}

 	}
 
} 
