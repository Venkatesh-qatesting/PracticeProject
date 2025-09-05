package qspy.crm.OMSB.Login;

import java.io.IOException;

import org.testng.annotations.Test;

import qspy.crm.OMSB.GenricLibrary.FileUtility;

public class Practice {
	
	@Test
	public void practice() throws IOException {
		FileUtility f=new FileUtility();
		String 
		data = f.getPropertyFile("username");
		System.out.println( data);
	}

}
