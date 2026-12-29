import java.util.ArrayList;
import java.util.Scanner;
import java.util.Random;
public class MyLanguageInterpreter {
	// Important classes
	MyFileHandler mfh;
	MyHashMap mhm;
	MyMemory mm;
	MyStack<IParser> ms;
	MyStack<IParser> tempStack;
	Scanner scn;
	Random rand;
	
	// Fields
	public ArrayList<ArrayList<Token>> codeLines;
	private ArrayList<Token> localVariableList = new ArrayList<Token>();
	private int globalLine = 0;
	private Commands com;
	
	// Hold on to IfParser and SwitchParser
	private IfParser currentIfParser;
	private SwitchParser currentSwitchParser;
	
	// Constructor
	public MyLanguageInterpreter() {
		mfh = new MyFileHandler();
		mhm = new MyHashMap();
		mm = new MyMemory();
		ms = new MyStack<IParser>();
		tempStack = new MyStack<IParser>();
		scn = new Scanner(System.in);
		rand = new Random();
	}
	
	// Setting up the text file, path is hardcoded for easier testing
	public void SetUp() {
		codeLines = mfh.ProcessFile("C:/JavaLessons/Language Interpreter/src/Test.txt");
	}
	
	// Create IF, SWITCH, WHILE, and FOR objects
	public void ControlStructSetup() {
		while (globalLine < codeLines.size()) {
			SearchForControlStruct(codeLines.get(globalLine));
			globalLine++;
		}
		globalLine = 0;
	}
	
	// Main loop
	public void InterpretLoop() {
		while (globalLine < codeLines.size()) {
			SearchForCommand(codeLines.get(globalLine));
			globalLine++;
		}
	}
	
