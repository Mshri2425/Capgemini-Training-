package REVISION;
import java.util.*;

public class CALENDAR_QN_3_AND_4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calendar calendar=Calendar.getInstance();
		int max_year=calendar.getActualMaximum(Calendar.YEAR);
		int min_year=calendar.getActualMinimum(Calendar.YEAR);
		
		int max_month=calendar.getActualMaximum(Calendar.MONTH)+1;
		int min_month=calendar.getActualMinimum(Calendar.MONTH);

		int max_date=calendar.getActualMaximum(Calendar.DATE);
		int min_date=calendar.getActualMinimum(Calendar.DATE);

		
		int max_week=calendar.getActualMaximum(Calendar.WEEK_OF_MONTH);
		int min_week=calendar.getActualMinimum(Calendar.WEEK_OF_MONTH);


		int max_week_month=calendar.getActualMaximum(Calendar.WEEK_OF_YEAR);
		int min_week_month=calendar.getActualMinimum(Calendar.WEEK_OF_YEAR);

		System.out.println("maximum of year is : "+max_year);
		System.out.println("minimum of year is : "+min_year);
		System.out.println("maximum of month is : "+max_month);
		System.out.println("minimum of month is : "+min_month);
		System.out.println("maximum of date is : "+max_date);
		System.out.println("minimum of date is : "+min_date);
		System.out.println("maximum of week is : "+max_week);
		System.out.println("minimum of week is : "+min_week);
		System.out.println("maximum of week_month is : "+max_week_month);
		System.out.println("minimum of week_month is : "+min_week_month);

	}

}

		