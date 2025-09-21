public class MirrorResearchPaper implements ResearchPaper {
private FullResearchPaper f;
   private String fileName;

   public MirrorResearchPaper(String fileName){
         this.fileName=fileName;
   }

   @Override
   public void methodView() {
       //System.out.println("Mirror Research Paper View "+fileName);
       if(f==null){
           f=new FullResearchPaper(fileName);
       }
       f.methodView();
   }

}
