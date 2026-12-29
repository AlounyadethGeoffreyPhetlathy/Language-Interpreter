import java.util.ArrayList;
public class CaseParser {
	// Fields
	private final int start;
	private final int end;
	private ArrayList<Token> caseValues;
	
	public CaseParser(int start, int end, ArrayList<Token> caseValues) {
		this.start = start;
		this.end = end;
		this.caseValues = caseValues;
	}
	
	public ArrayList<Token> GetValues() {
		return caseValues;
	}
	
	public int GetStartBlock() {
		return start;
	}
	
	public int GetEndBlock() {
		return end;
	}
}