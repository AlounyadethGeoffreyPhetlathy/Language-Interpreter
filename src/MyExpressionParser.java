import java.util.ArrayList;

public class MyExpressionParser {
	public static ArrayList<Token> ParseCondition(ArrayList<Token> unformattedCondition) {
		ArrayList<Token> formattedCondition = new ArrayList<Token>();
		for (int i = 0; i < unformattedCondition.size(); i++) {
			if (unformattedCondition.get(i).GetType().equals("COMMAND")) {
				switch(unformattedCondition.get(i).GetValue()) {
				case "ອ່ານ": // Read variable
					if (unformattedCondition.get(i+1).GetType() != "VARIABLE") throw new RuntimeException("Invalid command argument for READ_VARIABLE");
					formattedCondition.add(new Token(unformattedCondition.get(i+1).GetValue(), "READ_VARIABLE"));
					i++;
					break;
				}
			}
			else if (unformattedCondition.get(i).GetType().equals("KEYWORD")) {
				switch(unformattedCondition.get(i).GetValue()) {
				case "ເທົ່າກັບ": // ==
					if (!(unformattedCondition.get(i+1).GetValue().equals("STRING") || unformattedCondition.get(i+1).GetValue().equals("CHARACTER") || unformattedCondition.get(i+1).GetValue().equals("INTEGER") || unformattedCondition.get(i+1).GetValue().equals("FLOAT") || unformattedCondition.get(i+1).GetValue().equals("BOOLEAN"))) throw new RuntimeException("Invalid keyword argument for EQUALS");
					if (unformattedCondition.get(i+1).GetValue().equals("STRING")) formattedCondition.add(new Token("STRING", "EQUALS_STRING"));
					else if (unformattedCondition.get(i+1).GetValue().equals("CHARACTER")) formattedCondition.add(new Token("CHARACTER", "EQUALS_CHARACTER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("INTEGER")) formattedCondition.add(new Token("INTEGER", "EQUALS_INTEGER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("FLOAT")) formattedCondition.add(new Token("FLOAT", "EQUALS_FLOAT"));
					else if (unformattedCondition.get(i+1).GetValue().equals("BOOLEAN")) formattedCondition.add(new Token("BOOLEAN", "EQUALS_BOOLEAN"));
					i++;
					break;
				case "ບໍ່ເທົ່າກັບ": // !=
					if (!(unformattedCondition.get(i+1).GetValue().equals("STRING") || unformattedCondition.get(i+1).GetValue().equals("CHARACTER") || unformattedCondition.get(i+1).GetValue().equals("INTEGER") || unformattedCondition.get(i+1).GetValue().equals("FLOAT") || unformattedCondition.get(i+1).GetValue().equals("BOOLEAN"))) throw new RuntimeException("Invalid keyword argument for NOTEQUALS");
					if (unformattedCondition.get(i+1).GetValue().equals("STRING")) formattedCondition.add(new Token("STRING", "NOTEQUALS_STRING"));
					else if (unformattedCondition.get(i+1).GetValue().equals("CHARACTER")) formattedCondition.add(new Token("CHARACTER", "NOTEQUALS_CHARACTER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("INTEGER")) formattedCondition.add(new Token("INTEGER", "NOTEQUALS_INTEGER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("FLOAT")) formattedCondition.add(new Token("FLOAT", "NOTEQUALS_FLOAT"));
					else if (unformattedCondition.get(i+1).GetValue().equals("BOOLEAN")) formattedCondition.add(new Token("BOOLEAN", "NOTEQUALS_BOOLEAN"));
					i++;
					break;
				case "ນ້ອຍກວ່າ": // <
					if (!(unformattedCondition.get(i+1).GetValue().equals("STRING") || unformattedCondition.get(i+1).GetValue().equals("CHARACTER") || unformattedCondition.get(i+1).GetValue().equals("INTEGER") || unformattedCondition.get(i+1).GetValue().equals("FLOAT") || unformattedCondition.get(i+1).GetValue().equals("BOOLEAN"))) throw new RuntimeException("Invalid keyword argument for LESSTHAN");
					if (unformattedCondition.get(i+1).GetValue().equals("STRING")) formattedCondition.add(new Token("STRING", "LESSTHAN_STRING"));
					else if (unformattedCondition.get(i+1).GetValue().equals("CHARACTER")) formattedCondition.add(new Token("CHARACTER", "LESSTHAN_CHARACTER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("INTEGER")) formattedCondition.add(new Token("INTEGER", "LESSTHAN_INTEGER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("FLOAT")) formattedCondition.add(new Token("FLOAT", "LESSTHAN_FLOAT"));
					else if (unformattedCondition.get(i+1).GetValue().equals("BOOLEAN")) formattedCondition.add(new Token("BOOLEAN", "LESSTHAN_BOOLEAN"));
					i++;
					break;
				case "ນ້ອຍກວ່າຫຼືເທົ່າກັນ": // <=
					if (!(unformattedCondition.get(i+1).GetValue().equals("STRING") || unformattedCondition.get(i+1).GetValue().equals("CHARACTER") || unformattedCondition.get(i+1).GetValue().equals("INTEGER") || unformattedCondition.get(i+1).GetValue().equals("FLOAT") || unformattedCondition.get(i+1).GetValue().equals("BOOLEAN"))) throw new RuntimeException("Invalid keyword argument for LESSOREQUAL");
					if (unformattedCondition.get(i+1).GetValue().equals("STRING")) formattedCondition.add(new Token("STRING", "LESSOREQUAL_STRING"));
					else if (unformattedCondition.get(i+1).GetValue().equals("CHARACTER")) formattedCondition.add(new Token("CHARACTER", "LESSOREQUAL_CHARACTER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("INTEGER")) formattedCondition.add(new Token("INTEGER", "LESSOREQUAL_INTEGER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("FLOAT")) formattedCondition.add(new Token("FLOAT", "LESSOREQUAL_FLOAT"));
					else if (unformattedCondition.get(i+1).GetValue().equals("BOOLEAN")) formattedCondition.add(new Token("BOOLEAN", "LESSOREQUAL_BOOLEAN"));
					i++;
					break;
				case "ຫຼາຍກວ່າ": // >
					if (!(unformattedCondition.get(i+1).GetValue().equals("STRING") || unformattedCondition.get(i+1).GetValue().equals("CHARACTER") || unformattedCondition.get(i+1).GetValue().equals("INTEGER") || unformattedCondition.get(i+1).GetValue().equals("FLOAT") || unformattedCondition.get(i+1).GetValue().equals("BOOLEAN"))) throw new RuntimeException("Invalid keyword argument for GREATERTHAN");
					if (unformattedCondition.get(i+1).GetValue().equals("STRING")) formattedCondition.add(new Token("STRING", "GREATERTHAN_STRING"));
					else if (unformattedCondition.get(i+1).GetValue().equals("CHARACTER")) formattedCondition.add(new Token("CHARACTER", "GREATERTHAN_CHARACTER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("INTEGER")) formattedCondition.add(new Token("INTEGER", "GREATERTHAN_INTEGER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("FLOAT")) formattedCondition.add(new Token("FLOAT", "GREATERTHAN_FLOAT"));
					else if (unformattedCondition.get(i+1).GetValue().equals("BOOLEAN")) formattedCondition.add(new Token("BOOLEAN", "GREATERTHAN_BOOLEAN"));
					i++;
					break;
				case "ຫຼາຍກວ່າຫຼືເທົ່າກັບ": // >=
					if (!(unformattedCondition.get(i+1).GetValue().equals("STRING") || unformattedCondition.get(i+1).GetValue().equals("CHARACTER") || unformattedCondition.get(i+1).GetValue().equals("INTEGER") || unformattedCondition.get(i+1).GetValue().equals("FLOAT") || unformattedCondition.get(i+1).GetValue().equals("BOOLEAN"))) throw new RuntimeException("Invalid keyword argument for GREATEROREQUAL");
					if (unformattedCondition.get(i+1).GetValue().equals("STRING")) formattedCondition.add(new Token("STRING", "GREATEROREQUAL_STRING"));
					else if (unformattedCondition.get(i+1).GetValue().equals("CHARACTER")) formattedCondition.add(new Token("CHARACTER", "GREATEROREQUAL_CHARACTER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("INTEGER")) formattedCondition.add(new Token("INTEGER", "GREATEROREQUAL_INTEGER"));
					else if (unformattedCondition.get(i+1).GetValue().equals("FLOAT")) formattedCondition.add(new Token("FLOAT", "GREATEROREQUAL_FLOAT"));
					else if (unformattedCondition.get(i+1).GetValue().equals("BOOLEAN")) formattedCondition.add(new Token("BOOLEAN", "GREATEROREQUAL_BOOLEAN"));
					i++;
					break;
				case "ແລະ": // &&
					formattedCondition.add(new Token("&&", "AND"));
					break;
				case "ຫຼື": // ||
					formattedCondition.add(new Token("||", "OR"));
					break;
				case "ບໍ່ແມ່ນ": // !
					formattedCondition.add(new Token("!", "NOT"));
					break;
				case "(":
					formattedCondition.add(new Token("(", "OPEN_PARENTHESE"));
					break;
				case ")":
					formattedCondition.add(new Token(")", "CLOSE_PARENTHESE"));
					break;
					
				}
			}
			else {
				formattedCondition.add(unformattedCondition.get(i));
			}
		}
		return formattedCondition;
	}
}
