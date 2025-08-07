package REVISION;
import java.util.*;

public class CALENDAR_QN_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calendar calendar=Calendar.getInstance();
		int year=calendar.get(Calendar.YEAR);
		int month=calendar.get(Calendar.MONTH)+1;
		int date=calendar.get(Calendar.DAY_OF_MONTH);
		int hour=calendar.get(Calendar.HOUR_OF_DAY);     //24 hours format
		int minutes=calendar.get(Calendar.MINUTE);
		int second=calendar.get(Calendar.SECOND);
		int am=calendar.get(Calendar.AM_PM);
		
		System.out.println("year : "+year);
		System.out.println("month : "+month);
		System.out.println("date : "+date);
		System.out.println("hour : "+hour);
		System.out.println("minutes : "+minutes);
		System.out.println("second : "+second);
		System.out.println("AM/PM : "+ (am == Calendar.AM?"AM":"PM"));

	}

}
