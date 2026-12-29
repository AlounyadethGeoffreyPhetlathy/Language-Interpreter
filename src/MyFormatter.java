import java.util.ArrayList;
public class MyFormatter {
	// Fields
	ArrayList<Token> instructionsData = new ArrayList<Token>();
	final String[] KEYWORDS = {"ເທົ່າກັບ", "ບໍ່ເທົ່າກັບ", "ນ້ອຍກວ່າ", "ນ້ອຍກວ່າຫຼືເທົ່າກັນ", "ຫຼາຍກວ່າ", "ຫຼາຍກວ່າຫຼືເທົ່າກັບ", "ແລະ", "ຫຼື", "ບໍ່ແມ່ນ", "(", ")", "ເລກບວກ", "ເລກລົບ", "ເລກຄູນ", "ເລກຫານ", "ສ່ວນທີ່ເຫຼືອ", "ຕໍ່ໄປ", "STRING", "CHARACTER", "INTEGER", "FLOAT", "BOOLEAN"};
	final String[] COMMANDS = {"ຂຽນ", "ຂໍ້ມູນນໍາເຂົ້າ", "ສ້າງ", "ອ່ານ", "ເກັບໄວ້ໃນ", "ປະກອບ", "ຕົວເລກ", "ຄວາມຄິດເຫັນ", "{", "}", "ຖ້າວ່າ", "ດັ່ງນັ້ນ", "ບໍ່ຢ່າງນັ້ນ", "ສະຫຼັບ", "ກໍລະນີ", "ຄ່າເລີ່ມຕົ້ນ", "ໃນຂະນະທີ່", "ສໍາລັບ", "", "ແຕກ", "ສືບຕໍ່"};
	
	public ArrayList<Token> FormatLine(String s) {
		ArrayList<Token> finalArray = new ArrayList<Token>();
		boolean valueDelimiter = false;
		boolean spaceDelimiter = false;
		boolean getCom = false;
		boolean emptyString = false;
		String st = "";
//		int count = 0;
		
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == '\"') { // start of value
				valueDelimiter = !valueDelimiter;
				if (i != 0) if (s.charAt(i-1) == '\"') emptyString = true;
				if (!st.isEmpty() || emptyString) { // end of value
					if (st.length() == 1) instructionsData.add(new Token(st, "CHARACTER"));
					else instructionsData.add(new Token(st, "STRING"));
					st = "";
					emptyString = false;
				}
			}
			else if (valueDelimiter) { // add character in value
				st += s.charAt(i);
			}
			else if (s.charAt(i) != '\s' && s.charAt(i) != '\t') { // text character
				st += s.charAt(i);
				spaceDelimiter = false;
			}
			else if ((s.charAt(i) == '\s' || s.charAt(i) == '\t') && !spaceDelimiter && !st.isEmpty()) { // store characters
				if (!getCom)  {
					instructionsData.add(new Token(st, "COMMAND"));
					getCom = true;
				}
				else if (CheckForCommand(st)) instructionsData.add(new Token(st, "COMMAND"));
				else if (CheckForKeyword(st)) instructionsData.add(new Token(st, "KEYWORD"));
				else if (IsIntegerValue(st)) instructionsData.add(new Token(st, "INTEGER"));
				else if (IsFloatValue(st)) instructionsData.add(new Token(st, "FLOAT"));
				else if (IsBooleanValue(st)) instructionsData.add(new Token(st, "BOOLEAN"));
				else instructionsData.add(new Token(st, "VARIABLE"));
				spaceDelimiter = true;
				st = "";
			}
		}
		if (!st.isEmpty()) {
			if (CheckForCommand(st)) instructionsData.add(new Token(st, "COMMAND"));
			else if (CheckForKeyword(st)) instructionsData.add(new Token(st, "KEYWORD"));
			else if (IsIntegerValue(st)) instructionsData.add(new Token(st, "INTEGER"));
			else if (IsFloatValue(st)) instructionsData.add(new Token(st, "FLOAT"));
			else if (IsBooleanValue(st)) instructionsData.add(new Token(st, "BOOLEAN"));
			else instructionsData.add(new Token(st, "VARIABLE"));
		}
		if (valueDelimiter) throw new RuntimeException("Missing closing quotes");
		if (instructionsData.size() == 0) instructionsData.add(new Token(st, "COMMAND"));
		
		// Debugging code
//		for (int i = 0; i < instructionsData.size(); i++) {
//			System.out.print(i + ": " + instructionsData.get(i).GetType() + " " + instructionsData.get(i).GetValue());
//			System.out.print(" ");
//		}
//		System.out.println();
		// End debug
		
		while (!instructionsData.isEmpty()) {
			finalArray.add(instructionsData.get(0));
			instructionsData.remove(0);
//			count++;
		}
		return finalArray;
	}
	
	private boolean IsIntegerValue(String strvalue) {
		try {
			Integer.parseInt(strvalue);
			return true; // if it can't parse, this won't run
		}
		catch (NumberFormatException nfe) {
			return false;
		}
	}
	
	private boolean IsFloatValue(String strvalue) {
		try {
			Float.parseFloat(strvalue);
			return true; // if it can't parse, this won't run
		}
		catch (NumberFormatException nfe) {
			return false;
		}
	}
	
	private boolean IsBooleanValue(String strvalue) {
		return (strvalue.equals("ຈິງ") || strvalue.equals("ຜິດ")) ? true : false;
	}
	
	private boolean CheckForKeyword(String word) {
		for (String keyword: KEYWORDS) {
			if (word.equals(keyword)) return true;
		}
		return false;
	}
	
	private boolean CheckForCommand(String word) {
		for (String command: COMMANDS) {
			if (word.equals(command)) return true;
		}
		return false;
	}
}