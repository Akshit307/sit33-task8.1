package web.service;

import org.junit.Assert;
import org.junit.Test;

import web.service.MathQuestionService;

public class TestMathQuestionService {

	// ── Q1 Addition ──────────────────────────────────────────────

	@Test
	public void testQ1Addition_ValidInputs() {
		Assert.assertEquals(3.0, MathQuestionService.q1Addition("1", "2"), 0);
	}

	@Test
	public void testQ1Addition_NegativeNumbers() {
		Assert.assertEquals(-1.0, MathQuestionService.q1Addition("-3", "2"), 0);
	}

	@Test
	public void testQ1Addition_ZeroValues() {
		Assert.assertEquals(0.0, MathQuestionService.q1Addition("0", "0"), 0);
	}

	@Test
	public void testQ1Addition_Number1Empty() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("", "2")));
	}

	@Test
	public void testQ1Addition_Number2Empty() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("5", "")));
	}

	@Test
	public void testQ1Addition_BothEmpty() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("", "")));
	}

	@Test
	public void testQ1Addition_NullInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition(null, "2")));
	}

	@Test
	public void testQ1Addition_NonNumericInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q1Addition("abc", "2")));
	}

	// ── Q2 Subtraction ───────────────────────────────────────────

	@Test
	public void testQ2Subtraction_ValidInputs() {
		Assert.assertEquals(3.0, MathQuestionService.q2Subtraction("5", "2"), 0);
	}

	@Test
	public void testQ2Subtraction_ResultNegative() {
		Assert.assertEquals(-2.0, MathQuestionService.q2Subtraction("3", "5"), 0);
	}

	@Test
	public void testQ2Subtraction_ZeroValues() {
		Assert.assertEquals(0.0, MathQuestionService.q2Subtraction("0", "0"), 0);
	}

	@Test
	public void testQ2Subtraction_Number1Empty() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q2Subtraction("", "2")));
	}

	@Test
	public void testQ2Subtraction_Number2Empty() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q2Subtraction("5", "")));
	}

	@Test
	public void testQ2Subtraction_NullInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q2Subtraction(null, null)));
	}

	@Test
	public void testQ2Subtraction_NonNumericInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q2Subtraction("5", "xyz")));
	}

	// ── Q3 Multiplication ────────────────────────────────────────

	@Test
	public void testQ3Multiplication_ValidInputs() {
		Assert.assertEquals(12.0, MathQuestionService.q3Multiplication("3", "4"), 0);
	}

	@Test
	public void testQ3Multiplication_ByZero() {
		Assert.assertEquals(0.0, MathQuestionService.q3Multiplication("5", "0"), 0);
	}

	@Test
	public void testQ3Multiplication_NegativeNumbers() {
		Assert.assertEquals(-6.0, MathQuestionService.q3Multiplication("-2", "3"), 0);
	}

	@Test
	public void testQ3Multiplication_BothNegative() {
		Assert.assertEquals(6.0, MathQuestionService.q3Multiplication("-2", "-3"), 0);
	}

	@Test
	public void testQ3Multiplication_Number1Empty() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication("", "4")));
	}

	@Test
	public void testQ3Multiplication_Number2Empty() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication("3", "")));
	}

	@Test
	public void testQ3Multiplication_NullInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication(null, "4")));
	}

	@Test
	public void testQ3Multiplication_NonNumericInput() {
		Assert.assertTrue(Double.isNaN(MathQuestionService.q3Multiplication("3", "abc")));
	}
}

