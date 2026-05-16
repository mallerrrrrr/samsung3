package ru.samsung.gamestudio.objects;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;
import ru.samsung.gamestudio.GameSettings;

import java.util.Random;

public class TrashObject extends GameObject {

    private static final int paddingHorizontal = 30;

    private int livesLeft;
    private final int pointValue;
    private boolean destroyedByPlayer;

    public TrashObject(int width, int height, String texturePath, World world) {
        this(pickKind(), texturePath, world);
    }

    private TrashObject(TrashKind kind, String texturePath, World world) {
        super(
                texturePath,
                spawnX(kind.pixelW),
                GameSettings.SCREEN_HEIGHT + kind.pixelH / 2,
                kind.pixelW,
                kind.pixelH,
                GameSettings.TRASH_BIT,
                world
        );

        body.setLinearVelocity(new Vector2(0, -GameSettings.TRASH_VELOCITY * kind.speedMul));
        livesLeft = kind.lives;
        pointValue = kind.points;
    }

    private static TrashKind pickKind() {
        float r = new Random().nextFloat();
        if (r < 0.12f) {
            return TrashKind.HEAVY;
        }
        if (r < 0.35f) {
            return TrashKind.FAST;
        }
        return TrashKind.NORMAL;
    }

    private static int spawnX(int trashWidth) {
        Random rnd = new Random();
        return trashWidth / 2 + paddingHorizontal + rnd.nextInt(Math.max(1,
                GameSettings.SCREEN_WIDTH - 2 * paddingHorizontal - trashWidth));
    }

    public int getPointValue() {
        return pointValue;
    }

    public boolean wasDestroyedByPlayer() {
        return destroyedByPlayer;
    }

    public void hitByBullet() {
        destroyedByPlayer = true;
        livesLeft -= 1;
    }

    public void hitByShip() {
        destroyedByPlayer = false;
        livesLeft -= 1;
    }

    public boolean isAlive() {
        return livesLeft > 0;
    }

    public boolean isInFrame() {
        return getY() + height / 2 > 0;
    }

    private enum TrashKind {
        NORMAL(GameSettings.TRASH_WIDTH, GameSettings.TRASH_HEIGHT, 1, 1f, 12),
        FAST((int) (GameSettings.TRASH_WIDTH * 0.9f), (int) (GameSettings.TRASH_HEIGHT * 0.85f), 1, 1.45f, 22),
        HEAVY((int) (GameSettings.TRASH_WIDTH * 1.15f), (int) (GameSettings.TRASH_HEIGHT * 1.1f), 2, 0.78f, 45);

        final int pixelW;
        final int pixelH;
        final int lives;
        final float speedMul;
        final int points;

        TrashKind(int pixelW, int pixelH, int lives, float speedMul, int points) {
            this.pixelW = pixelW;
            this.pixelH = pixelH;
            this.lives = lives;
            this.speedMul = speedMul;
            this.points = points;
        }
    }
}
