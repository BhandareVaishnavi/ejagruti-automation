package ejagruti.gfl;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

public class GenericFunctions {
	
	public static String GenerateRandomNumber(int number) {
		Random random = new Random();
		String result = "";
		
		for(int i=0; i<number; i++) {
			int digit = random.nextInt(10);
			result=result+digit;
		}
		return result;
	}
	
	public static String GenerateRandomString(int number) {
		String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
		Random random = new Random();
		String result = "";
		
		
		for(int i=0; i<number; i++) {
			int index = random.nextInt(characters.length());
			result= result+characters.charAt(index);
		}
		return result;
	}
	
	public static String GenerateRandomNumber(int minNumber, int maxNumber) {
		if(minNumber>maxNumber) {
			int temp=minNumber;
			minNumber=maxNumber;
			maxNumber=temp;
		}
		
		int result = (int) (Math.random()*((maxNumber-minNumber)+1)+minNumber);
		return Integer.toString(result);
	}
	
	public static String GenerateAlphaNumericNumber(String number) {
		String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
		Random random = new Random();
		int length = Integer.parseInt(number);
		String result = "";
		
		for(int i=0; i<length; i++) {
			int index = random.nextInt(characters.length());
			result= result+characters.charAt(index);
		}
		return result;
	}
	
	public static String GenerateUniqueNumber() {
		Date date = new Date();
		// mm == minutes MM = Month dd = day of the month DD = day of the year HH = hour in 24hr hh = hour in 12hr ss = seconds SS = Miliseconds
		SimpleDateFormat dateFormatter = new SimpleDateFormat("ddMMyyyyHHmmssSSS");
		return dateFormatter.format(date);
	}
	
	public static String GenerateUniqueString() {
		
		// Base62 character set: A-Z, a-z, 0-9
		String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

		// Step 1: Format date string (millisecond resolution)
        String timeStr = new SimpleDateFormat("ddMMyyyyHHmmssSSS").format(new Date());

        // Step 2: Convert numeric time string to a long
        long numericValue = Long.parseLong(timeStr);

        // Step 3: Convert to Base62 (A-Z, a-z, 0-9)
        StringBuilder sb = new StringBuilder();
        while (numericValue > 0) {
            int remainder = (int) (numericValue % 62);
            sb.append(characters.charAt(remainder));
            numericValue /= 62;
        }

        // Step 4: Add 3 random Base62 characters for extra uniqueness
        Random random = new Random();
        for (int i = 0; i < 3; i++) {
            sb.append(characters.charAt(random.nextInt(62)));
        }

        return sb.toString(); // Final unique Base62 string
	}
	
}