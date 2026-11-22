package juicebar;

/** Specification C2: the courier web service did not answer. */
public class CourierDownException extends RuntimeException {
    public CourierDownException() { super("the courier service does not answer"); }
}
