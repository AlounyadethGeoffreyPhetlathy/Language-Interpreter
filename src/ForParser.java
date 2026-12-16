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
		Token value;
		int tokenIndex = 0;
		
		// Evaluate commands first
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
				case "READ_VARIABLE":
				value = mhmInstance.GetEntry(mhmInstance.Hash(condition.get(tokenIndex).GetValue()), condition.get(tokenIndex).GetValue()).value;
				condition.set(tokenIndex, value);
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
				Token subResult = EvaluateCondition(mhmInstance, subCondition) ? new Token("ຈິງ", "BOOLEAN") : new Token("ຜິດ", "BOOLEAN");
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
			case "NOTEQUALS_STRING":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "String");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "String");
				if (!valueSTR1.equals(valueSTR2)) {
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
			case "NOTEQUALS_CHARACTER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Character");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Character");
				if (!valueSTR1.GetValue().equals(valueSTR2.GetValue())) {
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
			case "NOTEQUALS_INTEGER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) != Integer.parseInt(valueSTR2.GetValue())) {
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
			case "NOTEQUALS_FLOAT":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Float");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Float");
				if (Float.parseFloat(valueSTR1.GetValue()) != Float.parseFloat(valueSTR2.GetValue())) {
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
			case "NOTEQUALS_BOOLEAN":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Boolean");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				if (!valueSTR1.GetValue().equals(valueSTR2.GetValue())) {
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
			case "LESSTHAN_STRING":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "String");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "String");
				boolean se1 = false;
				for (int i = 0; i < valueSTR1.GetValue().length(); i++) {
					if (valueSTR1.GetValue().charAt(i) < valueSTR2.GetValue().charAt(i)) {
						se1 = true;
						break;
					}
					else if (valueSTR1.GetValue().charAt(i) == valueSTR2.GetValue().charAt(i)) {
						continue;
					}
					else {
						break;
					}
				}
				if (se1) {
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
			case "LESSTHAN_CHARACTER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Character");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Character");
				if (valueSTR1.GetValue().charAt(0) < valueSTR2.GetValue().charAt(0)) {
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
			case "LESSTHAN_INTEGER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) < Integer.parseInt(valueSTR2.GetValue())) {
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
			case "LESSTHAN_FLOAT":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Float");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Float");
				if (Float.parseFloat(valueSTR1.GetValue()) < Float.parseFloat(valueSTR2.GetValue())) {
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
			case "LESSTHAN_BOOLEAN":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Boolean");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) < Integer.parseInt(valueSTR2.GetValue())) {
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
			case "LESSOREQUAL_STRING":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "String");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "String");
				boolean se2 = false;
				for (int i = 0; i < valueSTR1.GetValue().length(); i++) {
					if (valueSTR1.GetValue().charAt(i) <= valueSTR2.GetValue().charAt(i)) {
						se2 = true;
						break;
					}
					else if (valueSTR1.GetValue().charAt(i) > valueSTR2.GetValue().charAt(i)) {
						break;
					}
				}
				if (se2) {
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
			case "LESSOREQUAL_CHARACTER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Character");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Character");
				if (valueSTR1.GetValue().charAt(0) <= valueSTR2.GetValue().charAt(0)) {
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
			case "LESSOREQUAL_INTEGER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) <= Integer.parseInt(valueSTR2.GetValue())) {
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
			case "LESSOREQUAL_FLOAT":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Float");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Float");
				if (Float.parseFloat(valueSTR1.GetValue()) <= Float.parseFloat(valueSTR2.GetValue())) {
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
			case "LESSOREQUAL_BOOLEAN":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Boolean");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) <= Integer.parseInt(valueSTR2.GetValue())) {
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
			case "GREATERTHAN_STRING":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "String");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "String");
				boolean se3 = false;
				for (int i = 0; i < valueSTR1.GetValue().length(); i++) {
					if (valueSTR1.GetValue().charAt(i) > valueSTR2.GetValue().charAt(i)) {
						se3 = true;
						break;
					}
					else if (valueSTR1.GetValue().charAt(i) == valueSTR2.GetValue().charAt(i)) {
						continue;
					}
					else {
						break;
					}
				}
				if (se3) {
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
			case "GREATERTHAN_CHARACTER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Character");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Character");
				if (valueSTR1.GetValue().charAt(0) > valueSTR2.GetValue().charAt(0)) {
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
			case "GREATERTHAN_INTEGER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) > Integer.parseInt(valueSTR2.GetValue())) {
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
			case "GREATERTHAN_FLOAT":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Float");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Float");
				if (Float.parseFloat(valueSTR1.GetValue()) > Float.parseFloat(valueSTR2.GetValue())) {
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
			case "GREATERTHAN_BOOLEAN":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Boolean");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) > Integer.parseInt(valueSTR2.GetValue())) {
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
			case "GREATEROREQUAL_STRING":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "String");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "String");
				boolean se4 = false;
				for (int i = 0; i < valueSTR1.GetValue().length(); i++) {
					if (valueSTR1.GetValue().charAt(i) >= valueSTR2.GetValue().charAt(i)) {
						se4 = true;
						break;
					}
					else if (valueSTR1.GetValue().charAt(i) < valueSTR2.GetValue().charAt(i)) {
						break;
					}
				}
				if (se4) {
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
			case "GREATEROREQUAL_CHARACTER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Character");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Character");
				if (valueSTR1.GetValue().charAt(0) >= valueSTR2.GetValue().charAt(0)) {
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
			case "GREATEROREQUAL_INTEGER":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) >= Integer.parseInt(valueSTR2.GetValue())) {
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
			case "GREATEROREQUAL_FLOAT":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Float");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Float");
				if (Float.parseFloat(valueSTR1.GetValue()) >= Float.parseFloat(valueSTR2.GetValue())) {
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
			case "GREATEROREQUAL_BOOLEAN":
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Boolean");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				valueSTR1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Integer");
				valueSTR2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Integer");
				if (Integer.parseInt(valueSTR1.GetValue()) >= Integer.parseInt(valueSTR2.GetValue())) {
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
		
		// Evaluate logical NOT forth
		tokenIndex = 0;
		Token booltoken1;
		Token booltoken2;
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
			case "NOT":
				booltoken1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				if (!booltoken1.GetValue().equals("ຈິງ")) {
					condition.set(tokenIndex, new Token("ຈິງ", "BOOLEAN"));
					condition.remove(tokenIndex+1);
				}
				else {
					condition.set(tokenIndex, new Token("ຜິດ", "BOOLEAN"));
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
				booltoken1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Boolean");
				booltoken2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				if (booltoken1.GetValue().equals("ຈິງ") && booltoken2.GetValue().equals("ຈິງ")) {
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
		
		// Evaluate logical OR sixth
		tokenIndex = 0;
		while (tokenIndex < condition.size()) {
			switch (condition.get(tokenIndex).GetType()) {
			case "OR":
				booltoken1 = MyTokenConversion.ConvertToken(condition.get(tokenIndex-1), "Boolean");
				booltoken2 = MyTokenConversion.ConvertToken(condition.get(tokenIndex+1), "Boolean");
				if (booltoken1.GetValue().equals("ຈິງ") || booltoken2.GetValue().equals("ຈິງ")) {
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
