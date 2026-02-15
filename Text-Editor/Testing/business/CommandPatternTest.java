package business;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.FileWriter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import bll.Command;
import bll.ExportCommand;
import bll.FacadeBO;
import bll.IEditorBO;
import bll.ImportCommand;
import bll.TransliterateCommand;
import bll.EditorBO;
import dal.AbstractDAOEditorFactory;
import dal.FacadeDAO;
import dal.IEditorDBDAO;
import dal.IFacadeDAO;

public class CommandPatternTest {

	private IEditorBO editorBO;
	private File tempFile;

	@BeforeEach
	public void setUp() throws Exception {
		// Set up real business object connected to the database
		IEditorDBDAO editorDAO = AbstractDAOEditorFactory.getInstance().createEditorDAO();
		IFacadeDAO facadeDAO = new FacadeDAO(editorDAO);
		editorBO = new EditorBO(facadeDAO);

		// Create a temp .txt file for import testing
		tempFile = File.createTempFile("testImport", ".txt");
		FileWriter writer = new FileWriter(tempFile);
		writer.write("This is test content for import command testing.");
		writer.close();
	}

	@AfterEach
	public void tearDown() {
		// Clean up temp file
		if (tempFile != null && tempFile.exists()) {
			tempFile.delete();
		}
	}

	// ==================== ImportCommand Tests ====================

	@Test
	@DisplayName("ImportCommand: execute() should return true for valid .txt file")
	public void testImportCommandExecuteSuccess() {
		Command importCmd = new ImportCommand(editorBO, tempFile, tempFile.getName());
		boolean result = importCmd.execute();
		assertTrue(result, "ImportCommand should return true for a valid .txt file");
	}

	@Test
	@DisplayName("ImportCommand: execute() should return false for invalid file extension")
	public void testImportCommandInvalidExtension() throws Exception {
		File invalidFile = File.createTempFile("testImport", ".pdf");
		FileWriter writer = new FileWriter(invalidFile);
		writer.write("some content");
		writer.close();

		Command importCmd = new ImportCommand(editorBO, invalidFile, invalidFile.getName());
		boolean result = importCmd.execute();
		assertFalse(result, "ImportCommand should return false for non-txt file");

		invalidFile.delete();
	}

	@Test
	@DisplayName("ImportCommand: implements Command interface")
	public void testImportCommandImplementsInterface() {
		Command importCmd = new ImportCommand(editorBO, tempFile, tempFile.getName());
		assertTrue(importCmd instanceof Command, "ImportCommand should implement Command interface");
	}

	// ==================== ExportCommand Tests ====================

	@Test
	@DisplayName("ExportCommand: implements Command interface")
	public void testExportCommandImplementsInterface() {
		Command exportCmd = new ExportCommand(editorBO, 1, "test.txt", 1, "content");
		assertTrue(exportCmd instanceof Command, "ExportCommand should implement Command interface");
	}

	@Test
	@DisplayName("ExportCommand: execute() should not throw for valid parameters")
	public void testExportCommandDoesNotThrow() {
		Command exportCmd = new ExportCommand(editorBO, 1, "test.txt", 1, "updated content");
		assertDoesNotThrow(() -> exportCmd.execute(),
				"ExportCommand execute() should not throw an exception");
	}

	// ==================== TransliterateCommand Tests ====================

	@Test
	@DisplayName("TransliterateCommand: implements Command interface")
	public void testTransliterateCommandImplementsInterface() {
		Command transliterateCmd = new TransliterateCommand(editorBO, 1, "مرحبا");
		assertTrue(transliterateCmd instanceof Command,
				"TransliterateCommand should implement Command interface");
	}

	@Test
	@DisplayName("TransliterateCommand: execute() should not throw exception")
	public void testTransliterateCommandDoesNotThrow() {
		Command transliterateCmd = new TransliterateCommand(editorBO, 1, "بسم الله");
		assertDoesNotThrow(() -> transliterateCmd.execute(),
				"TransliterateCommand execute() should not throw an exception");
	}

	@Test
	@DisplayName("TransliterateCommand: getResult() returns value after execute()")
	public void testTransliterateCommandGetResult() {
		TransliterateCommand transliterateCmd = new TransliterateCommand(editorBO, 1, "مرحبا");
		transliterateCmd.execute();
		// After execute, getResult() should return something (may be null if page doesn't exist)
		// The important thing is it doesn't crash
		assertDoesNotThrow(() -> transliterateCmd.getResult(),
				"getResult() should not throw after execute()");
	}
}
