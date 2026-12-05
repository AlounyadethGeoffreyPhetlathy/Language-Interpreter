import java.util.ArrayList;
public class ForParser implements IParser {
	// Fields
	private final int start;
	private final int end;
	private ArrayList<ArrayList<Token>> initialActions = new ArrayList<ArrayList<Token>>();
	private ArrayList<Token> forCondition;
	private ArrayList<Token> endAction;
	private boolean result;
	private boolean initialComplete = false;
	private ArrayList<String> loopVariableList = new ArrayList<String>();
	
	public ForParser(int start, int end, ArrayList<ArrayList<Token>> inputCondition) {
		this.start = start;
		this.end = end;
		forCondition = MyExpressionParser.ParseCondition(inputCondition.get(inputCondition.size()-2));
		endAction = inputCondition.get(inputCondition.size()-1);
		for (int i = 0; i < inputCondition.size()-2; i++) {
			initialActions.add(inputCondition.get(i));
		}
	}
		
	@Override
	public boolean EvaluateCondition(MyHashMap mhmInstance, ArrayList<Token> condition) {
		int bracketCount = 0;
		int startPar = -1;
		int endPar =  -1;
		String value = "";
		int tokenIndex = 0;
		
		// Evaluate commands first
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
				case "READ_VARIABLE":
				value = mhmInstance.GetEntry(mhmInstance.Hash(condition.get(tokenIndex).GetValue()), condition.get(tokenIndex).GetValue()).value.GetValue();
				condition.set(tokenIndex, new Token(value, "VALUE"));
				break;
			}
			tokenIndex++;
		}
			
		// Evaluate parentheses second
		tokenIndex = 0;
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
			case "OPEN_PARENTHESE":
				bracketCount++;
				if (startPar == -1) {
					startPar = tokenIndex;
				}
				break;
			case "CLOSE_PARENTHESE":
				bracketCount--;
				if (endPar == -1 && startPar != -1 && bracketCount == 0) {
					endPar = tokenIndex;
				}
				break;
			}
			if (startPar != -1 && endPar != -1) {
				ArrayList<Token> subCondition = new ArrayList<Token>();
				for (int i = startPar+1; i < endPar; i++) {
					subCondition.add(condition.get(i));
				}
				Token subResult = EvaluateCondition(mhmInstance, subCondition) ? new Token("ຈິງ", "VALUE") : new Token("ຜິດ", "VALUE");
				condition.set(startPar, subResult);
				for (int i = startPar+1; i <= endPar; i++) {
					condition.remove(startPar+1);
				}
				tokenIndex = startPar;
				startPar = -1;
				endPar = -1;
			}
			tokenIndex++;
		}
			
		// Evaluate comparisons third
		tokenIndex = 0;
		String valueSTR1 = "";
		String valueSTR2 = "";
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
			case "EQUALS_STRING":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (valueSTR1.equals(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "EQUALS_INTEGER":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Integer.parseInt(valueSTR1) == Integer.parseInt(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
				case "EQUALS_FLOAT":
					valueSTR1 = condition.get(tokenIndex-1).GetValue();
					valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Float.parseFloat(valueSTR1) == Float.parseFloat(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "NOTEQUALS_STRING":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (!valueSTR1.equals(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "NOTEQUALS_INTEGER":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Integer.parseInt(valueSTR1) != Integer.parseInt(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "NOTEQUALS_FLOAT":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Float.parseFloat(valueSTR1) != Float.parseFloat(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "LESSTHAN_INTEGER":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Integer.parseInt(valueSTR1) < Integer.parseInt(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "LESSTHAN_FLOAT":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Float.parseFloat(valueSTR1) < Float.parseFloat(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "LESSOREQUAL_INTEGER":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Integer.parseInt(valueSTR1) <= Integer.parseInt(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "LESSOREQUAL_FLOAT":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Float.parseFloat(valueSTR1) <= Float.parseFloat(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "GREATERTHAN_INTEGER":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Integer.parseInt(valueSTR1) > Integer.parseInt(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "GREATERTHAN_FLOAT":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Float.parseFloat(valueSTR1) > Float.parseFloat(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "GREATEROREQUAL_INTEGER":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Integer.parseInt(valueSTR1) >= Integer.parseInt(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			case "GREATEROREQUAL_FLOAT":
				valueSTR1 = condition.get(tokenIndex-1).GetValue();
				valueSTR2 = condition.get(tokenIndex+1).GetValue();
				if (Float.parseFloat(valueSTR1) >= Float.parseFloat(valueSTR2)) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			}
			tokenIndex++;
		}
			
		// Evaluate logical NOT forth
		tokenIndex = 0;
		Token booltoken1;
		Token booltoken2;
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
			case "NOT":
				booltoken1 = condition.get(tokenIndex+1);
				if (!booltoken1.GetValue().equals("ຈິງ")) {
					condition.set(tokenIndex, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex+1);
				}
				else {
					condition.set(tokenIndex, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex+1);
				}
				break;
			}
			tokenIndex++;
		}
			
		// Evaluate logical AND fifth
		tokenIndex = 0;
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
			case "AND":
				booltoken1 = condition.get(tokenIndex-1);
				booltoken2 = condition.get(tokenIndex+1);
				if (booltoken1.GetValue().equals("ຈິງ") && booltoken2.GetValue().equals("ຈິງ")) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			}
			tokenIndex++;
		}
			
		// Evaluate logical OR sixth
		tokenIndex = 0;
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
			case "OR":
				booltoken1 = condition.get(tokenIndex-1);
				booltoken2 = condition.get(tokenIndex+1);
				if (booltoken1.GetValue().equals("ຈິງ") || booltoken2.GetValue().equals("ຈິງ")) {
					condition.set(tokenIndex-1, new Token("ຈິງ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				else {
					condition.set(tokenIndex-1, new Token("ຜິດ", "VALUE"));
					condition.remove(tokenIndex);
					condition.remove(tokenIndex);
				}
				break;
			}
			tokenIndex++;
		}
			
		// Final value
		switch (condition.get(0).GetValue()) {
		case "ຈິງ":
			result = true;
			break;
		case "ຜິດ":
			result = false;
			break;
		}
			
		// Return the boolean value
		return result;
	}
	
	public ArrayList<Token> GetEndAction() {
		return endAction;
	}
	
	public ArrayList<ArrayList<Token>> GetInitialActions() {
		return initialActions;
	}
		
	public ArrayList<Token> GetForCondition() {
		return forCondition;
	}
	
	public boolean InitialStatus() {
		return initialComplete;
	}
	
	public void MarkInitialComplete() {
		initialComplete = true;
	}
	
	public void AddLoopVariable(String variableName) {
		loopVariableList.add(variableName);
	}
	
	public ArrayList<String> GetLoopVariables() {
		return loopVariableList;
	}
		
	public int GetStartBlock() {
		return start;
	}
		
	public int GetEndBlock() {
		return end;
	}
}
