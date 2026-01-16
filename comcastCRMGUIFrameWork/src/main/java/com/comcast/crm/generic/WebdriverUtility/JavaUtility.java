package com.comcast.crm.generic.WebdriverUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber() {
		Random random = new Random();
		int randNum = random.nextInt();
		return randNum;
		}
	
	public String getSystemDateYYYYDDMM() {
		Date dateobj =new Date();
		
		SimpleDateFormat simdat =new SimpleDateFormat("yyyy-MM-dd");
		    String startDate = simdat.format(dateobj);
			return startDate;
      }
	public String getRequiredDateYYYYDDMM(int days) {
		Date dateobj =new Date();
		SimpleDateFormat simdat =new SimpleDateFormat("yyyy-MM-dd");
		simdat.format(dateobj);
		Calendar cal = simdat.getCalendar();
	    cal.add(Calendar.DAY_OF_MONTH, days);
	    String reqDate = simdat.format(cal.getTime());

		return reqDate;
		
	}
}
