public class Main {


    public static Student getTopStudent(Student[] arr){
        Student Best = null;
        double bestgpa = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] != null && arr[i].getGpa()>bestgpa){
                Best = arr[i];
                bestgpa = arr[i].getGpa();
            }
        }
        return Best;
    }
    public static int countHonors(Student[] arr){
        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i] != null && arr[i].isHonors() == true){
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr){
        int total = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] != null){
                total += arr[i].getCredits();
            }
        }
        return total;
    }





    public static void main(String[] args){
        Student s1 = new Student("Toma Kamijou", 1000, "Freelance Exorcism");
        Student s2 = new Student("Accelerator", 1001, "Applied Vector Mechanics");
        Student s3 = new Student("Shirou Emiya", 1002, "Structural Projection & Blade Forging");
        Student s4 = new Student("Yuji Itadori", 1003, "Cursed Energy Martial Arts");
        Student s5 = new Student("Rintaro Okabe", 1004, "Future Gadgeе Engineering");
        Student s6 = new Student("Kusuo Saiki", 1005, "Parapsychology & Telekinetic Studies");

        s1.updateGPA(2.8);
        s1.addCredits(10);

        s2.updateGPA(4.0);
        s2.addCredits(5);

        s3.updateGPA(3.85);
        s3.addCredits(30);

        s4.updateGPA(3.2);
        s4.addCredits(14);

        s5.updateGPA(3.7);
        s5.addCredits(19);

        s6.updateGPA(4.0);
        s6.addCredits(30);

        Student[] students = {s1, s2 , s3, s4, s5, s6};
        System.out.println("Top student: " + getTopStudent(students));
        System.out.println("Honors count: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
        Course course = new Course("Special Abilities 101", "Satoru Gojo", 6);
        for(int i=0; i<students.length; i++){
            course.addStudent(students[i], i);
        }
        System.out.println(course);
    }
}
