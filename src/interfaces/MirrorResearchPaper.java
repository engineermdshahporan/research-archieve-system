public class MirrorResearchPaper implements ResearchPaper {
private FullResearchPaper f;
   private String fileName;

   public MirrorResearchPaper(String fileName){
         this.fileName=fileName;
   }

   @Override
   public void methodView() {
       if(f==null){
           f=new FullResearchPaper(fileName);
       }
       f.methodView();
   }
    @Override
    public void getAuthorName() {
       
    }
    @Override
    public void getPublicationYear() {
       
    }

}
