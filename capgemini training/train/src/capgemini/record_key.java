package capgemini;

record Staff(int id,String name) {
	
}

public class record_key {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Staff st=new Staff(11,"ramesh");
		
		System.out.println(st.id());
		System.out.println(st.name());
	}

}
