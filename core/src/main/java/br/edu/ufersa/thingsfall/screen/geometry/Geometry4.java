package br.edu.ufersa.thingsfall.screen.geometry;

import br.edu.ufersa.thingsfall.common.DynamicArray;
import br.edu.ufersa.thingsfall.math.Vector2;
import com.badlogic.gdx.graphics.Color;

public final class Geometry4 extends GeometryBase {
    private static final Color ANCHOR_COLOR = Color.valueOf("f4a261");

    public Geometry4() {
        this(Color.valueOf("5c677d"));
    }

    public Geometry4(Color color) {
        super(color, DynamicArray.of(
            // Seamless mitered 9-segment parabolic ramp (uniform 1.5 thickness)
            new Polygon(-18.61, 15.22, DynamicArray.of(
                new Vector2(0.0, 2.64), new Vector2(2.03, 0.0), new Vector2(3.19, 0.96), new Vector2(1.22, 3.52)
            )),
            new Polygon(-16.58, 12.97, DynamicArray.of(
                new Vector2(0.0, 2.25), new Vector2(2.05, 0.0), new Vector2(3.11, 1.06), new Vector2(1.16, 3.21)
            )),
            new Polygon(-14.53, 11.11, DynamicArray.of(
                new Vector2(0.0, 1.86), new Vector2(2.06, 0.0), new Vector2(3.00, 1.18), new Vector2(1.06, 2.92)
            )),
            new Polygon(-12.47, 9.66, DynamicArray.of(
                new Vector2(0.0, 1.45), new Vector2(2.08, 0.0), new Vector2(2.86, 1.28), new Vector2(0.94, 2.63)
            )),
            new Polygon(-10.39, 8.60, DynamicArray.of(
                new Vector2(0.0, 1.06), new Vector2(2.11, 0.0), new Vector2(2.67, 1.40), new Vector2(0.78, 2.34)
            )),
            new Polygon(-8.28, 7.96, DynamicArray.of(
                new Vector2(0.0, 0.64), new Vector2(2.13, 0.0), new Vector2(2.43, 1.48), new Vector2(0.56, 2.04)
            )),
            new Polygon(-6.15, 7.75, DynamicArray.of(
                new Vector2(0.0, 0.21), new Vector2(2.15, 0.0), new Vector2(2.15, 1.50), new Vector2(0.30, 1.69)
            )),
            new Polygon(-4.00, 7.75, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(2.15, 0.21), new Vector2(1.85, 1.69), new Vector2(0.0, 1.50)
            )),
            new Polygon(-2.15, 7.96, DynamicArray.of(
                new Vector2(0.30, 0.0), new Vector2(2.43, 0.64), new Vector2(1.87, 2.04), new Vector2(0.0, 1.48)
            )),

            // Circular caps on ramp ends only
            new Circle(-18.0, 18.30, 0.75),
            new Circle(0.0, 9.30, 0.75),

            // Colored circular net anchors on the right
            new Circle(10.0, 7.5, 1.0, ANCHOR_COLOR, true),
            new Circle(5.0, 0.0, 1.0, ANCHOR_COLOR, true)
        ));
    }
}
