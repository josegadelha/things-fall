package br.edu.ufersa.thingsfall.screen.geometry;

import br.edu.ufersa.thingsfall.common.DynamicArray;
import br.edu.ufersa.thingsfall.math.Vector2;
import com.badlogic.gdx.graphics.Color;

public final class Geometry2 extends GeometryBase {
    public Geometry2() {
        this(Color.valueOf("5c677d"));
    }

    public Geometry2(Color color) {
        super(color, DynamicArray.of(
            // Smooth 3-segment left ramp: (-20, 12.0) -> (-17, 7.5) -> (-14, 5.0) -> (-11, 4.0)
            new Polygon(-20.62, 7.08, DynamicArray.of(
                new Vector2(0.0, 4.50), new Vector2(3.00, 0.0), new Vector2(4.24, 0.84), new Vector2(1.24, 5.34)
            )),
            new Polygon(-17.48, 4.42, DynamicArray.of(
                new Vector2(0.0, 2.50), new Vector2(3.00, 0.0), new Vector2(3.96, 1.16), new Vector2(0.96, 3.66)
            )),
            new Polygon(-14.24, 3.29, DynamicArray.of(
                new Vector2(0.0, 1.00), new Vector2(3.00, 0.0), new Vector2(3.48, 1.42), new Vector2(0.48, 2.42)
            )),

            // Flat starting track: (-11, 4.0) -> (-3, 4.0)
            new Polygon(-11.0, 3.25, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(8.00, 0.0), new Vector2(8.00, 1.50), new Vector2(0.0, 1.50)
            )),

            // Smooth 3-segment hill climb: (-3, 4.0) -> (0, 4.6) -> (3, 6.0) -> (6, 6.8)
            new Polygon(-3.15, 3.26, DynamicArray.of(
                new Vector2(0.30, 0.0), new Vector2(3.30, 0.60), new Vector2(3.00, 2.08), new Vector2(0.0, 1.48)
            )),
            new Polygon(-0.32, 3.92, DynamicArray.of(
                new Vector2(0.64, 0.0), new Vector2(3.64, 1.40), new Vector2(3.00, 2.76), new Vector2(0.0, 1.36)
            )),
            new Polygon(2.81, 5.28, DynamicArray.of(
                new Vector2(0.38, 0.0), new Vector2(3.38, 0.80), new Vector2(3.00, 2.24), new Vector2(0.0, 1.44)
            )),

            // Smooth 2-segment down-slope: (6, 6.8) -> (9, 5.2) -> (12, 1.5)
            new Polygon(5.65, 4.54, DynamicArray.of(
                new Vector2(0.0, 1.60), new Vector2(3.00, 0.0), new Vector2(3.70, 1.32), new Vector2(0.70, 2.92)
            )),
            new Polygon(8.42, 1.03, DynamicArray.of(
                new Vector2(0.0, 3.70), new Vector2(3.00, 0.0), new Vector2(4.16, 0.94), new Vector2(1.16, 4.64)
            )),

            // Tall victory area wall
            new Polygon(21.25, -4.5, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.50, 0.0), new Vector2(1.50, 48.0), new Vector2(0.0, 48.0)
            )),

            // Circular caps on all edges and joints
            new Circle(-20.0, 12.0, 0.75),
            new Circle(-17.0, 7.5, 0.75),
            new Circle(-14.0, 5.0, 0.75),
            new Circle(-11.0, 4.0, 0.75),
            new Circle(-3.0, 4.0, 0.75),
            new Circle(0.0, 4.6, 0.75),
            new Circle(3.0, 6.0, 0.75),
            new Circle(6.0, 6.8, 0.75),
            new Circle(9.0, 5.2, 0.75),
            new Circle(12.0, 1.5, 0.75),
            new Circle(22.0, 43.5, 0.75),
            new Circle(22.0, -4.5, 0.75)
        ));
    }
}
