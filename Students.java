public class Students {
    private String name;
    private String dob;
    public int csGrade;

    //The Constructor
    public Students(String name, String dob) {
        this.name = name;
        this.dob = dob;
        this.csGrade = 0;

        System.out.printf("Student %s has been created \n", this.name);
    }

    //Method - seetter (or mutator) - ensuring csGrade can be changed
    public String changeCSGrade(int grade){
        this.csGrade = grade;
        return this.name + "'s CS Grade is changed to " + this.csGrade;
    }

    //Getter (or accessor) - to get private attributes into main
    public String getName(){
        return this.name;
    }

    public String getDob(){
        return this.dob;
    }


}
