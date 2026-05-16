package ru.samsung.gamestudio.managers;

import com.badlogic.gdx.physics.box2d.*;
import ru.samsung.gamestudio.objects.BulletObject;
import ru.samsung.gamestudio.objects.GameObject;
import ru.samsung.gamestudio.objects.ShipObject;
import ru.samsung.gamestudio.objects.TrashObject;

public class ContactManager {

    World world;

    public ContactManager(World world) {
        this.world = world;

        world.setContactListener(new ContactListener() {
            @Override
            public void beginContact(Contact contact) {

                Fixture fixA = contact.getFixtureA();
                Fixture fixB = contact.getFixtureB();

                GameObject objA = (GameObject) fixA.getUserData();
                GameObject objB = (GameObject) fixB.getUserData();

                TrashObject trash = null;
                BulletObject bullet = null;
                ShipObject ship = null;

                if (objA instanceof TrashObject) {
                    trash = (TrashObject) objA;
                } else if (objB instanceof TrashObject) {
                    trash = (TrashObject) objB;
                }
                if (objA instanceof BulletObject) {
                    bullet = (BulletObject) objA;
                } else if (objB instanceof BulletObject) {
                    bullet = (BulletObject) objB;
                }
                if (objA instanceof ShipObject) {
                    ship = (ShipObject) objA;
                } else if (objB instanceof ShipObject) {
                    ship = (ShipObject) objB;
                }

                if (trash != null && bullet != null) {
                    trash.hitByBullet();
                    bullet.hit();
                } else if (trash != null && ship != null) {
                    ship.hit();
                    trash.hitByShip();
                }
            }

            @Override
            public void endContact(Contact contact) {
            }

            @Override
            public void preSolve(Contact contact, Manifold oldManifold) {
            }

            @Override
            public void postSolve(Contact contact, ContactImpulse impulse) {
            }
        });

    }

}
