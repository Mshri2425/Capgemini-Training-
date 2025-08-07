package REVISION;
import java.time.LocalDate;
import java.util.*;

public class CALENDAR_QN_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calendar calendar=Calendar.getInstance();
		calendar.set(Calendar.YEAR, 2003);
		calendar.set(Calendar.MONTH, Calendar.JULY);
		calendar.set(Calendar.DATE, 22);
		
		Date date=calendar.getTime();
		System.out.println("Date is : "+date);
		LocalDate ld=LocalDate.now();
		System.out.println("Local Date is : "+ld);

	}

}