	// Control structures check
	private void SearchForControlStruct(ArrayList<Token> line) {
		int start = 0;
		int end = 0;
		int bracketCount = 1;
		int localLine = globalLine;
		ArrayList<Token> multi = new ArrayList<Token>();
		ArrayList<ArrayList<Token>> moreMulti = new ArrayList<ArrayList<Token>>();
		if (line.size() != 0) com = Commands.Execute(line.get(0).GetValue());
		switch (com.GetCommand()) {
		case "ຖ້າວ່າ": // If
			localLine+=1;
			if (!codeLines.get(localLine).get(0).GetValue().equals("{")) throw new RuntimeException("Invalid IF declaration");
			start = localLine;
			localLine+=1;
			while (localLine < codeLines.size() && bracketCount != 0) {
				if (codeLines.get(localLine).get(0).GetValue().equals("{")) bracketCount++;
				else if (codeLines.get(localLine).get(0).GetValue().equals("}")) bracketCount--;
				localLine++;
			}
			if (bracketCount != 0) throw new RuntimeException("Curly bracket missing");
			else end = localLine-1;
			for (int i = 1; i < line.size(); i++) {
				multi.add(line.get(i));
			}
			currentIfParser = mm.CreateIf(start, end, multi);
			break;
		case "ດັ່ງນັ້ນ": // So
			localLine+=1;
			if (!codeLines.get(localLine).get(0).GetValue().equals("{")) throw new RuntimeException("Invalid SO declaration");
			start = localLine;
			localLine+=1;
			while (localLine < codeLines.size() && bracketCount != 0) {
				if (codeLines.get(localLine).get(0).GetValue().equals("{")) bracketCount++;
				else if (codeLines.get(localLine).get(0).GetValue().equals("}")) bracketCount--;
				localLine++;
			}
			if (bracketCount != 0) throw new RuntimeException("Curly bracket missing");
			else end = localLine-1;
			for (int i = 1; i < line.size(); i++) {
				multi.add(line.get(i));
			}
			currentIfParser.AddSoStatement(mm.CreateSo(start, end, multi));
			break;
		case "ບໍ່ຢ່າງນັ້ນ": // Else
			localLine+=1;
			if (!codeLines.get(localLine).get(0).GetValue().equals("{")) throw new RuntimeException("Invalid ELSE declaration");
			start = localLine;
			localLine+=1;
			while (localLine < codeLines.size() && bracketCount != 0) {
				if (codeLines.get(localLine).get(0).GetValue().equals("{")) bracketCount++;
				else if (codeLines.get(localLine).get(0).GetValue().equals("}")) bracketCount--;
				localLine++;
			}
			if (bracketCount != 0) throw new RuntimeException("Curly bracket missing");
			else end = localLine-1;
			currentIfParser.SetElseStatement(mm.CreateElse(start, end));
			break;
		case "ສະຫຼັບ": // Switch
			localLine+=1;
			if (!codeLines.get(localLine).get(0).GetValue().equals("{")) throw new RuntimeException("Invalid SWITCH declaration");
			start = localLine;
			localLine+=1;
			while (localLine < codeLines.size() && bracketCount != 0) {
				if (codeLines.get(localLine).get(0).GetValue().equals("{")) bracketCount++;
				else if (codeLines.get(localLine).get(0).GetValue().equals("}")) bracketCount--;
				localLine++;
			}
			if (bracketCount != 0) throw new RuntimeException("Curly bracket missing");
			else end = localLine-1;
			if (line.size() > 2) throw new RuntimeException("There can only be 1 value or variable as the switch value");
			currentSwitchParser = mm.CreateSwitch(start, end, line.get(1));
			break;
		case "ກໍລະນີ": // Case
			localLine+=1;
			if (!codeLines.get(localLine).get(0).GetValue().equals("{")) throw new RuntimeException("Invalid CASE declaration");
			start = localLine;
			localLine+=1;
			while (localLine < codeLines.size() && bracketCount != 0) {
				if (codeLines.get(localLine).get(0).GetValue().equals("{")) bracketCount++;
				else if (codeLines.get(localLine).get(0).GetValue().equals("}")) bracketCount--;
				localLine++;
			}
			if (bracketCount != 0) throw new RuntimeException("Curly bracket missing");
			else end = localLine-1;
			for (int i = 1; i < line.size(); i++) {
				multi.add(line.get(i));
			}
			currentSwitchParser.AddCaseStatement(mm.CreateCase(start, end, multi));
			break;
		case "ຄ່າເລີ່ມຕົ້ນ": // Default
			localLine+=1;
			if (!codeLines.get(localLine).get(0).GetValue().equals("{")) throw new RuntimeException("Invalid DEFAULT declaration");
			start = localLine;
			localLine+=1;
			while (localLine < codeLines.size() && bracketCount != 0) {
				if (codeLines.get(localLine).get(0).GetValue().equals("{")) bracketCount++;
				else if (codeLines.get(localLine).get(0).GetValue().equals("}")) bracketCount--;
				localLine++;
			}
			if (bracketCount != 0) throw new RuntimeException("Curly bracket missing");
			else end = localLine-1;
			currentSwitchParser.SetDefaultStatement(mm.CreateDefault(start, end));
			break;
		case "ໃນຂະນະທີ່": // While
			localLine+=1;
			if (!codeLines.get(localLine).get(0).GetValue().equals("{")) throw new RuntimeException("Invalid WHILE declaration");
			start = localLine;
			localLine+=1;
			while (localLine < codeLines.size() && bracketCount != 0) {
				if (codeLines.get(localLine).get(0).GetValue().equals("{")) bracketCount++;
				else if (codeLines.get(localLine).get(0).GetValue().equals("}")) bracketCount--;
				localLine++;
			}
			if (bracketCount != 0) throw new RuntimeException("Curly bracket missing");
			else end = localLine-1;
			for (int i = 1; i < line.size(); i++) {
				multi.add(line.get(i));
			}
			mm.CreateWhile(start, end, multi);
			break;
		case "ສໍາລັບ": // For
			localLine+=1;
			if (!codeLines.get(localLine).get(0).GetValue().equals("{")) throw new RuntimeException("Invalid FOR declaration");
			start = localLine;
			localLine+=1;
			while (localLine < codeLines.size() && bracketCount != 0) {
				if (codeLines.get(localLine).get(0).GetValue().equals("{")) bracketCount++;
				else if (codeLines.get(localLine).get(0).GetValue().equals("}")) bracketCount--;
				localLine++;
			}
			if (bracketCount != 0) throw new RuntimeException("Curly bracket missing");
			else end = localLine-1;
			for (int i = 1; i < line.size(); i++) {
				if (line.get(i).GetType().equals("KEYWORD") && line.get(i).GetValue().equals("ຕໍ່ໄປ")) {
					moreMulti.add(new ArrayList<Token>(multi));
					multi.clear();
				}
				else {
					multi.add(line.get(i));
				}
			}
			if (!multi.isEmpty()) moreMulti.add(multi);
			mm.CreateFor(start, end, moreMulti);
			break;
		}
	}
	
