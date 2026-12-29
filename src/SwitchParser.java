import java.util.ArrayList;
public class SwitchParser implements IParser {
	// Fields
	private final int start;
	private final int end;
	private Token switchValue;
	private boolean result;
	
	// Case and default statements
	private ArrayList<CaseParser> cases = new ArrayList<CaseParser>();
	private DefaultParser defaultCase = null;
	
	public SwitchParser(int start, int end, Token inputValue) {
		this.start = start;
		this.end = end;
		switchValue = inputValue;
	}
	
	@Override
	public boolean EvaluateCondition(MyHashMap mhmInstance, ArrayList<Token> condition) {
		// Match values
		int tokenIndex = 0;
		Token valueSTR1 = null;
		Token valueSTR2 = null;
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
			case "EQUALS_STRING":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "String");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "String");
				if (valueSTR1.GetValue().equals(valueSTR2.GetValue())) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "EQUALS_CHARACTER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Character");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Character");
				if (valueSTR1.GetValue().equals(valueSTR2.GetValue())) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "EQUALS_INTEGER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) == Integer.parseInt(valueSTR2.GetValue())) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "EQUALS_FLOAT":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Float");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Float");
				if (Float.parseFloat(valueSTR1.GetValue()) == Float.parseFloat(valueSTR2.GetValue())) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "EQUALS_BOOLEAN":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Boolean");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				if (valueSTR1.GetValue().equals(valueSTR2.GetValue())) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "BOOLEAN"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			}
			tokenIndex++;
		}
		
		// Final value
		switch (MyTokenConversion.ConvertToken(condition.get(0), "Boolean").GetValue()) {
		case "ຈິງ":
			result = true;
			break;
		case "ຜິດ":
			result = false;
			break;
		}
		
		return result;
	}
	
	public int GetStartBlock() {
		return start;
	}
	
	public int GetEndBlock() {
		return end;
	}
	
	public Token GetSwitchValue() {
		return switchValue;
	}
	
	// Case and Default
	public CaseParser GetCaseStatement(int index) {
		return cases.get(index);
	}
	
	public void AddCaseStatement(CaseParser singleCase) {
		cases.add(singleCase);
	}
	
	public boolean HasNextCaseStatement(int index) {
		return index < cases.size();
	}
	
	public DefaultParser GetDefaultStatement() {
		return defaultCase;
	}
	
	public void SetDefaultStatement(DefaultParser finalCase) {
		defaultCase = finalCase;
	}
	
	public boolean HasDefaultStatement() {
		return defaultCase != null;
	}
}