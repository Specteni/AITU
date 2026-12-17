public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size){
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index){
        if(index >= 0 && index < students.length)
            students[index] = s;
    }

    public double courseAverageGPA(){
        double sum = 0;
        int count = 0;
        for(int i=0; i < students.length; i++){
            if(students[i] != null){
                sum += students[i].getGpa();
                count++;
            }
        }
        if(count == 0)
            return 0.0;
        return sum/count;
    }

    public Student highestCreditStudent(){
        Student BestStudent = null;
        int BestCredit = -1;

        for(int i = 0; i < students.length; i++){
            if(students[i] != null && BestCredit < students[i].getCredits()){
                BestStudent = students[i];
                BestCredit = students[i].getCredits();
            }
        }
        return BestStudent;
    }

    public String toString(){
        int enrolled = 0;
        for(int i=0; i < students.length; i++){
            if(students[i] != null)
                enrolled++;
        }

        return "Course: " + courseName + "| Instructor = " + instructor + "| Students: " + enrolled + "/" + students.length;

    }
}
