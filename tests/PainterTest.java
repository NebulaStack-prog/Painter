import java.awt.Color;
import java.awt.Point;

public class PainterTest {
    private static void check(boolean condition, String name) {
        if (!condition) throw new AssertionError(name);
    }

    public static void main(String[] args) {
        Point start = new Point(0, 0);
        Figure line = new Figure(Main.LINE_TOOL, start, new Point(10, 0), Color.BLACK, 2);
        check(line.distanceTo(new Point(5, 3)) == 3, "line distance");
        check(line.distanceTo(new Point(5, 0)) == 0, "point on line");
        Figure copy = line.clone();
        check(copy != line && copy.toString().equals(line.toString()), "clone");
        start.x = 2;
        check(!copy.toString().equals(line.toString()), "clone independence");
        Figure rect = new Figure(Main.RECT_TOOL, new Point(0, 0), new Point(10, 10), Color.RED, 1);
        check(rect.distanceTo(new Point(5, 5)) == 0, "inside rectangle");
        check(rect.distanceTo(new Point(13, 5)) == 3, "outside rectangle");
        System.out.println("6 assertions passed");
    }
}
