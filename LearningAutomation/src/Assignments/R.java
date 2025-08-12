package Assignments;

import java.util.Random;

public class R {

	public static String getRandomEmail() {
		Random r = new Random();
		int no = r.nextInt(10000);
		String email = "anupam" + no + "@gmail.com";
		return email;
	}

}
