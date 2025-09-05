package qspy.crm.OMSB.Login;

import java.util.Random;

public class RandomNumber {
	private static int intvalue;

	public static void main(String[] args) {
	Random r = new Random();
	intvalue = r.nextInt(100);
	System.out.println(intvalue);
}
}