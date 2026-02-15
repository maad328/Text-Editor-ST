package bll;

public class ExportCommand implements Command {
	private IEditorBO editor;
	private int fileId;
	private String fileName;
	private int pageNumber;
	private String content;

	public ExportCommand(IEditorBO editor, int fileId, String fileName, int pageNumber, String content) {
		this.editor = editor;
		this.fileId = fileId;
		this.fileName = fileName;
		this.pageNumber = pageNumber;
		this.content = content;
	}

	@Override
	public boolean execute() {
		return editor.updateFile(fileId, fileName, pageNumber, content);
	}
}
