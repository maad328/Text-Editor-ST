package bll;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import dal.IFacadeDAO;
import dto.Documents;
import dto.Pages;
import pl.EditorPO;

public class EditorBO implements IEditorBO {
	private static final Logger LOGGER = LogManager.getLogger(EditorPO.class);

	private IFacadeDAO db;

	public EditorBO(IFacadeDAO db) {
		this.db = db;
	}

	@Override
	public boolean createFile(String nameOfFile, String content) {
		try {
			return db.createFileInDB(nameOfFile, content);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error(e.getMessage());
			return false;
		}
	}

@Override
	public boolean updateFile(int id, String fileName, int pageNumber, String content) {
		try {
			// Phase A Fix: Auto-Save Trigger Logic
			// Node 1: Calculate Word Count
			int wordCount = 0;
			if (content != null && !content.trim().isEmpty()) {
				wordCount = content.trim().split("\\s+").length;
			}

			// Node 2: Decision (Check if > 500)
			if (wordCount > 500) {
				// Node 3: Save Action
				return db.updateFileInDB(id, fileName, pageNumber, content);
			} else {
				// Node 4: Skip Save (Negative Path)
				LOGGER.info("Auto-Save skipped. Word count " + wordCount + " is not > 500.");
				return false; 
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error(e.getMessage());
			return false;
		}
	}

	@Override
	public boolean deleteFile(int id) {
		try {
			return db.deleteFileInDB(id);
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error(e.getMessage());
			return false;
		}
	}

	@Override
	public boolean importTextFiles(File file, String fileName) {
		StringBuilder fileContent = new StringBuilder();
		String fileExtension = getFileExtension(fileName);
		BufferedReader reader;
		try {
			reader = new BufferedReader(new FileReader(file));
			String line;

			while ((line = reader.readLine()) != null) {
				fileContent.append(line).append("\n");
			}
			reader.close();

			if (fileExtension.equalsIgnoreCase("txt") || fileExtension.equalsIgnoreCase("md5")) {
				return db.createFileInDB(fileName, fileContent.toString());
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.error(e.getMessage());
		}
		return false;
	}

	@Override
	public Documents getFile(int id) {
		List<Documents> docs = getAllFiles();
		for (int i = 0; i < docs.size(); i++) {
			if (id == docs.get(i).getId()) {
				return docs.get(i);
			}
		}
		return null;
	}

	@Override
	public String getFileExtension(String fileName) {
		int lastIndexOfDot = fileName.lastIndexOf('.');
		return (lastIndexOfDot == -1) ? "" : fileName.substring(lastIndexOfDot + 1);
	}

	@Override
	public List<Documents> getAllFiles() {
		return db.getFilesFromDB();
	}

	@Override
	public String transliterate(int pageId, String arabicText) {
		return db.transliterateInDB(pageId, arabicText);
	}

	@Override
	public List<String> searchKeyword(String keyword) {

		return SearchWord.searchKeyword(keyword, getAllFiles());
	}

	@Override
	public Map<String, String> lemmatizeWords(String text) {
		// TODO Auto-generated method stub
		return db.lemmatizeWords(text);
	}

	@Override
	public Map<String, List<String>> extractPOS(String text) {
		// TODO Auto-generated method stub
		return db.extractPOS(text);
	}

	@Override
	public Map<String, String> extractRoots(String text) {
		// TODO Auto-generated method stub
		return db.extractRoots(text);
	}

	@Override
	public double performTFIDF(List<String> unSelectedDocsContent, String selectedDocContent) {
		return db.performTFIDF(unSelectedDocsContent, selectedDocContent);
	}

	@Override
	public Map<String, Double> performPMI(String content) {

		return db.performPMI(content);
	}

	@Override
	public Map<String, Double> performPKL(String content) {
		return db.performPKL(content);
	}

	@Override
	public Map<String, String> stemWords(String text) {
		// TODO Auto-generated method stub
		return db.stemWords(text);
	}

	@Override
	public Map<String, String> segmentWords(String text) {
		// TODO Auto-generated method stub
		return db.segmentWords(text);
	}

}
