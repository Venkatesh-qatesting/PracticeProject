package qspy.crm.OMSB.Login;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class CalendarAndTime {

	public static void main(String[] args) {
		Calendar cal = Calendar.getInstance();
		Date dateTime = cal.getTime();
		
		SimpleDateFormat sdf =  new SimpleDateFormat("dd/MMM/yyyy hh:mm:ss");
		String dateformat = sdf.format(dateTime);
		System.out.println(dateformat);
	}
}
