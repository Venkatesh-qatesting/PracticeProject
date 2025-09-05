package qspy.crm.OMSB.GenricLibrary;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class Javautility {
	
	public int randomNumber(int num) {
		Random random = new Random();
		int randomNO = random.nextInt(num);
		return randomNO;
	}
	
	public String dateAndTime() {
		Calendar cal = Calendar.getInstance();
		Date dateTime = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy hh-mm-ss");
		String formatteddata = sdf.format(dateTime);
		return formatteddata;
	}

}
