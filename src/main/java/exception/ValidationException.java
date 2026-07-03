package exception; public class ValidationException extends RuntimeException { public ValidationException(String m){super(m);} public ValidationException(String m, Throwable t){super(m,t);} }
