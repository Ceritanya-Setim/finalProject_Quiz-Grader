abstract class Question {
    final String prompt;
    final String answer;
    final int points;

    Question(String prompt, String answer, int points) {
        this.prompt = prompt;
        this.answer = answer;
        this.points = points;
    }

    abstract boolean isCorrect(String response);

    static Question of(QuestionType type, String prompt, String answer, int points) {
        return switch (type) {
            case MC, TF -> new ExactQuestion(prompt, answer, points);
            case SHORT -> new ShortAnswerQuestion(prompt, answer, points);
            case MULTI -> new MultiSelectQuestion(prompt, answer, points);
            case NUMERIC -> new NumericQuestion(prompt, answer, points);
            case UNKNOWN -> new UnknownQuestion(prompt, answer, points);
        };
    }
}
