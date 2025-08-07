package capgemini;

public class str_buffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer sb=new StringBuffer("joseph's");
		System.out.println(sb);

		
		sb.append(" college");
		System.out.println(sb);

		sb.insert(7," of engineering");
		System.out.println(sb);

		sb.replace(0, 7,"st joseph's" );
		System.out.println(sb);

		sb.delete(8,12);
		System.out.println(sb);

		sb.reverse();
		System.out.println(sb);
	}

}
