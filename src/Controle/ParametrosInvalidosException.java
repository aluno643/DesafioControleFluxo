package Controle;
public class ParametrosInvalidosException extends Exception {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ParametrosInvalidosException(String message) {
        super("O segundo parametro deve ser maior que o primeiro");
    }

	public ParametrosInvalidosException() {
		// TODO Auto-generated constructor stub
	}
}