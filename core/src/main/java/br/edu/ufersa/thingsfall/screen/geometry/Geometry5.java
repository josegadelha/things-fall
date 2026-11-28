package br.edu.ufersa.thingsfall.screen.geometry;

import br.edu.ufersa.thingsfall.common.DynamicArray;
import br.edu.ufersa.thingsfall.math.Vector2;
import com.badlogic.gdx.graphics.Color;

public final class Geometry5 extends GeometryBase {
    public Geometry5() {
        this(Color.valueOf("5c677d"));
    }

    public Geometry5(Color color) {
        super(color, DynamicArray.of(
            // Flat conveyor shifted left
            new Polygon(-19.0, 3.75, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(12.0, 0.0), new Vector2(12.0, 1.5), new Vector2(0.0, 1.5)
            )),

            // Tree stump
            new Polygon(-8.5, 5.25, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.0, 0.0), new Vector2(1.0, 0.5), new Vector2(0.0, 0.5)
            ), Color.valueOf("a67c5b")),

            // Seesaw pivot anchor
            new Circle(2.5, 0.0, 0.85, true),

            // Tall divider wall
            new Polygon(11.25, -4.5, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.50, 0.0), new Vector2(1.50, 12.0), new Vector2(0.0, 12.0)
            )),

            // Tall victory area wall
            new Polygon(27.25, -4.5, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.50, 0.0), new Vector2(1.50, 48.0), new Vector2(0.0, 48.0)
            )),

            // Circular end caps
            new Circle(-19.0, 4.5, 0.75),
            new Circle(-7.0, 4.5, 0.75),
            new Circle(12.0, 7.5, 0.75),
            new Circle(12.0, -4.5, 0.75),
            new Circle(28.0, 43.5, 0.75),
            new Circle(28.0, -4.5, 0.75)
        ));
    }
}
