package Command;

/** Receiver: holds the pixels and the cursor, and knows how to change them. */
public class PixelGrid {
    public static final int SIZE = 8;

    private final boolean[][] pixels = new boolean[SIZE][SIZE];
    private int cursorRow = 0;
    private int cursorCol = 0;
    private Runnable onChange = () -> {};

    public void setOnChange(Runnable onChange) {
        this.onChange = onChange;
    }

    /** Moves the cursor, staying inside the grid. */
    public void moveCursor(int rowDelta, int colDelta) {
        cursorRow = Math.max(0, Math.min(SIZE - 1, cursorRow + rowDelta));
        cursorCol = Math.max(0, Math.min(SIZE - 1, cursorCol + colDelta));
        onChange.run();
    }

    public void togglePixel() {
        pixels[cursorRow][cursorCol] = !pixels[cursorRow][cursorCol];
        onChange.run();
    }

    /** Returns the grid as Java code for a 2D int array. */
    public String generateCode() {
        StringBuilder code = new StringBuilder("int[][] pixelArt = {\n");
        for (int row = 0; row < SIZE; row++) {
            code.append("    {");
            for (int col = 0; col < SIZE; col++) {
                code.append(pixels[row][col] ? 1 : 0);
                if (col < SIZE - 1) {
                    code.append(", ");
                }
            }
            code.append(row < SIZE - 1 ? "},\n" : "}\n");
        }
        return code.append("};").toString();
    }

    public boolean isOn(int row, int col) {
        return pixels[row][col];
    }

    public int getCursorRow() {
        return cursorRow;
    }

    public int getCursorCol() {
        return cursorCol;
    }
}
