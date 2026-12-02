public class ShallowDeepCopy {

	public static void main(String[] args) {

		// Call by value
		int x = 5;
		int y = 4;

		System.out.println("X is " + x + " Y is " + y);

		addTwoNums(x, y);

		System.out.println("X is " + x + " Y is " + y);

		// Call by reference

		DeepCopy D1 = new DeepCopy(5, 4);
		DeepCopy D2 = new DeepCopy(6, 8);

		System.out.println("X is " + D1.x + " Y is " + D1.y);
		System.out.println("X is " + D2.x + " Y is " + D2.y);

	}

	static void addTwoNums(int x, int y) {
		x = x + 10;
		y = y + 10;
	}
}

class DeepCopy {
	int x;
	int y;

	DeepCopy(int x, int y) {
		this.x = x + 10;
		this.y = y + 10;

	}
}