package capgemini;

enum Colors{       //user defined type
	GREEN,
	BLUE,
	VIOLET,
	PINK
}

public class enumerator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Colors green=Colors.GREEN;
		System.out.println(green);
		for(Colors c:Colors.values()) {
			System.out.print(c+" ");
		}
		System.out.print(green.ordinal());
	}

}
