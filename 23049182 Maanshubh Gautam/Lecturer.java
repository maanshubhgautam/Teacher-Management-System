public class Lecturer extends Teacher{
    private String Department;
    private int YearsOfExperience;
    private int gradedScore;
    private boolean hasGraded;
    public Lecturer(String Department,int YearsOfExperience,int teacherId,String teachername,String address,String workingtype,String employmentstatus,int workinghour){
        super(teacherId,teachername, address,workingtype,employmentstatus);
        super.setworkinghours(workinghour);
        this.Department=Department;
        this.YearsOfExperience=YearsOfExperience;
        this.gradedScore=0;
        this.hasGraded=false;
        
    }
    // Accessor methods
    public String getDepartment(){
        return Department;
    }
    public int getYearOfExperience(){
        return YearsOfExperience;
    }
    public int getgradedScore(){
        return gradedScore;
    }
    public boolean gethasGraded(){
        return hasGraded;
    }
    // Mutator method for gradedScore
    public void setgradedScore(int gradedScore){
        this.gradedScore=gradedScore;   
    }
    public void gradeAssignment(int gradedScore,String Department,int YearsOfExperience){
        if(YearsOfExperience >= 5 && Department.equals(this.Department)){
            if(gradedScore >= 70){
                System.out.println("assigned grade=A");
            } else if(gradedScore >= 60){
                System.out.println("assigned grade=B");
            } else if(gradedScore >= 50){
                System.out.println("assigned grade=C");
            } else if (gradedScore >= 40){
                System.out.println("assigned grade=D");
            } else{
                System.out.println("assigned grade=E");
            }
            this.hasGraded=true;
            
        
        }  
    }
    public void display(){
        super.display();
        System.out.println("Department: " + Department);
        System.out.println("YearsOfExperience:" + YearsOfExperience);
         if(hasGraded){
             System.out.println("gradedScore: " + gradedScore);
         }else{
             System.out.println("Assignment not graded yet.");
             
         }
    }
    


}