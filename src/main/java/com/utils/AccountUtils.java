package com.utils;

import java.util.Random;

public class AccountUtils {

	public static String generateAccountNumber() {
		Random random = new Random();
		int number = 10000000 + random.nextInt(90000000);
		return "AC" + number;
	}

	public static String generateTempPassword() {
		String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String lower = "abcdefghijklmnopqrstuvwxyz";
		String digits = "0123456789";
		String all = upper + lower + digits;

		Random random = new Random();
		StringBuilder sb = new StringBuilder(8);
		for (int i = 0; i < 8; i++) {
			sb.append(all.charAt(random.nextInt(all.length())));
		}
		return sb.toString();
	}

}
