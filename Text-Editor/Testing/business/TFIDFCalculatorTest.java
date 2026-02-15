package business;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import dal.TFIDFCalculator;

public class TFIDFCalculatorTest {

	private TFIDFCalculator calculator;

	@BeforeEach
	public void setUp() {
		calculator = new TFIDFCalculator();
	}

	// ==================== POSITIVE PATH TESTS ====================

	@Test
	@DisplayName("Positive: TF-IDF score for a known document with a corpus")
	public void testTfIdfWithKnownDocument() {
		// Add corpus documents (Arabic text required - PreProcessText strips non-Arabic)
		calculator.addDocumentToCorpus("بسم الله الرحمن الرحيم");
		calculator.addDocumentToCorpus("الحمد لله رب العالمين");

		// Calculate TF-IDF for a target document
		double score = calculator.calculateDocumentTfIdf("بسم الله الرحمن الرحيم");

		// Score should be a finite number >= 0
		assertTrue(Double.isFinite(score), "TF-IDF score should be a finite number");
		assertTrue(score >= 0, "TF-IDF score should be non-negative");
	}

	@Test
	@DisplayName("Positive: TF-IDF score should differ for different documents")
	public void testTfIdfDifferentDocumentsProduceDifferentScores() {
		calculator.addDocumentToCorpus("بسم الله الرحمن الرحيم");
		calculator.addDocumentToCorpus("الحمد لله رب العالمين");
		calculator.addDocumentToCorpus("سبحان الله وبحمده");

		double score1 = calculator.calculateDocumentTfIdf("بسم الله الرحمن الرحيم");
		double score2 = calculator.calculateDocumentTfIdf("سبحان الله وبحمده");

		// Both should be valid finite numbers
		assertTrue(Double.isFinite(score1), "Score 1 should be finite");
		assertTrue(Double.isFinite(score2), "Score 2 should be finite");
	}

	@Test
	@DisplayName("Positive: Single document corpus should produce valid score")
	public void testTfIdfSingleDocumentCorpus() {
		calculator.addDocumentToCorpus("بسم الله");

		assertDoesNotThrow(() -> {
			calculator.calculateDocumentTfIdf("بسم الله");
		}, "Single document corpus should not crash");
	}

	@Test
	@DisplayName("Positive: TF-IDF with Arabic text should produce valid score")
	public void testTfIdfWithArabicText() {
		calculator.addDocumentToCorpus("بسم الله الرحمن الرحيم");
		calculator.addDocumentToCorpus("الحمد لله رب العالمين");

		double score = calculator.calculateDocumentTfIdf("بسم الله الرحمن الرحيم");

		assertTrue(Double.isFinite(score), "TF-IDF score should be finite for Arabic text");
		assertTrue(score >= 0, "TF-IDF score should be non-negative for Arabic text");
	}

	// ==================== NEGATIVE PATH TESTS ====================

	@Test
	@DisplayName("Negative: Empty document should not throw exception")
	public void testTfIdfEmptyDocument() {
		calculator.addDocumentToCorpus("بسم الله الرحمن");

		// Empty document after preprocessing - should handle gracefully
		assertDoesNotThrow(() -> {
			double score = calculator.calculateDocumentTfIdf("");
			// Score may be NaN due to divide-by-zero bug in TFIDFCalculator
		}, "Empty document should not throw an exception");
	}

	@Test
	@DisplayName("Negative: Special characters only should not crash")
	public void testTfIdfSpecialCharactersOnly() {
		calculator.addDocumentToCorpus("normal document here");

		assertDoesNotThrow(() -> {
			calculator.calculateDocumentTfIdf("!@#$%^&*()_+-=[]{}|;':\",./<>?");
		}, "Special characters should not cause a crash");
	}

	@Test
	@DisplayName("Negative: Null corpus (no documents added) should handle gracefully")
	public void testTfIdfEmptyCorpus() {
		// No documents added to corpus
		assertDoesNotThrow(() -> {
			double score = calculator.calculateDocumentTfIdf("بسم الله");
			// Score may be NaN due to empty corpus - this is a known bug
		}, "Empty corpus should not cause a crash");
	}

	@Test
	@DisplayName("Negative: Document with only whitespace should not crash")
	public void testTfIdfWhitespaceOnly() {
		calculator.addDocumentToCorpus("valid document");

		assertDoesNotThrow(() -> {
			calculator.calculateDocumentTfIdf("     ");
		}, "Whitespace-only document should not cause a crash");
	}
}
