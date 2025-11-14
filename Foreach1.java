package fourteen;

public class Foreach1 {

	public static void main(String[] args) {
		int[]numbers= {10,20,30,40,50};
		
		// --- Traditional for loop (requires an index) ---
		System.out.println("Using traditional for loop");
		for(int i=0; i<numbers.length; i++) {
			System.out.println(numbers[i]);
		}
		
		System.out.println("\n Using foreach loop");
		for(int num:numbers) {
			System.out.println(num);
		}
		
	}
}
