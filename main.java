import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception{
      Random rnd= new Random();
      int i = 10000000 + rnd.nextInt(90000000);

        student student1 = new student("Travis", "Sophomore", 3.4, i);

        student student2 = new student("James", "Junior", 3.6, i);

        student student3 = new student("Anna", "Freshman", 4.0, i);

        student student4 = new student("Lucy", "Sophomore", 2.9, i);

        student student5 = new student("Andrew", "Senior", 3.2, i);

        student1.isHonorStudent();
        student1.isFreeLunchWinner();
        student2.isHonorStudent();
        student2.isFreeLunchWinner();
        student3.isHonorStudent();
        student3.isFreeLunchWinner();
        student4.isHonorStudent();
        student4.isFreeLunchWinner();
        student5.isHonorStudent();
        student5.isFreeLunchWinner();
    }
}
