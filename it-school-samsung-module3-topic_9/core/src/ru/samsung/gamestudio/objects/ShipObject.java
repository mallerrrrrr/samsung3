package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.utils.TimeUtils;
import ru.samsung.gamestudio.GameSettings;

public class ShipObject extends GameObject {

    private static final long INVINCIBILITY_MS = 1800;

    long lastShotTime;
    int livesLeft;
    long invincibleUntilMillis;
    private boolean justDamaged;

    public ShipObject(int x, int y, int width, int height, String texturePath, World world) {
        super(texturePath, x, y, width, height, GameSettings.SHIP_BIT, world);
        body.setLinearDamping(10);
        livesLeft = 3;
        invincibleUntilMillis = 0;
    }

    public int getLiveLeft() {
        return livesLeft;
    }

    public boolean isInvincible() {
        return TimeUtils.millis() < invincibleUntilMillis;
    }

    public boolean pollJustDamaged() {
        boolean v = justDamaged;
        justDamaged = false;
        return v;
    }

    @Override
    public void draw(SpriteBatch batch) {
        putInFrame();
        if (isInvincible()) {
            float blink = 0.35f + 0.65f * (float) Math.sin(TimeUtils.millis() * 0.02);
            batch.setColor(1f, 1f, 1f, blink);
        }
        super.draw(batch);
        batch.setColor(1f, 1f, 1f, 1f);
    }

    public void move(Vector3 vector3) {
        body.applyForceToCenter(new Vector2(
                        (vector3.x - getX()) * GameSettings.SHIP_FORCE_RATIO,
                        (vector3.y - getY()) * GameSettings.SHIP_FORCE_RATIO),
                true
        );
    }

    private void putInFrame() {
        if (getY() > (GameSettings.SCREEN_HEIGHT / 2f - height / 2f)) {
            setY((int) (GameSettings.SCREEN_HEIGHT / 2f - height / 2f));
        }
        if (getY() <= (height / 2f)) {
            setY(height / 2);
        }
        if (getX() < (-width / 2f)) {
            setX(GameSettings.SCREEN_WIDTH);
        }
        if (getX() > (GameSettings.SCREEN_WIDTH + width / 2f)) {
            setX(0);
        }
    }

    public boolean needToShoot() {
        if (TimeUtils.millis() - lastShotTime >= GameSettings.SHOOTING_COOL_DOWN) {
            lastShotTime = TimeUtils.millis();
            return true;
        }
        return false;
    }

    @Override
    public void hit() {
        if (isInvincible()) {
            return;
        }
        livesLeft -= 1;
        invincibleUntilMillis = TimeUtils.millis() + INVINCIBILITY_MS;
        justDamaged = true;
    }

    public boolean isAlive() {
        return livesLeft > 0;
    }
}
