package re.mvc.Bai_02.model;


public class Students {
    private String fullName;
    private int score;

    public Students(String fullName, int score) {
        this.fullName = fullName;
        this.score = score;
    }

    public String getFullName() { return fullName; }
    public int getScore() { return score; }
}