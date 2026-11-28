package br.edu.ufersa.thingsfall.screen.geometry;

import br.edu.ufersa.thingsfall.common.DynamicArray;
import br.edu.ufersa.thingsfall.math.Vector2;
import com.badlogic.gdx.graphics.Color;

public final class Geometry1 extends GeometryBase {
    public Geometry1() {
        this(Color.valueOf("5c677d"));
    }

    public Geometry1(Color color) {
        super(color, DynamicArray.of(
            // Gentle left launch ramp: (-16.0, 12.0) -> (-5.0, 8.0), uniform 1.5 thickness
            new Polygon(-16.26, 7.30, DynamicArray.of(
                new Vector2(0.0, 4.00), new Vector2(11.00, 0.0), new Vector2(11.52, 1.40), new Vector2(0.52, 5.40)
            )),

            // Pit left wall: (-5.0, 8.0) -> (-5.0, 3.5)
            new Polygon(-5.75, 3.5, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.5, 0.0), new Vector2(1.5, 4.5), new Vector2(0.0, 4.5)
            )),

            // Pit floor: (-5.0, 3.5) -> (2.0, 3.5)
            new Polygon(-5.0, 2.75, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(7.0, 0.0), new Vector2(7.0, 1.5), new Vector2(0.0, 1.5)
            )),

            // Pit right wall: (2.0, 3.5) -> (2.0, 7.0) (slightly lower than left lip)
            new Polygon(1.25, 3.5, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.5, 0.0), new Vector2(1.5, 3.5), new Vector2(0.0, 3.5)
            )),

            // Right goal platform: (2.0, 7.0) -> (13.0, 7.0)
            new Polygon(2.0, 6.25, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(11.0, 0.0), new Vector2(11.0, 1.5), new Vector2(0.0, 1.5)
            )),

            // Circular caps on edges and joints
            new Circle(-16.0, 12.0, 0.75),
            new Circle(-5.0, 8.0, 0.75),
            new Circle(-5.0, 3.5, 0.75),
            new Circle(2.0, 3.5, 0.75),
            new Circle(2.0, 7.0, 0.75),
            new Circle(13.0, 7.0, 0.75)
        ));
    }
}
