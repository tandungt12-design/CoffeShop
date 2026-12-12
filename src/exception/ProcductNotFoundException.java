package exception;

public class ProcductNotFoundException extends RuntimeException {
	public ProcductNotFoundException(String message){
		super(message);
	}
}
