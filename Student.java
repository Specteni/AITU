class Student {
    private String name;
    private int id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, int id, String major){
        this.name = name;
        this.id = id;
        this.major = major;
        this.gpa = 0.0;
        this.credits = 0;
    }


    public int getCredits(){
        return credits;
    }
    public void setCredits(int credits){
        if(credits >= 0){
            this.credits = credits;
        }
    }

    public double getGpa(){
        return gpa;
    }
    public void setGpa(double gpa){
        if (gpa >= 0.0 && gpa <=4.0){
            this.gpa=gpa;
        }
    }

    public String getMajor(){
        return major;
    }
    public void setMajor(String major){
        if(major != null){
            this.major = major;
        }
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        if(id > 0){
            this.id=id;
        }
    }

    public String getName(){
        return name;
    }
    public void setName(String name){
        if(name != null){
            this.name = name;
        }
    }

    public void addCredits(int c){
        this.credits += c;
    }
    public void updateGPA(double newGPA){
        if(newGPA >= 0.0 && newGPA <= 4.0){
            this.gpa = newGPA;
        }
    }
    public boolean isHonors(){
        return this.gpa >=3.5;
    }
    public String toString(){
        return "Student{name= " + name + ", id=" + id + ", major=" + major + ", gpa=" + gpa + ", credits=" + credits + "}";


    }
}
