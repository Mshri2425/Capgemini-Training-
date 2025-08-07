package capgemini;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Month;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

public class date {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date dt=new Date();
		System.out.println(dt);
		
		LocalDate ld=LocalDate.now();
		System.out.println("current date is : "+ld);
		
		LocalDate l1=LocalDate.of(2015, 02, 20);
		l1=l1.minus(5,ChronoUnit.MONTHS);
		System.out.println(l1);

		
		LocalDate l2=LocalDate.parse("2015-02-20");
		l2=l2.plusDays(4);
		System.out.println(l2);
		
		DayOfWeek sunday = LocalDate.parse("2016-06-12").getDayOfWeek();
		System.out.println(sunday);
		
		int twelve = LocalDate.parse("2016-06-12").getDayOfMonth();
		System.out.println(twelve);
		
		boolean leapYear = LocalDate.now().isLeapYear();
		System.out.println(leapYear);
		
		boolean notBefore = LocalDate.parse("2016-06-12").isBefore(LocalDate.parse("2016-06-11"));
		System.out.println(notBefore);
		
		boolean isAfter = LocalDate.parse("2016-06-12").isAfter(LocalDate.parse("2016-06-11"));
		System.out.println(isAfter);
		
		LocalDateTime beginningOfDay = LocalDate.parse("2016-06-12").atStartOfDay();
		System.out.println(beginningOfDay);
		
		
		LocalDate firstDayOfMonth = LocalDate.parse("2016-06-12").with(TemporalAdjusters.firstDayOfMonth());
		System.out.println(firstDayOfMonth);
		
		LocalTime now = LocalTime.now();	
		System.out.println(now);
		
		LocalTime sixThirty = LocalTime.parse("06:30");
		System.out.println(sixThirty);
		
		int six = LocalTime.parse("06:30").getHour();
		System.out.println(six);
		
		LocalTime maxTime = LocalTime.MAX;
		System.out.println(maxTime);

		LocalDateTime localDateTime = LocalDateTime.of(2015, Month.FEBRUARY, 20, 06, 30);
		System.out.println(localDateTime);
		
		ZoneOffset offset = ZoneOffset.of("+02:00");
		System.out.println(offset);
		

		OffsetDateTime offSetByTwo = OffsetDateTime.of(localDateTime, offset);
		System.out.println(offSetByTwo);
		
		LocalDate initialDate = LocalDate.parse("2007-05-10");
		System.out.println(initialDate);
		
		LocalTime initialTime = LocalTime.of(6, 30, 0);
		System.out.println(initialTime);
		
		LocalTime finalTime = initialTime.plus(Duration.ofSeconds(30));
		System.out.println(finalTime);
		
		long thirty = Duration.between(initialTime, finalTime).getSeconds();
		System.out.println(thirty);
		
		long thirt= ChronoUnit.SECONDS.between(initialTime, finalTime);
		System.out.println(thirt);
				
		ZoneId zoneId = ZoneId.of("Europe/Paris");
		System.out.println(zoneId);
		
		System.out.println(ld.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
		
		
	}

}
