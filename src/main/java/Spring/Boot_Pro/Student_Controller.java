package Spring.Boot_Pro;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/data")
public class Student_Controller {

    @Autowired
    private Student_Repository student_repository; // student_repository is a object
    
    @GetMapping("/read")
    public List<Student> GetStudentDetails(){
        return student_repository.findAll();
    }


}
