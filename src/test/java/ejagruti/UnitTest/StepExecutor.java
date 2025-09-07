package ejagruti.UnitTest;

import ejagruti.gfl.GenericFunctions;

public class StepExecutor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Random Number of given length: "+GenericFunctions.GenerateRandomNumber(8));
		System.out.println("Random String of given length: "+GenericFunctions.GenerateRandomString(10));
		System.out.println("Random Number between given 2 numbers: "+GenericFunctions.GenerateRandomNumber(155, 255));
		System.out.println("Random Alpha Numeric Number of given length: "+GenericFunctions.GenerateAlphaNumericNumber("8"));
		System.out.println("Unique Number: "+GenericFunctions.GenerateUniqueNumber());
		System.out.println("Unique String: "+GenericFunctions.GenerateUniqueString());
	}
}