	// Command check
	private void SearchForCommand(ArrayList<Token> line) {
		if (line.size() != 0) com = Commands.Execute(line.get(0).GetValue());
//		ArrayList<String> multi = new ArrayList<String>();
		ArrayList<Token> tokenCollection = new ArrayList<Token>();
		switch (com.GetCommand()) {
		case "ຄວາມຄິດເຫັນ": // Comment
			if (line.size() > 2) throw new RuntimeException("For organization, please keep comments to one string each. Thank you <3");
			break;
		case "": // Empty line
			break;
		case "{": // Left Bracket
			break;
		case "}": // Right Bracket
			RightBracketCommand();
			break;
		case "ແຕກ": // Break
			BreakCommand();
			break;
		case "ສືບຕໍ່": // Continue
			ContinueCommand();
			break;
		case "ຂຽນ": // Print to console
			if (line.size() > 3) throw new RuntimeException("Print command has too many arugments");
			if (!line.get(2).GetType().equals("BOOLEAN")) throw new RuntimeException("Print command 2nd argument is not a boolean");
			PrintCommand(line.get(1), line.get(2));
			break;
		case "ຂໍ້ມູນນໍາເຂົ້າ": // Input from console
			if (line.size() > 2) throw new RuntimeException("Input command has too many arguments");
			InputCommand(line.get(1).GetValue());
			break;
		case "ສຸ່ມ": // Random number or float
			if (line.size() > 5) throw new RuntimeException("Random command has too many arguments");
			RandomCommand(line.get(1).GetValue(), line.get(2), line.get(3), line.get(4));
			break;
		case "ສ້າງ": // Create variable
			if (line.size() > 2) throw new RuntimeException("Create variable command has too many arugments");
			CreateVariableCommand(line.get(1).GetValue());
			break;
		case "ອ່ານ": // Read variable
			if (line.size() > 2) throw new RuntimeException("Read variable command has too many arugments");
			ReadVariableCommand(line.get(1).GetValue());
			break;
		case "ເກັບໄວ້ໃນ": // Set variable
			if (line.size() > 3) throw new RuntimeException("Set variable command has too many arugments");
			SetVariableCommand(line.get(1).GetValue(), line.get(2));
			break;
		case "ປະກອບ": // Concatenate
			for (int i = 2; i < line.size(); i++) tokenCollection.add(line.get(i));
			ConcatenateCommand(line.get(1).GetValue(), tokenCollection);
			break;
		case "ຕົວເລກ": // Math/Arithmetic
			for (int i = 2; i < line.size(); i++) tokenCollection.add(line.get(i));
			MathCommand(line.get(1).GetValue(), tokenCollection);
			break;
		// OLD CODE
//		case "ລວມກັນ": // Combine
//			for (int i = 2; i < line.size(); i++) multi.add(line.get(i).GetValue());
//			CombineCommand(line.get(1).GetValue(), multi);
//			break;
		case "ຖ້າວ່າ": // IF
			IfCommand();
			break;
		case "ສະຫຼັບ": // SWITCH
			SwitchCommand();
			break;
		case "ໃນຂະນະທີ່": // WHILE
			WhileCommand();
			break;
		case "ສໍາລັບ": // FOR
			ForCommand();
			break;
		default:
			throw new RuntimeException("Invalid command on line: " + globalLine);
		}
	}
	
