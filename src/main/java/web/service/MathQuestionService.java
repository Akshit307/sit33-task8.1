package web.service;

public class MathQuestionService {

	/**
	 * Calculate Q1 result.
	 * @param number1
	 * @param number2
	 * @return sum of number1 and number2, or Double.NaN if input is null/empty/invalid
	 */
	public static double q1Addition(String number1, String number2) {
		if (number1 == null || number1.trim().isEmpty() ||
		    number2 == null || number2.trim().isEmpty()) {
			return Double.NaN;
		}
		try {
			double result = Double.valueOf(number1.trim()) + Double.valueOf(number2.trim());
			return result;
		} catch (NumberFormatException e) {
			return Double.NaN;
		}
	}

	/**
	 * Calculate Q2 result.
	 * @param number1
	 * @param number2
	 * @return number1 minus number2, or Double.NaN if input is null/empty/invalid
	 */
	public static double q2Subtraction(String number1, String number2) {
		if (number1 == null || number1.trim().isEmpty() ||
		    number2 == null || number2.trim().isEmpty()) {
			return Double.NaN;
		}
		try {
			double result = Double.valueOf(number1.trim()) - Double.valueOf(number2.trim());
			return result;
		} catch (NumberFormatException e) {
			return Double.NaN;
		}
	}

	/**
	 * Calculate Q3 result.
	 * @param number1
	 * @param number2
	 * @return product of number1 and number2, or Double.NaN if input is null/empty/invalid
	 */
	public static double q3Multiplication(String number1, String number2) {
		if (number1 == null || number1.trim().isEmpty() ||
		    number2 == null || number2.trim().isEmpty()) {
			return Double.NaN;
		}
		try {
			double result = Double.valueOf(number1.trim()) * Double.valueOf(number2.trim());
			return result;
		} catch (NumberFormatException e) {
			return Double.NaN;
		}
	}
}
