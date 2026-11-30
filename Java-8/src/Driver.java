import java.util.Optional;

public class Driver {
    public static void main(String[] args) {
        Optional<Student> obj = StudentObjClass.getObj();
        Student student = obj.orElseThrow(() -> new RuntimeException("no such obj"));
        System.out.println(student.Name);
    }
}
