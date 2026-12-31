package ru.CookiEars.pirate.world;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2D;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.Disposable;
import static ru.CookiEars.pirate.game.GameSettings.*;

public class B2WorldManager implements Disposable {
    public World world;
    private float accumulator;
    public B2WorldManager() {
        Box2D.init();
        world=new World(new Vector2(0,-10),true);
    }
    public void stepWorld() {
        float delta = Gdx.graphics.getDeltaTime();
        accumulator+=Math.min(delta,0.25f);

        if (accumulator>=STEP_TIME) {
            accumulator-=STEP_TIME;
            world.step(STEP_TIME,VELOCITY_ITERATIONS,POSITION_ITERATIONS);
        }
    }

    @Override
    public void dispose() {

    }
    public void buildWorld() {

    }
}
