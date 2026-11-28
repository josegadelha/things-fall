package br.edu.ufersa.thingsfall.screen.geometry;

import br.edu.ufersa.thingsfall.common.DynamicArray;
import br.edu.ufersa.thingsfall.math.Vector2;
import com.badlogic.gdx.graphics.Color;

public final class Geometry3 extends GeometryBase {
    public Geometry3() {
        this(Color.valueOf("5c677d"));
    }

    public Geometry3(Color color) {
        super(color, DynamicArray.of(
            // Tall straight left wall up to y = 11.5
            new Polygon(-7.0, -2.0, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.5, 0.0), new Vector2(1.5, 13.5), new Vector2(0.0, 13.5)
            )),

            // Exact 6-segment 90-degree circular arc centered at (-4.0, 11.5), inner R = 1.5, outer R = 3.0
            new Polygon(-7.0, 11.5, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.5, 0.0), new Vector2(1.5511, 0.3882), new Vector2(0.1022, 0.7765)
            )),
            new Polygon(-6.8978, 12.2765, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.4489, -0.3883), new Vector2(1.5987, -0.0265), new Vector2(0.3000, 0.7235)
            )),
            new Polygon(-6.5978, 13.0000, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.2987, -0.7500), new Vector2(1.5371, -0.4393), new Vector2(0.4765, 0.6213)
            )),
            new Polygon(-6.1213, 13.6213, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.0606, -1.0606), new Vector2(1.3713, -0.8222), new Vector2(0.6213, 0.4765)
            )),
            new Polygon(-5.5000, 14.0978, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(0.7500, -1.2987), new Vector2(1.1118, -1.1489), new Vector2(0.7235, 0.3000)
            )),
            new Polygon(-4.7765, 14.3978, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(0.3882, -1.4489), new Vector2(0.7765, -1.3978), new Vector2(0.7765, 0.1022)
            )),

            // Horizontal extension at the top of the curve (y = 13.0..14.5)
            new Polygon(-4.0, 13.0, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(2.0, 0.0), new Vector2(2.0, 1.5), new Vector2(0.0, 1.5)
            )),

            // Circular cap at the horizontal end
            new Circle(-2.0, 13.75, 0.75),

            // Straight bottom floor
            new Polygon(-5.5, -2.0, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(6.5, 0.0), new Vector2(6.5, 1.5), new Vector2(0.0, 1.5)
            )),

            // Right wall
            new Polygon(1.0, -2.0, DynamicArray.of(
                new Vector2(0.0, 0.0), new Vector2(1.5, 0.0), new Vector2(1.5, 12.0), new Vector2(0.0, 12.0)
            ))
        ));
    }
}
