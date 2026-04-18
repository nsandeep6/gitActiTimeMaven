package com.actitimemaven.generic;

import java.util.Random;

public class MGenrandomnumber {

	public static int getRandomNum() {
	Random random = new Random();

	int number = random.nextInt(100); // 0 to 99
	
	return number;

	}

}

