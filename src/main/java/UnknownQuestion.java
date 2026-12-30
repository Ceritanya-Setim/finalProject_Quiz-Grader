class UnknownQuestion extends Question {
    UnknownQuestion(String prompt, String answer, int points) {
        super(prompt, answer, points);
    }

    @Override
    boolean isCorrect(String response) {
        return false;
    }
}
