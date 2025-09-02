public class Teacher{
private int teacherId;
private String teachername;
private String address;
private String workingtype;
private String employmentstatus;
private int workinghours;
public Teacher(int teacherId,String teachername,String address,String workingtype,String employmentstatus){
    this.teacherId=teacherId;
    this.teachername=teachername;
    this.address=address;
    this.workingtype=workingtype;
    this.employmentstatus=employmentstatus;
}
public int getteacherId(){
    return this.teacherId;
}
public String getteachername(){
    return this.teachername;
}
public String getaddress(){
    return this.address;
}
public String getworkingtype(){
    return this.workingtype;
}
public String getemploymentstatus(){
    return this.employmentstatus;    
}
public int getworkinghours(){
    return this.workinghours;
}
public void setworkinghours(int workinghours){
    this.workinghours=workinghours;
}
public void display(){
    System.out.println("teacherId= "+this.teacherId);
    System.out.println("teachername= "+this.teachername);
    System.out.println("address= "+this.address);
    System.out.println("workingtype= "+this.workingtype);
    System.out.println("employmentstatus= "+this.employmentstatus);
    if(workinghours >0){
        System.out.println("workinghours= "+this.workinghours);    
    }else{
        System.out.println("workinghours is not assigned");
    }
}

}
