package bll;

public class TransliterateCommand implements Command {
	private IEditorBO editor;
	private int pageId;
	private String arabicText;
	private String result;

	public TransliterateCommand(IEditorBO editor, int pageId, String arabicText) {
		this.editor = editor;
		this.pageId = pageId;
		this.arabicText = arabicText;
	}

	@Override
	public boolean execute() {
		result = editor.transliterate(pageId, arabicText);
		return result != null;
	}

	public String getResult() {
		return result;
	}
}
