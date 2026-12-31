enum QuestionType {
    MC("mc"), TF("tf"), SHORT("short"), MULTI("multi"), NUMERIC("numeric"), UNKNOWN("");

    private final String code;

    QuestionType(String code) {
        this.code = code;
    }

    static QuestionType from(String code) {
        for (QuestionType type : values()) {
            if (type.code.equals(code)) return type;
        }
        return UNKNOWN;
    }
}
