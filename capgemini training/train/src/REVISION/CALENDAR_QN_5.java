package REVISION;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class CALENDAR_QN_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ZonedDateTime newYorkTime=ZonedDateTime.now(ZoneId.of("America/New_York"));
	
		DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yy-MM-dd hh:mm:ss z");
		
		System.out.println("time format as per newyork : "+newYorkTime.format(formatter));
	}

}
