import java.util.ArrayList;
public class ElseParser {
	// Fields
	private final int start;
	private final int end;
	private ArrayList<Token> elseCondition;
		
	public ElseParser(int start, int end) {
		this.start = start;
		this.end = end;
		elseCondition = new ArrayList<Token>();
		elseCondition.add(new Token("ຈິງ", "BOOLEAN"));
		elseCondition = MyExpressionParser.ParseCondition(elseCondition);
	}
		
	public ArrayList<Token> GetCondition() {
		return elseCondition;
	}
		
	public int GetStartBlock() {
		return start;
	}
		
	public int GetEndBlock() {
		return end;
	}
}