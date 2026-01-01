package Spring.Boot_Pro;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {

    @Id    //PK
    @GeneratedValue(strategy = GenerationType.IDENTITY )    //value(pk) should be in Identical
    private Long id;       //use Rapper class (Long) don't use DT long as it is referred in Repository in future
    private String name;
    private int age;

    public Student()
    {

    }

    public Student(Long id, String name,int age ) {
        this.age = age;
        this.name = name;
        this.id = id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public long getId() {
        return id;
    }

}
