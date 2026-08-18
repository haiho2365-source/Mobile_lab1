package Lab1;

public class Graphics extends AGraphics {

    @Override
    public void draw(int[] freq) {
        for (int i = 0; i < freq.length; i++) {
            System.out.printf("[%d/10, %d/10): ", i, i + 1);

            for (int j = 0; j < freq[i]; j++) {
                System.out.print(".");
            }

            System.out.println(" (" + freq[i] + ")");
        }
    }
}