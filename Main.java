public class Main {
    public static void main(String[] args){

        Students aiza = new Students("Aiza","01/01/2009");

        System.out.printf("Aiza's CS Grade is %d \n", aiza.csGrade);
        System.out.println(aiza.changeCSGrade(74));
        System.out.printf("Aiza's CS Grade is %d\n", aiza.csGrade);

        Students avika = new Students("Avika", "20/01/2009");
        System.out.printf("Avika's DoB is %s \n", avika.getDob());
        System.out.printf("Avika's CS Grade is %d \n", avika.csGrade);
        System.out.println(avika.changeCSGrade(100));
        System.out.printf("Avika's CS Grade is %d \n", avika.csGrade);


    }
}
