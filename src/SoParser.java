import java.util.ArrayList;
public class SoParser {
	// Fields
	private final int start;
	private final int end;
	private ArrayList<Token> soCondition;
	
	public SoParser(int start, int end, ArrayList<Token> inputCondition) {
		this.start = start;
		this.end = end;
		soCondition = MyExpressionParser.ParseCondition(inputCondition);
	}
	
	public ArrayList<Token> GetCondition() {
		return soCondition;
	}
	
	public int GetStartBlock() {
		return start;
	}
	
	public int GetEndBlock() {
		return end;
	}
}