	// Commands
	private void PrintCommand(Token msg, Token printNewLine) {
		if (msg.GetType().equals("KEYWORD")) throw new RuntimeException("You can not print a \"keyword\"");
		if (msg.GetType().equals("COMMAND")) throw new RuntimeException("You can not print a \"command\"");
		if (msg.GetType().equals("VARIABLE")) throw new RuntimeException("Please use \"ອ່ານ\" to print a variable value");
		if (printNewLine.GetValue().equals("ຈິງ")) System.out.println(msg.GetValue());
		else if (printNewLine.GetValue().equals("ຜິດ")) System.out.print(msg.GetValue());
	}
	
	private void InputCommand(String variableName) {
		Token inValue = mfh.ProcessInput(scn.nextLine()).get(0);
		mhm.SetEntry(mhm.Hash(variableName), variableName, inValue);
	}
	
	private void RandomCommand(String variableName, Token min, Token max, Token floatMode) {
		if (!floatMode.GetType().equals("BOOLEAN")) throw new RuntimeException("Random command 4th argument is not a boolean");
		// Not even going to bother checking min and max lol
		if (floatMode.GetValue().equals("ຈິງ")) {
			float randFloat = rand.nextFloat(Float.parseFloat(min.GetValue()), Float.parseFloat(max.GetValue()));
			mhm.SetEntry(mhm.Hash(variableName), variableName, new Token(Float.toString(randFloat), "FLOAT"));
		}
		else if (floatMode.GetValue().equals("ຜິດ")) {
			int randInt = rand.nextInt(Integer.parseInt(min.GetValue()), Integer.parseInt(max.GetValue()));
			mhm.SetEntry(mhm.Hash(variableName), variableName, new Token(Integer.toString(randInt), "INTEGER"));
		}
	}
	
	private void CreateVariableCommand(String variableName) {
		if (ms.IsStackEmpty()) mhm.AddEntry(mhm.Hash(variableName), variableName);
		else {
			int scope = ms.Size();
			localVariableList.add(new Token(Integer.toString(scope), variableName));
			mhm.AddEntry(mhm.Hash(variableName), variableName);
		}
	}
	
	private void ReadVariableCommand(String variableName) {
		mhm.ReadEntry(mhm.Hash(variableName), variableName);
	}
	
	private void SetVariableCommand(String variableName, Token value) {
		mhm.SetEntry(mhm.Hash(variableName), variableName, value);
	}
	
	private void ConcatenateCommand(String variableName, ArrayList<Token> tokenArgs) {
		String finalValue = "";
		for (int i = 0; i < tokenArgs.size(); i++) {
			Token item = tokenArgs.get(i);
			if (item.GetType().equals("COMMAND") ||  item.GetType().equals("KEYWORD")) throw new RuntimeException("Cannot convert datatype \"command\" or \"keyword\" to a string");
			else if (item.GetType().equals("VARIABLE")) tokenArgs.set(i, new Token(mhm.GetEntry(mhm.Hash(tokenArgs.get(i).GetValue()), tokenArgs.get(i).GetValue()).value.GetValue(), "STRING"));
		}
		for (Token t : tokenArgs) {
			finalValue += t.GetValue();
		}
		
		mhm.SetEntry(mhm.Hash(variableName), variableName, new Token(finalValue, "STRING"));
	}
	
