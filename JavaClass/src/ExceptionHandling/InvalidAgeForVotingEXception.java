package ExceptionHandling;

public class InvalidAgeForVotingEXception extends Exception
{
    InvalidAgeForVotingEXception(String msg){
        super(msg);
    }
}
