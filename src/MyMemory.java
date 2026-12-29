import java.util.ArrayList;
public class MyMemory {
	ArrayList<IfParser> IfObjects = new ArrayList<IfParser>();
	ArrayList<SwitchParser> SwitchObjects = new ArrayList<SwitchParser>();
	ArrayList<WhileParser> WhileObjects = new ArrayList<WhileParser>();
	ArrayList<ForParser> ForObjects = new ArrayList<ForParser>();
	
	public IfParser CreateIf(int start, int end, ArrayList<Token> condition) {
		IfParser ifObjNew = new IfParser(start, end, condition);
		IfObjects.add(ifObjNew);
		return ifObjNew;
	}
	
	public IfParser SearchIf(int start) {
		for (int i = 0; i < IfObjects.size(); i++) {
			if (IfObjects.get(i).GetStartBlock() == start) return IfObjects.get(i);
		}
		return null;
	}
	
	public SoParser CreateSo(int start, int end, ArrayList<Token> condition) {
		SoParser soObjNew = new SoParser(start, end, condition);
		return soObjNew;
	}
	
	public ElseParser CreateElse(int start, int end) {
		ElseParser elseObjNew = new ElseParser(start, end);
		return elseObjNew;
	}
	
	public SwitchParser CreateSwitch(int start, int end, Token switchInput) {
		SwitchParser switchObjNew = new SwitchParser(start, end, switchInput);
		SwitchObjects.add(switchObjNew);
		return switchObjNew;
	}
	
	public SwitchParser SearchSwitch(int start) {
		for (int i = 0; i < SwitchObjects.size(); i++) {
			if (SwitchObjects.get(i).GetStartBlock() == start) return SwitchObjects.get(i);
		}
		return null;
	}
	
	public CaseParser CreateCase(int start, int end, ArrayList<Token> caseValues) {
		CaseParser caseObjNew = new CaseParser(start, end, caseValues);
		return caseObjNew;
	}
	
	public DefaultParser CreateDefault(int start, int end) {
		DefaultParser defaultObjNew = new DefaultParser(start, end);
		return defaultObjNew;
	}
	
	public WhileParser CreateWhile(int start, int end, ArrayList<Token> condition) {
		WhileParser whileObjNew = new WhileParser(start, end, condition);
		WhileObjects.add(whileObjNew);
		return whileObjNew;
	}
	
	public WhileParser SearchWhile(int start) {
		for (int i = 0; i < WhileObjects.size(); i++) {
			if (WhileObjects.get(i).GetStartBlock() == start) return WhileObjects.get(i);
		}
		return null;
	}
	
	public ForParser CreateFor(int start, int end, ArrayList<ArrayList<Token>> condition) {
		ForParser forObjNew = new ForParser(start, end, condition);
		ForObjects.add(forObjNew);
		return forObjNew;
	}
	
	public ForParser SearchFor(int start) {
		for (int i = 0; i < ForObjects.size(); i++) {
			if (ForObjects.get(i).GetStartBlock() == start) return ForObjects.get(i);
		}
		return null;
	}
}
