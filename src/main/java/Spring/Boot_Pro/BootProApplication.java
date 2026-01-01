package Spring.Boot_Pro;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BootProApplication {

    public static void main(String[] args) {
        SpringApplication.run(BootProApplication.class, args);
    }

    // TO INSERT THE VALUES FROM HERE

 /*   @Bean
   public CommandLineRunner demo(Student_Repository student_repository) {

       return args -> {

            Student obj = new Student(null, "Dude !", 21);
            Student obj1= new Student(null,"Shiva !",21);
            student_repository.save(obj);
            student_repository.save(obj1);
            System.out.println("Success !");

        };
    }

  */
}
