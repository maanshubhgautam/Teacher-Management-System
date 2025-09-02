// Tutor class (subclass of Teacher)
class Tutor extends Teacher {
    private double salary;
    private String specialization;
    private String academicQualifications;
    private int performanceIndex;
    private boolean isCertified;

    // Constructor
    public Tutor(int teacherId, String teachername, String address, String workingtype, String employmentstatus,
                 int workinghours, double salary, String specialization, String academicQualifications, int performanceIndex) {
        super(teacherId,teachername,address,workingtype,employmentstatus); // Call superclass constructor
        this.salary = salary;
        this.specialization = specialization;
        this.academicQualifications = academicQualifications;
        this.performanceIndex = performanceIndex;
        this.isCertified = false; // Default value for isCertified
        super.setworkinghours(workinghours);
    }

    // Accessor methods
    public double getSalary() {
        return this.salary;
    }

    public String getSpecialization() {
        return this.specialization;
    }

    public String getAcademicQualifications() {
        return this.academicQualifications;
    }

    public int getPerformanceIndex() {
        return this.performanceIndex;
    }

    // Mutator method for salary and performanceIndex
    public void setSalaryAndPerformance(double newSalary, int newPerformanceIndex) {
        this.salary=newSalary;
        this.performanceIndex=newPerformanceIndex;
        if (!isCertified) {
            if (newPerformanceIndex > 5 && super.getworkinghours() > 20) {
                double appraisalPercentage;
                if (newPerformanceIndex >= 5 && newPerformanceIndex <= 7) {
                    appraisalPercentage = 0.05;
                } else if (newPerformanceIndex >= 8 && newPerformanceIndex <= 9) {
                    appraisalPercentage = 0.10;
                } else { // newPerformanceIndex is 10
                    appraisalPercentage = 0.20;
                }

                double appraisalAmount = newSalary * appraisalPercentage;
                this.salary = newSalary + appraisalAmount;
                this.performanceIndex = newPerformanceIndex;
                this.isCertified = true;
            } else {
                System.out.println("Salary cannot be approved. PerformanceIndex should be more than 5 and working hours should be greater than 20.");
            }
        } else {
            System.out.println("Tutor is already certified. Salary cannot be updated.");
        }
    }

    // Method to remove Tutor
    public void removeTutor() {
        if (!isCertified) {
            this.salary = 0;
            this.specialization = "";
            this.academicQualifications = "";
            this.performanceIndex = 0;
        } else {
            System.out.println("Tutor is certified. Cannot be removed.");
        }
        this.isCertified = false;
    }

    // Display method (overrides display method in Teacher class)
    @Override
    public void display() {
        super.display(); // Call display method in superclass
        if (isCertified) {
            System.out.println("Salary: " + salary);
            System.out.println("Specialization: " + specialization);
            System.out.println("Academic Qualifications: " + academicQualifications);
            System.out.println("Performance Index: " + performanceIndex);
        }
    }
}


