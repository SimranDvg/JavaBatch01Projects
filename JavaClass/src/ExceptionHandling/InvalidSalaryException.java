package ExceptionHandling;

public class InvalidSalaryException extends RuntimeException{
    InvalidSalaryException(String msg){
        super(msg);
    }
}
