package bll;

import java.io.File;

public class ImportCommand implements Command {
	private IEditorBO editor;
	private File file;
	private String fileName;

	public ImportCommand(IEditorBO editor, File file, String fileName) {
		this.editor = editor;
		this.file = file;
		this.fileName = fileName;
	}

	@Override
	public boolean execute() {
		return editor.importTextFiles(file, fileName);
	}
}
