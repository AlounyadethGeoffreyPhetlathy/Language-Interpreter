public enum Commands {
	COMMENT("ຄວາມຄິດເຫັນ"),
	EMPTYLINE(""),
	LEFTBRACKET("{"),
	RIGHTBRACKET("}"),
	PRINT("ຂຽນ"),
	INPUT("ຂໍ້ມູນນໍາເຂົ້າ"),
	RANDOM("ສຸ່ມ"),
	CREATE_VARIABLE("ສ້າງ"),
	READ_VARIABLE("ອ່ານ"),
	SET_VARIABLE("ເກັບໄວ້ໃນ"),
	CONCATENATE("ປະກອບ"),
	MATH("ຕົວເລກ"),
//	COMBINE("ລວມກັນ"), DEPRECATED
	IF("ຖ້າວ່າ"),
	SO("ດັ່ງນັ້ນ"),
	ELSE("ບໍ່ຢ່າງນັ້ນ"),
	SWITCH("ສະຫຼັບ"),
	CASE("ກໍລະນີ"),
	DEFAULT("ຄ່າເລີ່ມຕົ້ນ"),
	WHILE("ໃນຂະນະທີ່"),
	FOR("ສໍາລັບ"),
	BREAK("ແຕກ"),
	CONTINUE("ສືບຕໍ່");
	
	private String command;
	
	private Commands(String com) {
		command = com;
	}
	
	public String GetCommand() {
		return command;
	}
	
	public static Commands Execute(String input) {
		for (Commands c : Commands.values()) {
			if (c.GetCommand().equals(input)) {
				return c;
			}
		}
		throw new RuntimeException("Invaild command in file");
	}
}
