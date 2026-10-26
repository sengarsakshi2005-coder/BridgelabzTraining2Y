public class stringbuffer2 {
    public static void main(String[] args) {
        StringBuffer buffer = new StringBuffer();
        StringBuilder builder = new StringBuilder();

        long start1 = System.nanoTime();

        for (int i = 0; i < 1000000; i++) {
            buffer.append("hello");
        }

        long end1 = System.nanoTime();

        long start2 = System.nanoTime();

        for (int i = 0; i < 1000000; i++) {
            builder.append("hello");
        }

        long end2 = System.nanoTime();

        System.out.println("StringBuffer: " + (end1 - start1) + " ns");
        System.out.println("StringBuilder: " + (end2 - start2) + " ns");
    }
}