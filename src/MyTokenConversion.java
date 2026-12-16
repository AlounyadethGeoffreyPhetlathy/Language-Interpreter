public class MyTokenConversion {
	// This is a public class with public static class
	// I need ideas for datatype conversion
	
	public static Token ConvertToken(Token inToken, String type) {
		if (inToken.GetType().equals(type.toUpperCase())) return inToken;
		Token tokenResult = null;
		switch(type) {
		case "String" -> tokenResult = ConvertToString(inToken);
		case "Character" -> tokenResult = ConvertToCharacter(inToken);
		case "Integer" -> tokenResult = ConvertToInteger(inToken);
		case "Float" -> tokenResult = ConvertToFloat(inToken);
		case "Boolean" -> tokenResult = ConvertToBoolean(inToken);
		}
		return tokenResult;
	}
	
	private static Token ConvertToString(Token token) {
		Token finalToken = null;
		switch (token.GetType()) {
		case "CHARACTER" -> finalToken = new Token(token.GetValue(), "STRING");
		case "INTEGER" -> finalToken = new Token(token.GetValue(), "STRING");
		case "FLOAT" -> finalToken = new Token(token.GetValue(), "STRING");
		case "BOOLEAN" -> finalToken = new Token(token.GetValue(), "STRING");
		}
		return finalToken;
	}
	
	private static Token ConvertToCharacter(Token token) {
		Token finalToken = null;
		switch (token.GetType()) {
		case "STRING" -> finalToken = new Token(Character.toString(token.GetValue().charAt(0)), "CHARACTER");
		case "INTEGER" -> finalToken = new Token(Character.toString(Integer.parseInt(token.GetValue())), "CHARACTER");
		case "FLOAT" -> finalToken = new Token(Character.toString((int)(Float.parseFloat(token.GetValue()))), "CHARACTER");
		case "BOOLEAN" -> finalToken = new Token(Character.toString(token.GetValue().charAt(0)), "CHARACTER");
		}
		return finalToken;
	}
	
	private static Token ConvertToInteger(Token token) {
		Token finalToken = null;
		switch (token.GetType()) {
		case "STRING":
			int charSum1 = 0;
			for (char c : token.GetValue().toCharArray()) charSum1 += c;
			finalToken = new Token(Integer.toString(charSum1), "INTEGER");
			break;
		case "CHARACTER":
			int charSum2 = 0;
			for (char c : token.GetValue().toCharArray()) charSum2 += c;
			finalToken = new Token(Integer.toString(charSum2), "INTEGER");
			break;
		case "FLOAT":
			finalToken = new Token(Integer.toString((int)(Float.parseFloat(token.GetValue()))), "INTEGER");
			break;
		case "BOOLEAN":
			if (token.GetValue().equals("ຈິງ")) finalToken = new Token("1", "INTEGER");
			else if (token.GetValue().equals("ຜິດ")) finalToken = new Token("0", "INTEGER");
			break;
		}
		return finalToken;
	}

	private static Token ConvertToFloat(Token token) {
		Token finalToken = null;
		switch (token.GetType()) {
		case "STRING":
			float charSum1 = 0;
			for (char c : token.GetValue().toCharArray()) charSum1 += c;
			finalToken = new Token(Float.toString(charSum1), "FLOAT");
			break;
		case "CHARACTER":
			float charSum2 = 0;
			for (char c : token.GetValue().toCharArray()) charSum2 += c;
			finalToken = new Token(Float.toString(charSum2), "FLOAT");
			break;
		case "FLOAT":
			finalToken = new Token(Float.toString((int)(Float.parseFloat(token.GetValue()))), "FLOAT");
			break;
		case "BOOLEAN":
			if (token.GetValue().equals("ຈິງ")) finalToken = new Token("1", "FLOAT");
			else if (token.GetValue().equals("ຜິດ")) finalToken = new Token("0", "FLOAT");
			break;
		}
		return finalToken;
	}
	
	private static Token ConvertToBoolean(Token token) {
		Token finalToken = null;
		switch (token.GetType()) {
		case "STRING":
			if (token.GetValue().length() != 0) finalToken = new Token("ຈິງ", "BOOLEAN");
			else finalToken = new Token("ຜິດ", "BOOLEAN");
			break;
		case "CHARACTER":
			if (!token.GetValue().equals("\0")) finalToken = new Token("ຈິງ", "BOOLEAN");
			else finalToken = new Token("ຜິດ", "BOOLEAN");
			break;
		case "INTEGER":
			if (Integer.parseInt(token.GetValue()) >= 0) finalToken = new Token("ຈິງ", "BOOLEAN");
			else finalToken = new Token("ຜິດ", "BOOLEAN");
			break;
		case "FLOAT":
			if (Float.parseFloat(token.GetValue()) >= 0) finalToken = new Token("ຈິງ", "BOOLEAN");
			else finalToken = new Token("ຜິດ", "BOOLEAN");
			break;
		}
		return finalToken;
	}
}