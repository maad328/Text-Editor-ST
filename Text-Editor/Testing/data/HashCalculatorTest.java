package data;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import dal.HashCalculator;

public class HashCalculatorTest {

	// ==================== HASHING INTEGRITY TESTS ====================

	@Test
	@DisplayName("Test: Same text produces same hash (consistency)")
	public void testSameTextProducesSameHash() throws Exception {
		String text = "Hello World";
		String hash1 = HashCalculator.calculateHash(text);
		String hash2 = HashCalculator.calculateHash(text);

		assertEquals(hash1, hash2, "Same text should always produce the same hash");
	}

	@Test
	@DisplayName("Test: Different text produces different hash")
	public void testDifferentTextProducesDifferentHash() throws Exception {
		String original = "Original content";
		String edited = "Edited content";

		String hashOriginal = HashCalculator.calculateHash(original);
		String hashEdited = HashCalculator.calculateHash(edited);

		assertNotEquals(hashOriginal, hashEdited,
				"Editing a file should change the hash");
	}

	@Test
	@DisplayName("Test: Hash is not null or empty")
	public void testHashNotNullOrEmpty() throws Exception {
		String hash = HashCalculator.calculateHash("some text");

		assertNotNull(hash, "Hash should not be null");
		assertFalse(hash.isEmpty(), "Hash should not be empty");
	}

	@Test
	@DisplayName("Test: MD5 hash should be 32 hex characters")
	public void testHashLength() throws Exception {
		String hash = HashCalculator.calculateHash("test");

		assertEquals(32, hash.length(),
				"MD5 hash should be exactly 32 hex characters");
	}

	@Test
	@DisplayName("Test: Hash only contains valid hex characters")
	public void testHashContainsOnlyHexCharacters() throws Exception {
		String hash = HashCalculator.calculateHash("test");

		assertTrue(hash.matches("[0-9A-F]+"),
				"Hash should only contain uppercase hex characters (0-9, A-F)");
	}

	@Test
	@DisplayName("Test: Small text change produces completely different hash")
	public void testSmallEditChangesHash() throws Exception {
		String original = "The quick brown fox";
		String slightlyEdited = "The quick brown Fox"; // only 'f' -> 'F'

		String hashOriginal = HashCalculator.calculateHash(original);
		String hashEdited = HashCalculator.calculateHash(slightlyEdited);

		assertNotEquals(hashOriginal, hashEdited,
				"Even a small edit should change the hash completely");
	}

	@Test
	@DisplayName("Test: Arabic text hashing works correctly")
	public void testArabicTextHashing() throws Exception {
		String arabicText = "بسم الله الرحمن الرحيم";

		String hash = HashCalculator.calculateHash(arabicText);

		assertNotNull(hash, "Hash of Arabic text should not be null");
		assertEquals(32, hash.length(), "Arabic text hash should be 32 characters");
	}

	@Test
	@DisplayName("Test: Empty string produces a valid hash")
	public void testEmptyStringHash() throws Exception {
		String hash = HashCalculator.calculateHash("");

		assertNotNull(hash, "Empty string should still produce a hash");
		assertEquals(32, hash.length(), "Empty string hash should be 32 characters");
	}
}
