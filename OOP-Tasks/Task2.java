class Student {
    //StudentName
    String name;
    //StudentRollNumber
    int rollNumber;

    //Initializing Values
    Student(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    //Displaying Studentdetails
    void displayDetails() {
        System.out.println("Student Name : "+this.name+","+" Roll Number : "+this.rollNumber);
    }
}
public class Task2 {
    public static void main(String[] args) {
        
        //Creating StudentA object
        Student studentA = new Student("Ruthvik", 30761);
        //Calling StudentA details
        studentA.displayDetails();

        //Creating StudentB object
        Student studentB = new Student("Ronaldo" , 7);
        //Calling StudentB details
        studentB.displayDetails();
    }
}

