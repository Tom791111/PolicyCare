package exception; public class PolicyException extends RuntimeException { public PolicyException(String m){super(m);} public PolicyException(String m, Throwable t){super(m,t);} }
