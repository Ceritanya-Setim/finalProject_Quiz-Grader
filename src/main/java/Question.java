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

    static Question of(String type, String prompt, String answer, int points) {
        return switch (type) {
            case "mc", "tf" -> new ExactQuestion(prompt, answer, points);
            case "short" -> new ShortAnswerQuestion(prompt, answer, points);
            case "multi" -> new MultiSelectQuestion(prompt, answer, points);
            default -> new UnknownQuestion(prompt, answer, points);
        };
    }
}
