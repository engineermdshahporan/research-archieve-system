public class FullResearchPaper implements ResearchPaper {
   private String fileName;
public FullResearchPaper(String fileName){
         this.fileName=fileName;
        
        }
    @Override
    public void methodView() {
        System.out.println("Full Research Paper View "+fileName);
    }
    @Override
    public void getAuthorName() {
    }

    @Override
    public void getPublicationYear() {
    }
    
}
