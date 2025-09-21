public class Main {
    public static void main(String[] args) {
        ResearchPaper[] papers = {
            new MirrorResearchPaper("Design Pattern"),
            new MirrorResearchPaper("Software Engineering"),
            new MirrorResearchPaper("Machine Learning")
        };
        for(ResearchPaper paper : papers) {
            paper.methodView();
        }
        papers[1] = new FullResearchPaper("Software Engineering");
        papers[1].methodView();
    }
}
