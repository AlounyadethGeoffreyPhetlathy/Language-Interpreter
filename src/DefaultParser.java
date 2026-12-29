import java.util.ArrayList;
public class DefaultParser {
	// Fields
	private final int start;
	private final int end;
	
	public DefaultParser(int start, int end) {
		this.start = start;
		this.end = end;
	}
	
	public int GetStartBlock() {
		return start;
	}
	
	public int GetEndBlock() {
		return end;
	}
}
