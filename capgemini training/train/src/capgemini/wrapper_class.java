package capgemini;

public class wrapper_class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=22;
		Integer y=x;    //auto boxing
		int z=y;        //auto unboxing
		System.out.println(x+" "+y+" "+z);
		System.out.println("maximum value "+Integer.MAX_VALUE);
		System.out.println("MINIMUM VALUE "+Integer.MIN_VALUE);
		System.out.println("size "+Integer.SIZE);
		
		int n1=15;int n2=10;
		float div=n1/n2;
		System.out.print("division "+div);
		
		int r=12;
		float area=(float)Math.PI *r*r;
		
		String str="hello";
		
		
	}

}
