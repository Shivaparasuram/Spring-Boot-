package Spring.Boot_Pro;

public class _1_INTRO {
    /*
intentionally in resource > application properties >  https://spring.io/guides/gs/accessing-data-mysql


    Spring -- java framework used to design all types of applications -- (type manually code) -- External server
-- WAR files

Spring boot -- extension of Spring --(kind assistant ready-made codes) -- Tomcat server(default)
-- auto configuration -- JAR files


 	MVC Architecture
⦁	control(Client Req and Response) ,Responsible for URL
⦁	service(logic operations)
⦁	repository(Database)  -- Interface

⚙️ How They Work Together
- Client sends request → /users/1
- Controller receives request → calls UserService.getUserById(1)
- Service applies business logic → calls UserRepository.findById(1)
- Repository fetches data from DB → returns User
- Service may apply transformations → returns result to Controller
- Controller sends response back to client (JSON/HTML)


DI(dependency injection) --
A design pattern where an object’s dependencies
(the other objects it needs to work)
are provided to it rather than the object creating them itself.

MAVEN -- Project tools --where we can choose the dependency and add it

pom.xml --  where we can add DI(features ,RAM)

Artifact ID -- Project name

Group ID -- Organization name

Annotations -- Tell compiler what v want to do -- e.g. @sub, @add


    Controller                       Rest Controller
HTML, JavaScript format            combo JavaScript ,JSON


MySQL Driver -- To connect java to DB --
Data JPA -- To interact with the DB -- Instructor work is done by ORM --
ORM (Obj Relational mapping)-- present inside JPA -- convert obj to query vise versa
Lombok --Replace of Getter and setter -- lines will be reduced



Controller                         Rest Controller
HTML, JavaScript format         combo JavaScript ,JSON (Key value pairs (data will be in))

GetMapping  -- to get the output in Web

Application property (folder in resources) -- to connect the sql and java


Tables -- @Entity
Primary Key -- @Id
@autowired (class_name obj)-- connect obj/files internally
@RequestMapping ("/") --
@GetMapping --read data
@PostMapping -- write data
@PutMapping -- update
@Delete -- delete
@PathVariable -- fetch variable



- Hibernate is an ORM (Object-Relational Mapping) tool that maps Java objects to database tables.
- It automatically handles CRUD operations (Create, Read, Update, Delete).


JpaRepository -- accept table and ID

get map -- get table or individual data
post map -- insert
put map -- update

     */
}
