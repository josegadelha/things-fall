package br.edu.ufersa.thingsfall.screen.level;

import br.edu.ufersa.thingsfall.math.Vector2;
import br.edu.ufersa.thingsfall.physics.PhysicsObject;
import br.edu.ufersa.thingsfall.physics.shape.CircleShape;
import br.edu.ufersa.thingsfall.physics.shape.ConvexPolygonShape;
import br.edu.ufersa.thingsfall.screen.geometry.Geometry5;
import br.edu.ufersa.thingsfall.screen.geometry.VictoryArea;
import br.edu.ufersa.thingsfall.ui.SimulationButtons;
import br.edu.ufersa.thingsfall.ui.SimulationHistory;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;

public class Level5Screen extends LevelScreenBase {
    private final PhysicsObject treeLeaves;

    public Level5Screen(Game game) {
        this(game, new SimulationHistory());
    }

    public Level5Screen(Game game, SimulationHistory simulationHistory) {
        super(game, 4, simulationHistory);
        physicsWorld.gravity = new Vector2(0, 0);
        physicsWorld.collisionsEnabled = false;
        physicsWorld.reduceVelocityEnabled = true;

        TextButton dragObjectButton = SimulationButtons.createDragObjectButton(skin, simulationInputController);
        TextButton impulseButton = SimulationButtons.createImpulseButton(skin, simulationInputController);
        TextButton revoluteConstraintButton = SimulationButtons.createRevoluteConstraintButton(skin, simulationInputController);
        TextButton startButton = SimulationButtons.createStartRestartButton(
            skin,
            physicsWorld,
            this::startLevel,
            () -> restartLevel(new Level5Screen(game, simulationInputController.getHistory()))
        );
        configureNavigation(startButton);

        configureTools(
            dragObjectButton,
            impulseButton,
            revoluteConstraintButton
        );

        physicsOptionsTable.row().padTop(12);
        physicsOptionsTable.add(dragObjectButton).width(300).height(50);
        physicsOptionsTable.row().padTop(12);
        physicsOptionsTable.add(impulseButton).width(300).height(50);
        physicsOptionsTable.row().padTop(12);
        physicsOptionsTable.add(revoluteConstraintButton).width(300).height(50);

        PhysicsObject square = new PhysicsObject(
            -17.0, 6.5,
            false,
            .25,
            0.25,
            Color.valueOf("a8d8b0"),
            true,
            new ConvexPolygonShape(
                new Vector2(-0.5, -0.5), new Vector2(0.5, -0.5),
                new Vector2(0.5, 0.5), new Vector2(-0.5, 0.5)
            ),
            new ConvexPolygonShape(new Vector2(0.45, 0.20), new Vector2(0.20, 0.45), new Vector2(0.16, 0.16)),
            new ConvexPolygonShape(new Vector2(-0.20, 0.45), new Vector2(-0.45, 0.20), new Vector2(-0.16, 0.16)),
            new ConvexPolygonShape(new Vector2(-0.45, -0.20), new Vector2(-0.20, -0.45), new Vector2(-0.16, -0.16)),
            new ConvexPolygonShape(new Vector2(0.20, -0.45), new Vector2(0.45, -0.20), new Vector2(0.16, -0.16))
        );
        //square.rotation = Math.toRadians(45);
        square.renderDetails = false;
        physicsWorld.objects.add(square);
        simulationInputController.setDirectManipulationExcludedObject(square);

        PhysicsObject treeTrunk = new PhysicsObject(
            -8.0, 6.95,
            false,
            2.0,
            0.25,
            Color.valueOf("a67c5b"),
            true,
            new ConvexPolygonShape(
                new Vector2(-0.35, -1.2), new Vector2(0.35, -1.2),
                new Vector2(0.35, 1.2), new Vector2(-0.35, 1.2)
            )
        );
        treeTrunk.renderDetails = false;
        physicsWorld.objects.add(treeTrunk);

        treeLeaves = new PhysicsObject(
            -8.0, 8.7,
            false,
            1.0,
            0.25,
            Color.valueOf("52b788"),
            false,
            new CircleShape(0.85),
            new CircleShape(0.62, new Vector2(-0.72, -0.08)),
            new CircleShape(0.7, new Vector2(0.68, 0.05)),
            new CircleShape(0.7, new Vector2(-0.38, 0.68)),
            new CircleShape(0.56, new Vector2(0.48, 0.73))
        );
        treeLeaves.renderDetails = false;
        physicsWorld.objects.add(treeLeaves);

        PhysicsObject seesaw = new PhysicsObject(
            2.5, 1.25,
            false,
            5.0,
            0.25,
            Color.valueOf("a67c5b"),
            true,
            new ConvexPolygonShape(
                new Vector2(-7.5, -0.4), new Vector2(5.5, -0.4),
                new Vector2(5.5, 0.4), new Vector2(-7.5, 0.4)
            )
        );
        seesaw.renderDetails = false;
        physicsWorld.objects.add(seesaw);

        physicsWorld.addGeometry(new Geometry5().spawnObjects());
        addVictoryArea(new VictoryArea(18.5, 1.5));
        simulationHistory.restore(physicsWorld);
    }

    private void startLevel() {
        onSimulationStarted();
        treeLeaves.applyImpulse(new Vector2(2.0, 5.0), treeLeaves.localToWorld(new Vector2(0.1, 0)));
    }
}
