package day13;

public class ThisKeyword {

	int x, y; // Class / instance variable
	
	/*
	void setData(int x, int y) { // a,b are the local variables
		this.x = x;
		this.y = y;

	}
	*/
	
	//similarly applies for constructor also

	public ThisKeyword(int x, int y) {
		this.x = x;
		this.y = y;

	}

	void display() {
		System.out.println(x + "  " + y);
	}

	public static void main(String[] args) {

		ThisKeyword th = new ThisKeyword(10,50);
//		th.setData(10, 20);

		th.display();

	}

}
