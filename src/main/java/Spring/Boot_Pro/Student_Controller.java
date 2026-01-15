package Spring.Boot_Pro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/data")
public class Student_Controller {

    @Autowired
    private Student_Repository student_repository; // student_repository is a object

    //use list for fetching all data
    @GetMapping("/read")
    public List<Student> GetStudentDetails(){
        return student_repository.findAll();
    }

    //fetch only one data using id

    @GetMapping("/id-{id}")
    public Student GetStudentDetailsByID(@PathVariable Long id){             //@PathVariable to fetch variable
        return student_repository.findById(id).orElse(null);
    }

    //Insert into Table
    @PostMapping("/insert")
    public Student insertData(@RequestBody Student student)  //@RequestBody for fetch/modifying table accept all DT
    {
        return student_repository.save(student);
    }

    //Update using ID
    @PutMapping("/update/{id}")
    public Student Update(@PathVariable Long id,@RequestBody Student std)
    {
        Student Result=student_repository.findById(id).orElse(null);
        Result.setName(std.getName());
        Result.setAge(std.getAge());
        return student_repository.save(Result);
    }

    @DeleteMapping("/delete/{id}")
    public String  delete(@PathVariable long id)
    {
         student_repository.deleteById(id);
        return "Delete Success !";
    }

}
