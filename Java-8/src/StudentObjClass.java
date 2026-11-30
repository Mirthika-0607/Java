import java.util.Optional;

public class StudentObjClass {
    public static Optional<Student> getObj(){
        boolean f = true;
        if(f){
            return Optional.of(new Student());
        }
        else{
            return null;
        }
    }
}
