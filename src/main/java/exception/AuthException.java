package exception; public class AuthException extends RuntimeException { public AuthException(String m){super(m);} public AuthException(String m, Throwable t){super(m,t);} }
