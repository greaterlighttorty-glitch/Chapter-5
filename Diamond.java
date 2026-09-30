public class Diamond{
public static void main(String[] args){
	int index = 5;
	for(int count = 1; count<= index; count++){
	
		for(int counter = count; counter < index; counter++){
			System.out.print(" ");
			
		}
		for(int counter = 1; counter <= (2 * count - 1); counter++){
			System.out.print("*");
		
		}
		System.out.println();
	}
	for(int count = index - 1; count >= 1; count--){
	
		for(int counter = index; counter > count; counter--){
			System.out.print(" ");
		}
		for(int counter = 1; counter <=(2 * count - 1); counter++){
			System.out.print("*");
		}
		System.out.println();
	}
}
}
