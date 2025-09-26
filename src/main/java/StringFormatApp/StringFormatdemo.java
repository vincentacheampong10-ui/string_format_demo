package StringFormatApp;

public class StringFormatdemo {
    public static void main(String[] args) {

        String name = "Alice";
        int age = 25;
        double gpa = 3.6789;


        String sentence1=String.format("Name: %s", name);
        String sentence2=String.format("Age: %d ",age);
        String sentence3=String.format("Gpa: %.2f ",gpa);
        String sentence4=String.format("Names: %s, Age: %d, GPA: %.2f ", name,age,gpa);

        System.out.println(sentence1);
        System.out.println(sentence2);
        System.out.println(sentence3);
        System.out.println(sentence4);

        System.out.printf("Names: %s, Age: %d, GPA: %.2f ", name,age,gpa);


    }
}
