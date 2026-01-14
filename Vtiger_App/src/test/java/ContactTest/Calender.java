package ContactTest;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Calender {

	public static void main(String[] args) {
		
		//obj to create current sys date with time
		Date objDate = new Date(); // contains time & date
		System.out.println(objDate);
		System.out.println(objDate.toString());
		
		System.out.println("===================================");
		
		
		//to capture only date with required format from date obj
		
		SimpleDateFormat simpleDate= new SimpleDateFormat("yyyy-MM-dd"); //as required
		String actDate = simpleDate.format(objDate); // format method converts from date to required format
		System.out.println(actDate);

		//capture date for next 30 days from today --->calendar cmg from java
		Calendar calendar = simpleDate.getCalendar(); //it will hold the whole yr calendar
		
		//to capture how many days before/after u want
		calendar.add(calendar.DAY_OF_MONTH, 30);
		String dateRequired = simpleDate.format(calendar.getTime());
		System.out.println(dateRequired);
		
	}

}
