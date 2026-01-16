package practice.test;

import sun.util.calendar.BaseCalendar.Date;

public class CaptureTimeStampTest {

	public static void main(String[] args) {
	
	       String time = new java.util.Date().toString().replace(" ", "_").replace(":" ," ");
	       System.out.println(time);

	}

}
