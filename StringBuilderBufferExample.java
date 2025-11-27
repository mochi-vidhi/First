public class StringBuilderBufferExample {
    public static void main(String[] args) {

        // StringBuilder (Not Thread-Safe, Faster)
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        sb.insert(6, "Java ");
        sb.replace(0, 5, "Hi");
        sb.delete(3, 8);
        sb.reverse();

        System.out.println("StringBuilder Result: " + sb);

        // StringBuffer (Thread-Safe, Slower)
        StringBuffer sbf = new StringBuffer("Hello");
        sbf.append(" Java");
        sbf.insert(5, " Beautiful");
        sbf.replace(0, 5, "Hi");
        sbf.delete(2, 6);
        sbf.reverse();

        System.out.println("StringBuffer Result: " + sbf);
    }
}