	private void MathCommand(String variableName, ArrayList<Token> tokenArgs) {
		boolean floatMode = false;
		int tokenIndex;
		
		for (int i = 0; i < tokenArgs.size(); i++) {
			if (tokenArgs.get(i).GetType().equals("COMMAND")) throw new RuntimeException("Can not convert command to integer");
			if (tokenArgs.get(i).GetType().equals("VARIABLE")) {
				String datatype = mhm.GetEntry(mhm.Hash(tokenArgs.get(i).GetValue()), tokenArgs.get(i).GetValue()).value.GetType();
				if (datatype.equals("STRING")) tokenArgs.set(i, new Token(Integer.toString(SumString(tokenArgs.get(i).GetValue())), "INTEGER"));
				else if (datatype.equals("BOOLEAN")) {
					if (tokenArgs.get(i).GetValue().equals("ຈິງ")) tokenArgs.set(i, new Token("1", "INTEGER"));
					else if (tokenArgs.get(i).GetValue().equals("ຜິດ")) tokenArgs.set(i, new Token("0", "INTEGER"));
				}
				else tokenArgs.set(i, mhm.GetEntry(mhm.Hash(tokenArgs.get(i).GetValue()), tokenArgs.get(i).GetValue()).value);
			}
			else if (tokenArgs.get(i).GetType().equals("BOOLEAN")) {
				if (tokenArgs.get(i).GetValue().equals("ຈິງ")) tokenArgs.set(i, new Token("1", "INTEGER"));
				else if (tokenArgs.get(i).GetValue().equals("ຜິດ")) tokenArgs.set(i, new Token("0", "INTEGER"));
			}
			else tokenArgs.set(i, tokenArgs.get(i));
		}
		
		for (Token t : tokenArgs) {
			if (t.GetType().equals("FLOAT")) {
				floatMode = true;
			}
		}
		
		if (floatMode) {
			tokenIndex = 0;
			while (tokenIndex < tokenArgs.size()) {
				if (!tokenArgs.get(tokenIndex).GetType().equals("KEYWORD")) {
					tokenIndex++;
					continue;
				}
				switch (tokenArgs.get(tokenIndex).GetValue()) {
				case "ເລກຄູນ": // Float multiply
					tokenArgs.set(tokenIndex-1, new Token(Float.toString(Float.parseFloat(tokenArgs.get(tokenIndex-1).GetValue()) * Float.parseFloat(tokenArgs.get(tokenIndex+1).GetValue())), "FLOAT"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				case "ເລກຫານ": // Float divide
					tokenArgs.set(tokenIndex-1, new Token(Float.toString(Float.parseFloat(tokenArgs.get(tokenIndex-1).GetValue()) / Float.parseFloat(tokenArgs.get(tokenIndex+1).GetValue())), "FLOAT"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				case "ສ່ວນທີ່ເຫຼືອ": // Float remainder/modulo
					tokenArgs.set(tokenIndex-1, new Token(Float.toString(Float.parseFloat(tokenArgs.get(tokenIndex-1).GetValue()) % Float.parseFloat(tokenArgs.get(tokenIndex+1).GetValue())), "FLOAT"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				}
				tokenIndex++;
			}
			
			tokenIndex = 0;
			while (tokenIndex < tokenArgs.size()) {
				if (!tokenArgs.get(tokenIndex).GetType().equals("KEYWORD")) {
					tokenIndex++;
					continue;
				}
				switch (tokenArgs.get(tokenIndex).GetValue()) {
				case "ເລກບວກ": // Float add
					tokenArgs.set(tokenIndex-1, new Token(Float.toString(Float.parseFloat(tokenArgs.get(tokenIndex-1).GetValue()) + Float.parseFloat(tokenArgs.get(tokenIndex+1).GetValue())), "FLOAT"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				case "ເລກລົບ": // Float subtract
					tokenArgs.set(tokenIndex-1, new Token(Float.toString(Float.parseFloat(tokenArgs.get(tokenIndex-1).GetValue()) - Float.parseFloat(tokenArgs.get(tokenIndex+1).GetValue())), "FLOAT"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				}
				tokenIndex++;
			}
		}
		else {
			tokenIndex = 0;
			while (tokenIndex < tokenArgs.size()) {
				if (!tokenArgs.get(tokenIndex).GetType().equals("KEYWORD")) {
					tokenIndex++;
					continue;
				}
				switch (tokenArgs.get(tokenIndex).GetValue()) {
				case "ເລກຄູນ": // Integer multiply
					tokenArgs.set(tokenIndex-1, new Token(Integer.toString(Integer.parseInt(tokenArgs.get(tokenIndex-1).GetValue()) * Integer.parseInt(tokenArgs.get(tokenIndex+1).GetValue())), "INTEGER"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				case "ເລກຫານ": // Integer divide
					tokenArgs.set(tokenIndex-1, new Token(Integer.toString(Integer.parseInt(tokenArgs.get(tokenIndex-1).GetValue()) / Integer.parseInt(tokenArgs.get(tokenIndex+1).GetValue())), "INTEGER"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				case "ສ່ວນທີ່ເຫຼືອ": // Integer remainder/modulo
					tokenArgs.set(tokenIndex-1, new Token(Float.toString(Integer.parseInt(tokenArgs.get(tokenIndex-1).GetValue()) % Integer.parseInt(tokenArgs.get(tokenIndex+1).GetValue())), "INTEGER"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				}
				tokenIndex++;
			}
			
			tokenIndex = 0;
			while (tokenIndex < tokenArgs.size()) {
				if (!tokenArgs.get(tokenIndex).GetType().equals("KEYWORD")) {
					tokenIndex++;
					continue;
				}
				switch (tokenArgs.get(tokenIndex).GetValue()) {
				case "ເລກບວກ": // Integer add
					tokenArgs.set(tokenIndex-1, new Token(Integer.toString(Integer.parseInt(tokenArgs.get(tokenIndex-1).GetValue()) + Integer.parseInt(tokenArgs.get(tokenIndex+1).GetValue())), "INTEGER"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				case "ເລກລົບ": // Integer subtract
					tokenArgs.set(tokenIndex-1, new Token(Integer.toString(Integer.parseInt(tokenArgs.get(tokenIndex-1).GetValue()) - Integer.parseInt(tokenArgs.get(tokenIndex+1).GetValue())), "INTEGER"));
					tokenArgs.remove(tokenIndex);
					tokenArgs.remove(tokenIndex);
					tokenIndex--;
					break;
				}
				tokenIndex++;
			}
		}
		
		mhm.SetEntry(mhm.Hash(variableName), variableName, new Token(tokenArgs.get(0).GetValue().toString(), floatMode ? "FLOAT" : "INTEGER"));
	}
	
	@Deprecated
	private void CombineCommand(String variableName, ArrayList<String> variables) {
		ArrayList<Integer> bucketIndexes = new ArrayList<Integer>();
		ArrayList<String> variableValues = new ArrayList<String>();
		String finalValue = "";
		for (String s: variables) {
			bucketIndexes.add(mhm.Hash(s));
		}
		for (int i = 0; i < variables.size(); i++) {
//			variableValues.add(mhm.GetEntry(bucketIndexes.get(i), variables.get(i)).value);
		}
		for (String value: variableValues) {
			finalValue += value;
		}
//		mhm.SetEntry(mhm.Hash(variableName), variableName, finalValue);
	}
	
	private void IfCommand() {
		int soIndex = 0;
		IfParser ifObj = mm.SearchIf(globalLine+1);
		ArrayList<Token> conditionCopy;
		conditionCopy = new ArrayList<Token>(ifObj.GetCondition());
		boolean result = ifObj.EvaluateCondition(mhm, conditionCopy);
		
		if (result) {
			globalLine = ifObj.GetStartBlock();
			if (!ms.ContainsItem(ifObj)) ms.PushItem(ifObj);
		}
		else if (ifObj.HasNextSoStatement(0)) {
			do {
				conditionCopy = new ArrayList<Token>(ifObj.GetSoStatement(soIndex).GetCondition());
				result = ifObj.EvaluateCondition(mhm, conditionCopy);
				soIndex++;
			}
			while (!result && ifObj.HasNextSoStatement(soIndex));
			
			if (result) {
				globalLine = ifObj.GetSoStatement(soIndex-1).GetStartBlock();
				if (!ms.ContainsItem(ifObj)) ms.PushItem(ifObj);
			}
			else if (ifObj.HasElseStatement()) {
				conditionCopy = new ArrayList<Token>(ifObj.GetElseStatement().GetCondition());
				result = ifObj.EvaluateCondition(mhm, conditionCopy);
				
				if (result) {
					globalLine = ifObj.GetElseStatement().GetStartBlock();
					if (!ms.ContainsItem(ifObj)) ms.PushItem(ifObj);
				}
			}
			else {
				globalLine = ifObj.GetSoStatement(soIndex-1).GetEndBlock();
			}
		}
		else if (ifObj.HasElseStatement()) {
			conditionCopy = new ArrayList<Token>(ifObj.GetElseStatement().GetCondition());
			result = ifObj.EvaluateCondition(mhm, conditionCopy);
			
			if (result) {
				globalLine = ifObj.GetElseStatement().GetStartBlock();
				if (!ms.ContainsItem(ifObj)) ms.PushItem(ifObj);
			}
		}
		else {
			globalLine = ifObj.GetEndBlock();
		}
	}
	
	private void SwitchCommand() {
		int caseIndex = 0;
		SwitchParser switchObj = mm.SearchSwitch(globalLine+1);
		Token switchValue;
		ArrayList<Token> conditionCopy;
		boolean result = false;
		switchValue = switchObj.GetSwitchValue();
		if (switchValue.GetType().equals("VARIABLE")) {
			switchValue = mhm.GetEntry(mhm.Hash(switchValue.GetValue()), switchValue.GetValue()).value;
		}
		String type = switchValue.GetType();
		
		if (switchObj.HasNextCaseStatement(0)) {
			do {
				for (Token caseValue : switchObj.GetCaseStatement(caseIndex).GetValues()) {
					conditionCopy = new ArrayList<Token>();
					conditionCopy.add(switchValue);
					conditionCopy.add(new Token("ເທົ່າກັບ", "KEYWORD"));
					conditionCopy.add(new Token(type, "KEYWORD"));
					conditionCopy.add(caseValue);
					conditionCopy = MyExpressionParser.ParseCondition(conditionCopy);
					result = switchObj.EvaluateCondition(mhm, conditionCopy);
					if (result) break;
				}
				caseIndex++;
			} while (!result && switchObj.HasNextCaseStatement(caseIndex));
			
			if (result) {
				globalLine = switchObj.GetCaseStatement(caseIndex-1).GetStartBlock();
				if (!ms.ContainsItem(switchObj)) ms.PushItem(switchObj);
			}
			else if (switchObj.HasDefaultStatement()) {
				globalLine = switchObj.GetDefaultStatement().GetStartBlock();
				if (!ms.ContainsItem(switchObj)) ms.PushItem(switchObj);
			}
			else {
				globalLine = switchObj.GetEndBlock();
				CleanScope();
			}
		}
		else if (switchObj.HasDefaultStatement()) {
			globalLine = switchObj.GetDefaultStatement().GetStartBlock();
			if (!ms.ContainsItem(switchObj)) ms.PushItem(switchObj);
		}
		else {
			globalLine = switchObj.GetEndBlock();
			CleanScope();
		}
	}
	
	private void WhileCommand() {
		WhileParser whileObj = mm.SearchWhile(globalLine+1);
		ArrayList<Token> conditionCopy = new ArrayList<Token>(whileObj.GetWhileCondition());
		boolean result = whileObj.EvaluateCondition(mhm, conditionCopy);
		
		if (result) {
			globalLine = whileObj.GetStartBlock();
			if (!ms.ContainsItem(whileObj)) ms.PushItem(whileObj);
		}
		else {
			ms.PopItem();
			globalLine = whileObj.GetEndBlock();
			CleanScope();
		}
	}
	
	private void ForCommand() {
		ForParser forObj = mm.SearchFor(globalLine+1);
		
		if (!forObj.InitialStatus()) {
			for (ArrayList<Token> line : forObj.GetInitialActions()) {
				if (line.get(0).GetValue().equals("ສ້າງ")) {
					SearchForCommand(line);
					forObj.AddLoopVariable(line.get(1).GetValue());
				}
				else {
					SearchForCommand(line);
				}
			}
			forObj.MarkInitialComplete();
		}
		ArrayList<Token> conditionCopy = new ArrayList<Token>(forObj.GetForCondition());
		boolean result = forObj.EvaluateCondition(mhm, conditionCopy);
		if (result) {
			globalLine = forObj.GetStartBlock();
			if (!ms.ContainsItem(forObj)) ms.PushItem(forObj);
		}
		else {
			ms.PopItem();
			globalLine = forObj.GetEndBlock();
			CleanScope();
			for (String forVariable : forObj.GetLoopVariables()) {
				mhm.DeleteEntry(mhm.Hash(forVariable), forVariable);
			}
		}
	}
	
	private void RightBracketCommand() {
		if (ms.IsStackEmpty()) return; // Huh?
		IParser ipar = ms.PeekItem();
		boolean endControlBracket = globalLine == ipar.GetEndBlock() ? true : false;
		if ((ipar instanceof IfParser)) { // IF
			if (((IfParser)ipar).HasElseStatement()) {
				globalLine = ((IfParser)ipar).GetElseStatement().GetEndBlock();
				ms.PopItem();
				CleanScope();
			}
			else if (((IfParser)ipar).HasNextSoStatement(0)) {
				globalLine = ((IfParser)ipar).GetLastSoStatement().GetEndBlock();
				ms.PopItem();
				CleanScope();
			}
			else {
				globalLine = ((IfParser)ipar).GetEndBlock();
				ms.PopItem();
				CleanScope();
			}
		}
		else if ((ipar instanceof SwitchParser)) { // SWITCH
			globalLine = ((SwitchParser)ipar).GetEndBlock();
			ms.PopItem();
			CleanScope();
		}
		else if ((ipar instanceof WhileParser) && endControlBracket) { // WHILE
			globalLine = ipar.GetStartBlock()-2;
		}
		else if ((ipar instanceof ForParser) && endControlBracket) { // FOR
			globalLine = ipar.GetStartBlock()-2;
			SearchForCommand(((ForParser)ipar).GetEndAction());
			
		}
	}
	
	private void BreakCommand() {
		if (ms.IsStackEmpty()) return; // Huh?
		IParser ipar = null;
		
		// Find the closest loop
		while (!(ipar instanceof SwitchParser || ipar instanceof WhileParser || ipar instanceof ForParser) && !ms.IsStackEmpty()) {
			ipar = ms.PopItem();
		}
		
		/*
		 * For the purpose of the break command (that is ending the closest loop)
		 * The code will not return popped items to ms
		 */
		
		if ((ipar instanceof SwitchParser) || (ipar instanceof WhileParser)) {
			globalLine = ipar.GetEndBlock();
			CleanScope();
		}
		else if ((ipar instanceof ForParser)) {
			globalLine = ipar.GetEndBlock();
			CleanScope();
			for (String forVariable : ((ForParser)ipar).GetLoopVariables()) {
				mhm.DeleteEntry(mhm.Hash(forVariable), forVariable);
			}
		}
	}
	
	private void ContinueCommand() {
		if (ms.IsStackEmpty()) return; // Huh?
		IParser ipar = null;
		
		// Find the closest loop
		while (!(ipar instanceof WhileParser || ipar instanceof ForParser) && !ms.IsStackEmpty()) {
			ipar = ms.PopItem();
			tempStack.PushItem(ipar);
		}
		
		/*
		 * For the purpose of the continue command (that is skipping to the next iteration in the closest loop)
		 * The code will return popped items to ms
		 */
		
		while (!tempStack.IsStackEmpty()) {
			ms.PushItem(tempStack.PopItem());
		}
		
		if ((ipar instanceof WhileParser)) {
			globalLine = ipar.GetStartBlock()-2;
		}
		else if ((ipar instanceof ForParser)) {
			globalLine = ipar.GetStartBlock()-2;
			SearchForCommand(((ForParser)ipar).GetEndAction());
		}
	}
	
	private void CleanScope() {
		int scope = ms.Size();
		for (Token localVariable : localVariableList) {
			if (Integer.parseInt(localVariable.GetValue()) > scope) {
				mhm.DeleteEntry(mhm.Hash(localVariable.GetType()), localVariable.GetType());
			}
		}
	}
	
	private int SumString(String s) {
		int num = 0;
		for (char c : s.toCharArray()) {
			num += (int)c;
		}
		return num;
	}
}